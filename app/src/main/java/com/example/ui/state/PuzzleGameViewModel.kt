package com.example.ui.state

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.local.CompletionResult
import com.example.data.local.PuzzleRepository
import com.example.data.local.SavedBoardState
import com.example.domain.LevelCatalog
import com.example.domain.LevelSpec
import com.example.domain.RotationMode
import com.example.domain.StarCalculator
import com.example.engine.ArtworkFactory
import com.example.engine.JigsawPiece
import com.example.engine.JigsawSlicer
import com.example.engine.SlicedPuzzle
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.random.Random

sealed interface PuzzleBoardUiState {
    data class Loading(val level: LevelSpec) : PuzzleBoardUiState

    data class Playing(
        val level: LevelSpec,
        val puzzle: SlicedPuzzle,
        val placedIndices: Set<Int>,
        val trayOrder: List<Int>,
        val rotations: Map<Int, Int>,
        val elapsedSeconds: Int,
        val hintsUsed: Int,
        val ghostVisible: Boolean,
        val edgesOnlyFilter: Boolean,
        val hintPieceId: Int?,
        val hintScrollToken: Int,
        val lastSnappedPieceId: Int?,
        val wrongAnglePieceId: Int?,
        val wrongAngleToken: Int,
        val hapticsEnabled: Boolean,
        val soundEnabled: Boolean,
        val isCompleted: Boolean = false,
        val completionResult: CompletionResult? = null
    ) : PuzzleBoardUiState {
        val unplacedTrayPieces: List<JigsawPiece>
            get() {
                val byId = puzzle.pieces.associateBy { it.id }
                return trayOrder
                    .asSequence()
                    .filter { it !in placedIndices }
                    .mapNotNull { byId[it] }
                    .filter { !edgesOnlyFilter || it.isEdgePiece }
                    .toList()
            }

        val remainingCount: Int get() = puzzle.pieces.size - placedIndices.size
        val remainingEdgesCount: Int
            get() = puzzle.pieces.count { it.isEdgePiece && it.id !in placedIndices }
    }

    data class Error(val message: String) : PuzzleBoardUiState
}

class PuzzleGameViewModel(
    private val levelId: Int,
    private val repository: PuzzleRepository,
    private val artworkFactory: ArtworkFactory
) : ViewModel() {

    private val levelSpec: LevelSpec = LevelCatalog.getLevel(levelId)
    private val _uiState = MutableStateFlow<PuzzleBoardUiState>(PuzzleBoardUiState.Loading(levelSpec))
    val uiState: StateFlow<PuzzleBoardUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null
    private var isPaused = false

    init {
        loadPuzzle(forceFresh = false)
    }

    fun loadPuzzle(forceFresh: Boolean) {
        timerJob?.cancel()
        _uiState.value = PuzzleBoardUiState.Loading(levelSpec)

        viewModelScope.launch {
            try {
                val prefs = repository.preferencesStore.preferences.first()
                val saved = if (forceFresh) {
                    repository.deleteSession(levelId)
                    null
                } else {
                    repository.loadSavedSession(levelId)
                }

                // Render high-res 4:3 board artwork & slice interlocking pieces off the main thread
                val sliced = withContext(Dispatchers.Default) {
                    val boardW = 960
                    val boardH = 720
                    val bitmap = artworkFactory.renderLevelBitmap(levelSpec, boardW, boardH)
                    JigsawSlicer.slice(bitmap, levelSpec.rows, levelSpec.cols, levelSpec.id)
                }

                val totalPieces = sliced.pieces.size
                val initialPlaced = saved?.placedIndices?.filter { it in 0 until totalPieces }?.toSet()
                    ?: emptySet()
                val initialOrder = if (saved != null && saved.trayOrder.size == totalPieces) {
                    saved.trayOrder
                } else {
                    sliced.pieces.map { it.id }.shuffled(Random(System.currentTimeMillis() + levelSpec.id))
                }
                val initialRotations = if (saved != null && saved.rotations.isNotEmpty()) {
                    buildMap {
                        for (i in 0 until totalPieces) {
                            put(i, saved.rotations[i] ?: 0)
                        }
                    }
                } else {
                    generateInitialRotations(totalPieces, levelSpec.rotationMode, levelSpec.id)
                }

                _uiState.value = PuzzleBoardUiState.Playing(
                    level = levelSpec,
                    puzzle = sliced,
                    placedIndices = initialPlaced,
                    trayOrder = initialOrder,
                    rotations = initialRotations,
                    elapsedSeconds = saved?.elapsedSeconds ?: 0,
                    hintsUsed = saved?.hintsUsed ?: 0,
                    ghostVisible = prefs.defaultGhostEnabled,
                    edgesOnlyFilter = false,
                    hintPieceId = null,
                    hintScrollToken = 0,
                    lastSnappedPieceId = null,
                    wrongAnglePieceId = null,
                    wrongAngleToken = 0,
                    hapticsEnabled = prefs.hapticsEnabled,
                    soundEnabled = prefs.soundEnabled
                )
                startTimer()
            } catch (e: Exception) {
                _uiState.value = PuzzleBoardUiState.Error(
                    e.message ?: "Unable to prepare this puzzle."
                )
            }
        }
    }

    private fun generateInitialRotations(
        count: Int,
        mode: RotationMode,
        seed: Int
    ): Map<Int, Int> {
        val rng = Random(System.currentTimeMillis() + seed * 37)
        return when (mode) {
            RotationMode.NONE -> (0 until count).associateWith { 0 }
            RotationMode.HALF_TURN -> {
                val map = mutableMapOf<Int, Int>()
                for (i in 0 until count) {
                    map[i] = if (rng.nextBoolean()) 180 else 0
                }
                // Guarantee at least one rotated piece
                if (map.values.all { it == 0 } && count > 0) map[0] = 180
                map
            }
            RotationMode.QUARTER_TURN -> {
                val angles = listOf(0, 90, 180, 270)
                val map = mutableMapOf<Int, Int>()
                for (i in 0 until count) {
                    map[i] = if (rng.nextFloat() < 0.78f) {
                        angles[rng.nextInt(1, 4)]
                    } else {
                        0
                    }
                }
                if (map.values.all { it == 0 } && count > 0) map[0] = 90
                map
            }
        }
    }

    private fun startTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (true) {
                delay(1000L)
                val current = _uiState.value
                if (!isPaused && current is PuzzleBoardUiState.Playing && !current.isCompleted) {
                    val nextElapsed = current.elapsedSeconds + 1
                    _uiState.value = current.copy(elapsedSeconds = nextElapsed)
                    if (nextElapsed % 10 == 0) {
                        saveProgressNow()
                    }
                }
            }
        }
    }

    fun setPaused(paused: Boolean) {
        isPaused = paused
        if (paused) {
            saveProgressNow()
        }
    }

    fun toggleGhost() {
        _uiState.update { state ->
            if (state is PuzzleBoardUiState.Playing) {
                state.copy(ghostVisible = !state.ghostVisible)
            } else state
        }
    }

    fun toggleEdgesFilter() {
        _uiState.update { state ->
            if (state is PuzzleBoardUiState.Playing) {
                state.copy(edgesOnlyFilter = !state.edgesOnlyFilter)
            } else state
        }
    }

    fun triggerHint() {
        val state = _uiState.value as? PuzzleBoardUiState.Playing ?: return
        if (state.isCompleted) return

        val orderedUnplaced = state.trayOrder.filter { it !in state.placedIndices }
        if (orderedUnplaced.isEmpty()) return

        val byId = state.puzzle.pieces.associateBy { it.id }
        val targetId = if (state.edgesOnlyFilter) {
            orderedUnplaced.firstOrNull { byId[it]?.isEdgePiece == true } ?: orderedUnplaced.first()
        } else {
            orderedUnplaced.first()
        }

        val disableEdges = state.edgesOnlyFilter && (byId[targetId]?.isEdgePiece != true)

        _uiState.value = state.copy(
            hintPieceId = targetId,
            hintScrollToken = state.hintScrollToken + 1,
            hintsUsed = state.hintsUsed + 1,
            edgesOnlyFilter = if (disableEdges) false else state.edgesOnlyFilter
        )
        saveProgressNow()
    }

    fun rotatePiece(pieceId: Int) {
        val state = _uiState.value as? PuzzleBoardUiState.Playing ?: return
        if (state.level.rotationMode == RotationMode.NONE || state.isCompleted) return
        if (pieceId in state.placedIndices) return

        val step = if (state.level.rotationMode == RotationMode.HALF_TURN) 180 else 90
        val currentAngle = state.rotations[pieceId] ?: 0
        val nextAngle = (currentAngle + step) % 360
        val updated = state.rotations.toMutableMap().apply { put(pieceId, nextAngle) }

        _uiState.value = state.copy(
            rotations = updated,
            wrongAnglePieceId = if (state.wrongAnglePieceId == pieceId) null else state.wrongAnglePieceId
        )
        saveProgressNow()
    }

    /**
     * Evaluates a drop in board coordinates.
     * Returns `true` if snapped into place, `false` otherwise.
     */
    fun tryPlacePiece(pieceId: Int, dropBoardX: Float, dropBoardY: Float): Boolean {
        val state = _uiState.value as? PuzzleBoardUiState.Playing ?: return false
        if (state.isCompleted || pieceId in state.placedIndices) return false

        val piece = state.puzzle.pieces.getOrNull(pieceId) ?: return false
        val targetCenterX = piece.boardCellLeft + piece.cellWidth * 0.5f
        val targetCenterY = piece.boardCellTop + piece.cellHeight * 0.5f
        val dist = kotlin.math.hypot(
            (dropBoardX - targetCenterX).toDouble(),
            (dropBoardY - targetCenterY).toDouble()
        ).toFloat()

        // Fair snap zone scales cleanly from forgiving on Easy to tighter on Extreme
        val toleranceRatio = when (state.level.chapter) {
            1 -> 0.52f
            2 -> 0.46f
            3 -> 0.42f
            4 -> 0.38f
            else -> 0.35f
        }
        val tolerance = minOf(piece.cellWidth, piece.cellHeight) * toleranceRatio

        if (dist > tolerance) return false

        val currentAngle = (state.rotations[pieceId] ?: 0) % 360
        if (currentAngle != 0) {
            _uiState.value = state.copy(
                wrongAnglePieceId = pieceId,
                wrongAngleToken = state.wrongAngleToken + 1
            )
            return false
        }

        // Valid snap!
        val newPlaced = state.placedIndices + pieceId
        val nextHint = if (state.hintPieceId == pieceId) null else state.hintPieceId
        val allDone = newPlaced.size >= state.puzzle.pieces.size

        if (allDone) {
            timerJob?.cancel()
            val stars = StarCalculator.calculateStars(
                elapsedSeconds = state.elapsedSeconds,
                hintsUsed = state.hintsUsed,
                targetSeconds = state.level.targetSecondsForThreeStars
            )
            _uiState.value = state.copy(
                placedIndices = newPlaced,
                hintPieceId = null,
                lastSnappedPieceId = pieceId,
                wrongAnglePieceId = null,
                isCompleted = true
            )
            viewModelScope.launch {
                val result = repository.recordLevelCompletion(
                    levelId = state.level.id,
                    elapsedSeconds = state.elapsedSeconds,
                    starsEarned = stars
                )
                _uiState.update { curr ->
                    if (curr is PuzzleBoardUiState.Playing) {
                        curr.copy(completionResult = result)
                    } else curr
                }
            }
        } else {
            _uiState.value = state.copy(
                placedIndices = newPlaced,
                hintPieceId = nextHint,
                lastSnappedPieceId = pieceId,
                wrongAnglePieceId = null
            )
            saveProgressNow()
        }
        return true
    }

    fun clearTransientFeedback() {
        _uiState.update { state ->
            if (state is PuzzleBoardUiState.Playing) {
                state.copy(lastSnappedPieceId = null, wrongAnglePieceId = null)
            } else state
        }
    }

    fun saveProgressNow() {
        val state = _uiState.value as? PuzzleBoardUiState.Playing ?: return
        if (state.isCompleted || state.placedIndices.isEmpty() && state.elapsedSeconds < 2) return
        viewModelScope.launch {
            repository.saveSession(
                SavedBoardState(
                    levelId = state.level.id,
                    elapsedSeconds = state.elapsedSeconds,
                    hintsUsed = state.hintsUsed,
                    placedIndices = state.placedIndices,
                    rotations = state.rotations,
                    trayOrder = state.trayOrder
                )
            )
        }
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }

    class Factory(
        private val levelId: Int,
        private val repository: PuzzleRepository,
        private val artworkFactory: ArtworkFactory
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return PuzzleGameViewModel(levelId, repository, artworkFactory) as T
        }
    }
}
