package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.FilterFrames
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.RotateRight
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asComposePath
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.PointerInputChange
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChange
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.domain.RotationMode
import com.example.engine.FeedbackManager
import com.example.engine.JigsawPiece
import com.example.ui.components.formatDuration
import com.example.ui.state.PuzzleBoardUiState
import com.example.ui.state.PuzzleGameViewModel
import com.example.ui.theme.DeepEspresso
import com.example.ui.theme.EmberError
import com.example.ui.theme.FrostSkyBlue
import com.example.ui.theme.LanternAmber
import com.example.ui.theme.MidnightDeep
import com.example.ui.theme.MidnightNavy
import com.example.ui.theme.PineSage
import com.example.ui.theme.SlateDusk
import com.example.ui.theme.SoftPineBlue
import com.example.ui.theme.SoftPineBorder
import com.example.ui.theme.WarmSnowCream
import kotlinx.coroutines.delay
import kotlin.math.abs
import kotlin.math.roundToInt

private data class DragPayload(
    val piece: JigsawPiece,
    val pointerRootPos: Offset,
    val rotationAngle: Int
)

@Composable
fun PuzzleBoardScreen(
    viewModel: PuzzleGameViewModel,
    feedbackManager: FeedbackManager,
    onBack: () -> Unit,
    onOpenNextLevel: (Int) -> Unit,
    onShowMessage: (String) -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val view = LocalView.current
    val lifecycleOwner = LocalLifecycleOwner.current

    var showRestartDialog by remember { mutableStateOf(false) }

    // Pause timer and auto-save on app pause
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_PAUSE -> viewModel.setPaused(true)
                Lifecycle.Event.ON_RESUME -> viewModel.setPaused(false)
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            viewModel.saveProgressNow()
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    BackHandler {
        viewModel.saveProgressNow()
        onBack()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(Color(0xFF0E2134), MidnightNavy, MidnightDeep))
            )
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        when (val state = uiState) {
            is PuzzleBoardUiState.Loading -> {
                Column(
                    modifier = Modifier.align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    CircularProgressIndicator(color = LanternAmber)
                    Text(
                        text = "Preparing Level ${state.level.id} (${state.level.gridLabel})...",
                        style = MaterialTheme.typography.titleMedium,
                        color = WarmSnowCream
                    )
                    Text(
                        text = state.level.title,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            is PuzzleBoardUiState.Error -> {
                Column(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = state.message,
                        style = MaterialTheme.typography.titleMedium,
                        color = EmberError
                    )
                    TextButton(onClick = onBack) {
                        Text(stringResource(R.string.action_back), color = LanternAmber)
                    }
                }
            }

            is PuzzleBoardUiState.Playing -> {
                PlayingBoardContent(
                    state = state,
                    viewModel = viewModel,
                    feedbackManager = feedbackManager,
                    view = view,
                    onBack = {
                        viewModel.saveProgressNow()
                        onBack()
                    },
                    onRestartClick = { showRestartDialog = true },
                    onShowMessage = onShowMessage
                )

                if (state.isCompleted) {
                    LevelCompleteDialog(
                        level = state.level,
                        completedBitmap = state.puzzle.sourceBitmap,
                        elapsedSeconds = state.elapsedSeconds,
                        hintsUsed = state.hintsUsed,
                        result = state.completionResult,
                        onNextLevel = { onOpenNextLevel(state.level.id + 1) },
                        onBackToLevels = onBack,
                        onReplay = { viewModel.loadPuzzle(forceFresh = true) }
                    )
                }
            }
        }
    }

    if (showRestartDialog) {
        AlertDialog(
            onDismissRequest = { showRestartDialog = false },
            containerColor = SlateDusk,
            titleContentColor = WarmSnowCream,
            textContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
            title = { Text(stringResource(R.string.restart_confirm_title)) },
            text = { Text(stringResource(R.string.restart_confirm_body)) },
            dismissButton = {
                TextButton(onClick = { showRestartDialog = false }) {
                    Text(stringResource(R.string.action_cancel), color = WarmSnowCream)
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showRestartDialog = false
                        viewModel.loadPuzzle(forceFresh = true)
                    },
                    modifier = Modifier.testTag("confirm_restart_button")
                ) {
                    Text(stringResource(R.string.action_restart), color = LanternAmber)
                }
            }
        )
    }
}

@Composable
private fun PlayingBoardContent(
    state: PuzzleBoardUiState.Playing,
    viewModel: PuzzleGameViewModel,
    feedbackManager: FeedbackManager,
    view: android.view.View,
    onBack: () -> Unit,
    onRestartClick: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    val density = LocalDensity.current
    var rootBounds by remember { mutableStateOf(Rect.Zero) }
    var boardBounds by remember { mutableStateOf(Rect.Zero) }
    var activeDrag by remember { mutableStateOf<DragPayload?>(null) }
    var selectedPieceId by remember(state.level.id) { mutableStateOf<Int?>(null) }

    // Clear selection once piece is placed
    LaunchedEffect(state.placedIndices) {
        if (selectedPieceId != null && selectedPieceId in state.placedIndices) {
            selectedPieceId = null
        }
    }

    val trayListState = rememberLazyListState()

    // Scroll tray to hinted piece automatically and select it
    LaunchedEffect(state.hintScrollToken) {
        if (state.hintPieceId != null && state.hintScrollToken > 0) {
            selectedPieceId = state.hintPieceId
            val idx = state.unplacedTrayPieces.indexOfFirst { it.id == state.hintPieceId }
            if (idx >= 0) {
                trayListState.animateScrollToItem(idx)
            }
        }
    }

    // Wrong angle feedback banner
    LaunchedEffect(state.wrongAngleToken) {
        if (state.wrongAngleToken > 0 && state.wrongAnglePieceId != null) {
            feedbackManager.onWrongAngle(view, state.hapticsEnabled)
            onShowMessage("Close! Tap the Rotate button to turn it right-side up.")
        }
    }

    // Completion celebration cue
    LaunchedEffect(state.isCompleted) {
        if (state.isCompleted) {
            feedbackManager.onComplete(view, state.hapticsEnabled, state.soundEnabled)
        }
    }

    // Clear snap shimmer quickly
    LaunchedEffect(state.lastSnappedPieceId) {
        if (state.lastSnappedPieceId != null) {
            delay(500L)
            viewModel.clearTransientFeedback()
        }
    }

    val pulseTransition = rememberInfiniteTransition(label = "hint_pulse")
    val pulseAlpha by pulseTransition.animateFloat(
        initialValue = 0.35f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(750, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_alpha"
    )

    val fingerLiftOffsetPx = remember(boardBounds, state.puzzle.rows) {
        val boardCellH = if (boardBounds.height > 0f) boardBounds.height / state.puzzle.rows else 80f
        (boardCellH * 0.68f).coerceIn(48f, 118f)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .onGloballyPositioned { coords -> rootBounds = coords.boundsInRoot() }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 14.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // ---------------- Top HUD ----------------
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .testTag("board_back_button")
                        .background(SlateDusk, CircleShape)
                        .border(1.dp, SoftPineBorder, CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = stringResource(R.string.action_back),
                        tint = WarmSnowCream
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "Lv. ${state.level.id} • ${state.level.title}",
                            style = MaterialTheme.typography.titleMedium,
                            color = WarmSnowCream,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f, fill = false)
                        )
                        Surface(
                            color = SoftPineBlue,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = state.level.gridLabel,
                                style = MaterialTheme.typography.labelSmall,
                                color = LanternAmber,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Timer,
                                contentDescription = null,
                                tint = FrostSkyBlue,
                                modifier = Modifier.size(13.dp)
                            )
                            Text(
                                text = formatDuration(state.elapsedSeconds),
                                style = MaterialTheme.typography.labelMedium,
                                color = WarmSnowCream
                            )
                        }
                        Text(
                            text = "${state.placedIndices.size}/${state.puzzle.pieces.size} placed",
                            style = MaterialTheme.typography.labelMedium,
                            color = PineSage
                        )
                        if (state.level.rotationMode != RotationMode.NONE) {
                            Icon(
                                imageVector = Icons.Rounded.RotateRight,
                                contentDescription = stringResource(R.string.cd_rotate_badge),
                                tint = FrostSkyBlue,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    }
                }

                IconButton(
                    onClick = onRestartClick,
                    modifier = Modifier
                        .testTag("board_restart_button")
                        .background(SlateDusk, CircleShape)
                        .border(1.dp, SoftPineBorder, CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Refresh,
                        contentDescription = stringResource(R.string.action_restart),
                        tint = WarmSnowCream
                    )
                }
            }

            // ---------------- Center Interlocking Puzzle Board ----------------
            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                val frameModifier = if (maxWidth / maxHeight > 4f / 3f) {
                    Modifier
                        .fillMaxHeight()
                        .aspectRatio(4f / 3f)
                } else {
                    Modifier
                        .fillMaxWidth()
                        .aspectRatio(4f / 3f)
                }

                Surface(
                    modifier = frameModifier
                        .shadow(12.dp, RoundedCornerShape(18.dp)),
                    shape = RoundedCornerShape(18.dp),
                    color = Color(0xFF0A1624)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .border(2.dp, SoftPineBorder, RoundedCornerShape(18.dp))
                            .padding(4.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .onGloballyPositioned { coords ->
                                boardBounds = coords.boundsInRoot()
                            }
                            .pointerInput(selectedPieceId, state.puzzle) {
                                awaitEachGesture {
                                    val down = awaitFirstDown()
                                    val sel = selectedPieceId
                                    if (sel != null && boardBounds.width > 0f && boardBounds.height > 0f) {
                                        val bx = (down.position.x / boardBounds.width) * state.puzzle.boardWidth
                                        val by = (down.position.y / boardBounds.height) * state.puzzle.boardHeight
                                        val snapped = viewModel.tryPlacePiece(sel, bx, by)
                                        if (snapped) {
                                            selectedPieceId = null
                                            feedbackManager.onSnap(
                                                view,
                                                state.hapticsEnabled,
                                                state.soundEnabled
                                            )
                                        }
                                    }
                                }
                            }
                    ) {
                        val composeGuidePaths = remember(state.puzzle) {
                            state.puzzle.guidePaths.map { it.asComposePath() }
                        }

                        // Compute hover snap preview if dragging over the board
                        val hoverSnapId = activeDrag?.let { drag ->
                            if (boardBounds.width > 0f && boardBounds.height > 0f && drag.rotationAngle % 360 == 0) {
                                val liftedRoot = Offset(
                                    drag.pointerRootPos.x,
                                    drag.pointerRootPos.y - fingerLiftOffsetPx
                                )
                                val bx = (liftedRoot.x - boardBounds.left) / boardBounds.width * state.puzzle.boardWidth
                                val by = (liftedRoot.y - boardBounds.top) / boardBounds.height * state.puzzle.boardHeight
                                val targetX = drag.piece.boardCellLeft + drag.piece.cellWidth * 0.5f
                                val targetY = drag.piece.boardCellTop + drag.piece.cellHeight * 0.5f
                                val dist = kotlin.math.hypot((bx - targetX).toDouble(), (by - targetY).toDouble()).toFloat()
                                val tol = minOf(drag.piece.cellWidth, drag.piece.cellHeight) * 0.45f
                                if (dist <= tol) drag.piece.id else null
                            } else null
                        }

                        val sourceImg = remember(state.puzzle) { state.puzzle.sourceBitmap.asImageBitmap() }

                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val sx = size.width / state.puzzle.boardWidth.toFloat()
                            val sy = size.height / state.puzzle.boardHeight.toFloat()

                            // Deep velvet background texture
                            drawRect(color = Color(0xFF0E1D2F))

                            // Optional Ghost Image Guide
                            if (state.ghostVisible) {
                                drawImage(
                                    image = sourceImg,
                                    dstSize = IntSize(size.width.roundToInt(), size.height.roundToInt()),
                                    alpha = 0.28f
                                )
                            }

                            // Interlocking slot guide lines
                            val lineAlpha = if (state.level.faintGrid) 0.16f else 0.34f
                            scale(scaleX = sx, scaleY = sy, pivot = Offset.Zero) {
                                composeGuidePaths.forEachIndexed { idx, path ->
                                    if (idx !in state.placedIndices) {
                                        drawPath(
                                            path = path,
                                            color = Color(0xFFA8B9CC).copy(alpha = lineAlpha),
                                            style = Stroke(width = if (state.level.faintGrid) 1.6f else 2.4f)
                                        )
                                    }
                                }

                                // Draw all snapped interlocking pieces pixel-perfectly
                                state.puzzle.pieces.forEach { piece ->
                                    if (piece.id in state.placedIndices) {
                                        val left = piece.boardCellLeft - piece.padLeft
                                        val top = piece.boardCellTop - piece.padTop
                                        translate(left = left, top = top) {
                                            drawImage(image = piece.bitmap.asImageBitmap())
                                        }
                                        if (piece.id == state.lastSnappedPieceId) {
                                            drawPath(
                                                path = composeGuidePaths[piece.id],
                                                color = PineSage.copy(alpha = 0.85f),
                                                style = Stroke(width = 6f)
                                            )
                                        }
                                    }
                                }

                                // Active hover snap glow
                                if (hoverSnapId != null) {
                                    drawPath(
                                        path = composeGuidePaths[hoverSnapId],
                                        color = PineSage.copy(alpha = 0.30f)
                                    )
                                    drawPath(
                                        path = composeGuidePaths[hoverSnapId],
                                        color = PineSage,
                                        style = Stroke(width = 6.5f)
                                    )
                                }

                                // Pulsing Amber Hint Beacon on target slot
                                val hintId = state.hintPieceId
                                if (hintId != null && hintId !in state.placedIndices) {
                                    drawPath(
                                        path = composeGuidePaths[hintId],
                                        color = LanternAmber.copy(alpha = pulseAlpha * 0.30f)
                                    )
                                    drawPath(
                                        path = composeGuidePaths[hintId],
                                        color = LanternAmber.copy(alpha = pulseAlpha),
                                        style = Stroke(width = 7f)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Interaction whisper
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                val whisperText = when {
                    selectedPieceId != null && state.level.rotationMode != RotationMode.NONE ->
                        "Piece selected • Tap its spot on the board or tap Rotate"
                    selectedPieceId != null ->
                        "Piece selected • Tap its matching spot on the board!"
                    state.level.rotationMode != RotationMode.NONE ->
                        "Drag upward or tap a piece to select & rotate"
                    else ->
                        "Drag upward or tap a piece, then tap the board"
                }
                if (state.level.rotationMode != RotationMode.NONE) {
                    Icon(
                        imageVector = Icons.Rounded.RotateRight,
                        contentDescription = null,
                        tint = FrostSkyBlue.copy(alpha = 0.85f),
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(Modifier.width(5.dp))
                }
                Text(
                    text = whisperText,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (selectedPieceId != null) LanternAmber else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // ---------------- Helper Tools Bar ----------------
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                HelperToolPill(
                    icon = Icons.Rounded.Layers,
                    label = stringResource(R.string.helper_ghost),
                    active = state.ghostVisible,
                    activeColor = FrostSkyBlue,
                    onClick = { viewModel.toggleGhost() },
                    testTag = "helper_ghost_button",
                    modifier = Modifier.weight(1f)
                )

                HelperToolPill(
                    icon = Icons.Rounded.Lightbulb,
                    label = stringResource(R.string.helper_hint),
                    active = state.hintPieceId != null,
                    activeColor = LanternAmber,
                    badgeText = if (state.hintsUsed > 0) "${state.hintsUsed}" else null,
                    onClick = { viewModel.triggerHint() },
                    testTag = "helper_hint_button",
                    modifier = Modifier.weight(1f)
                )

                if (state.level.rotationMode != RotationMode.NONE) {
                    HelperToolPill(
                        icon = Icons.Rounded.RotateRight,
                        label = "Rotate",
                        active = selectedPieceId != null,
                        activeColor = FrostSkyBlue,
                        onClick = {
                            val target = selectedPieceId ?: state.unplacedTrayPieces.firstOrNull()?.id
                            if (target != null) {
                                selectedPieceId = target
                                viewModel.rotatePiece(target)
                                feedbackManager.onRotate(view, state.hapticsEnabled, state.soundEnabled)
                            }
                        },
                        testTag = "helper_rotate_button",
                        modifier = Modifier.weight(1f)
                    )
                }

                HelperToolPill(
                    icon = Icons.Rounded.FilterFrames,
                    label = if (state.edgesOnlyFilter) {
                        "${state.remainingEdgesCount}"
                    } else {
                        stringResource(R.string.helper_edges)
                    },
                    active = state.edgesOnlyFilter,
                    activeColor = PineSage,
                    onClick = { viewModel.toggleEdgesFilter() },
                    testTag = "helper_edges_button",
                    modifier = Modifier.weight(1f)
                )
            }

            // ---------------- Scrollable Piece Tray ----------------
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(132.dp),
                shape = RoundedCornerShape(22.dp),
                color = SlateDusk,
                tonalElevation = 2.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .border(1.dp, SoftPineBorder.copy(alpha = 0.8f), RoundedCornerShape(22.dp))
                ) {
                    val trayPieces = state.unplacedTrayPieces
                    if (trayPieces.isEmpty() && state.edgesOnlyFilter && state.remainingCount > 0) {
                        Column(
                            modifier = Modifier
                                .align(Alignment.Center)
                                .clickable { viewModel.toggleEdgesFilter() }
                                .padding(horizontal = 20.dp, vertical = 10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.hint_all_edges_placed),
                                style = MaterialTheme.typography.titleMedium,
                                color = PineSage
                            )
                            Text(
                                text = "Tap to show all remaining pieces (${state.remainingCount})",
                                style = MaterialTheme.typography.labelSmall,
                                color = LanternAmber
                            )
                        }
                    } else {
                        LazyRow(
                            state = trayListState,
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            items(trayPieces, key = { it.id }) { piece ->
                                val isHinted = piece.id == state.hintPieceId
                                val isSelected = piece.id == selectedPieceId
                                val isDragging = activeDrag?.piece?.id == piece.id
                                val angle = state.rotations[piece.id] ?: 0
                                val animatedAngle by animateFloatAsState(
                                    targetValue = angle.toFloat(),
                                    animationSpec = spring(stiffness = 500f),
                                    label = "piece_rot_${piece.id}"
                                )

                                Box(
                                    modifier = Modifier
                                        .size(102.dp)
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(
                                            when {
                                                isSelected -> LanternAmber.copy(alpha = 0.24f)
                                                isHinted -> LanternAmber.copy(alpha = 0.16f)
                                                else -> MidnightNavy.copy(alpha = 0.55f)
                                            }
                                        )
                                        .border(
                                            width = if (isSelected) 2.5.dp else 1.dp,
                                            color = if (isSelected) LanternAmber else SoftPineBorder.copy(alpha = 0.45f),
                                            shape = RoundedCornerShape(16.dp)
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    TrayPieceBitmap(
                                        piece = piece,
                                        animatedAngle = animatedAngle,
                                        rotationMode = state.level.rotationMode,
                                        isDragging = isDragging,
                                        onDragStart = { rootPos ->
                                            selectedPieceId = piece.id
                                            activeDrag = DragPayload(
                                                piece = piece,
                                                pointerRootPos = rootPos,
                                                rotationAngle = state.rotations[piece.id] ?: 0
                                            )
                                        },
                                        onDragMove = { rootPos ->
                                            activeDrag = activeDrag?.copy(pointerRootPos = rootPos)
                                        },
                                        onDragEnd = { rootPos ->
                                            if (boardBounds.width > 0f && boardBounds.height > 0f) {
                                                val lifted = Offset(rootPos.x, rootPos.y - fingerLiftOffsetPx)
                                                val bx = (lifted.x - boardBounds.left) / boardBounds.width * state.puzzle.boardWidth
                                                val by = (lifted.y - boardBounds.top) / boardBounds.height * state.puzzle.boardHeight
                                                val snapped = viewModel.tryPlacePiece(piece.id, bx, by)
                                                if (snapped) {
                                                    selectedPieceId = null
                                                    feedbackManager.onSnap(
                                                        view,
                                                        state.hapticsEnabled,
                                                        state.soundEnabled
                                                    )
                                                }
                                            }
                                            activeDrag = null
                                        },
                                        onTap = {
                                            if (selectedPieceId == piece.id && state.level.rotationMode != RotationMode.NONE) {
                                                viewModel.rotatePiece(piece.id)
                                                feedbackManager.onRotate(
                                                    view,
                                                    state.hapticsEnabled,
                                                    state.soundEnabled
                                                )
                                            } else {
                                                selectedPieceId = piece.id
                                            }
                                        },
                                        isHinted = isHinted,
                                        pulseAlpha = pulseAlpha
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // ---------------- Floating Lifted Dragged Piece Overlay ----------------
        activeDrag?.let { drag ->
            if (boardBounds.width > 0f && boardBounds.height > 0f) {
                val sx = boardBounds.width / state.puzzle.boardWidth.toFloat()
                val sy = boardBounds.height / state.puzzle.boardHeight.toFloat()
                val drawW = drag.piece.bitmap.width * sx
                val drawH = drag.piece.bitmap.height * sy
                val targetRoot = Offset(
                    drag.pointerRootPos.x - rootBounds.left,
                    drag.pointerRootPos.y - rootBounds.top - fingerLiftOffsetPx
                )
                val rotFloat by animateFloatAsState(
                    targetValue = drag.rotationAngle.toFloat(),
                    animationSpec = spring(stiffness = 500f),
                    label = "drag_rot"
                )
                Image(
                    bitmap = drag.piece.bitmap.asImageBitmap(),
                    contentDescription = null,
                    modifier = Modifier
                        .offset {
                            IntOffset(
                                (targetRoot.x - drawW * 0.5f).roundToInt(),
                                (targetRoot.y - drawH * 0.5f).roundToInt()
                            )
                        }
                        .size(
                            width = with(density) { drawW.toDp() },
                            height = with(density) { drawH.toDp() }
                        )
                        .graphicsLayer {
                            rotationZ = rotFloat
                            scaleX = 1.08f
                            scaleY = 1.08f
                            shadowElevation = 18f
                        }
                )
            }
        }
    }
}

@Composable
private fun TrayPieceBitmap(
    piece: JigsawPiece,
    animatedAngle: Float,
    rotationMode: RotationMode,
    isDragging: Boolean,
    isHinted: Boolean,
    pulseAlpha: Float,
    onDragStart: (Offset) -> Unit,
    onDragMove: (Offset) -> Unit,
    onDragEnd: (Offset) -> Unit,
    onTap: () -> Unit
) {
    var itemBoundsInRoot by remember { mutableStateOf(Rect.Zero) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .onGloballyPositioned { itemBoundsInRoot = it.boundsInRoot() }
            .pointerInput(piece.id, rotationMode) {
                val touchSlop = viewConfiguration.touchSlop
                awaitEachGesture {
                    val down = awaitFirstDown(requireUnconsumed = false)
                    var totalDx = 0f
                    var totalDy = 0f
                    var mode = 0 // 0 undecided, 1 drag to board, 2 scroll tray
                    var lastRootPos = itemBoundsInRoot.topLeft + down.position

                    while (true) {
                        val event = awaitPointerEvent()
                        val change = event.changes.firstOrNull { it.id == down.id } ?: break
                        lastRootPos = itemBoundsInRoot.topLeft + change.position

                        if (!change.pressed) {
                            when (mode) {
                                1 -> onDragEnd(lastRootPos)
                                0 -> onTap()
                            }
                            break
                        }

                        val delta = change.positionChange()
                        totalDx += delta.x
                        totalDy += delta.y

                        if (mode == 0) {
                            val dist = kotlin.math.hypot(totalDx.toDouble(), totalDy.toDouble()).toFloat()
                            if (dist > touchSlop) {
                                if (totalDy < -abs(totalDx) * 0.50f) {
                                    mode = 1
                                    change.consume()
                                    onDragStart(lastRootPos)
                                } else {
                                    mode = 2
                                }
                            }
                        } else if (mode == 1) {
                            change.consume()
                            onDragMove(lastRootPos)
                        }
                    }
                }
            },
        contentAlignment = Alignment.Center
    ) {
        Image(
            bitmap = piece.bitmap.asImageBitmap(),
            contentDescription = "Puzzle piece ${piece.id + 1}",
            modifier = Modifier
                .fillMaxSize()
                .padding(6.dp)
                .alpha(if (isDragging) 0.15f else 1f)
                .graphicsLayer {
                    rotationZ = animatedAngle
                }
        )

        if (piece.isEdgePiece) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(6.dp)
                    .size(7.dp)
                    .background(PineSage.copy(alpha = 0.85f), CircleShape)
            )
        }

        if (rotationMode != RotationMode.NONE && (animatedAngle.toInt() % 360) != 0) {
            Icon(
                imageVector = Icons.Rounded.RotateRight,
                contentDescription = null,
                tint = FrostSkyBlue,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(5.dp)
                    .size(14.dp)
            )
        }

        if (isHinted) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .border(
                        width = 2.dp,
                        color = LanternAmber.copy(alpha = pulseAlpha),
                        shape = RoundedCornerShape(14.dp)
                    )
            )
        }
    }
}

@Composable
private fun HelperToolPill(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    active: Boolean,
    activeColor: Color,
    badgeText: String? = null,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .height(48.dp)
            .testTag(testTag)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(50),
        color = if (active) activeColor.copy(alpha = 0.22f) else SlateDusk,
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            if (active) activeColor else SoftPineBorder
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = if (active) activeColor else WarmSnowCream,
                modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(5.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = if (active) activeColor else WarmSnowCream,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (badgeText != null) {
                Spacer(Modifier.width(4.dp))
                Box(
                    modifier = Modifier
                        .background(activeColor, CircleShape)
                        .padding(horizontal = 5.dp, vertical = 1.dp)
                ) {
                    Text(
                        text = badgeText,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = DeepEspresso
                    )
                }
            }
        }
    }
}
