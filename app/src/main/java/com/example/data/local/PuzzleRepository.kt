package com.example.data.local

import com.example.domain.LevelCatalog
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

data class SavedBoardState(
    val levelId: Int,
    val elapsedSeconds: Int,
    val hintsUsed: Int,
    val placedIndices: Set<Int>,
    val rotations: Map<Int, Int>,
    val trayOrder: List<Int>
)

data class CompletionResult(
    val starsEarned: Int,
    val isNewBestTime: Boolean,
    val previousBestTime: Int?
)

class PuzzleRepository(
    private val dao: PuzzleDao,
    val preferencesStore: PreferencesStore
) {
    val allProgressMap: Flow<Map<Int, LevelProgressEntity>> =
        dao.observeAllProgress().map { list ->
            val byId = list.associateBy { it.levelId }
            buildMap {
                for (level in LevelCatalog.levels) {
                    val existing = byId[level.id]
                    if (existing != null) {
                        put(level.id, existing)
                    } else {
                        put(
                            level.id,
                            LevelProgressEntity(
                                levelId = level.id,
                                isUnlocked = level.id == 1
                            )
                        )
                    }
                }
            }
        }

    val activeSessionsMap: Flow<Map<Int, ActiveSessionEntity>> =
        dao.observeAllSessions().map { list -> list.associateBy { it.levelId } }

    suspend fun ensureSeeded() {
        val level1 = dao.getProgress(1)
        if (level1 == null) {
            val initial = LevelCatalog.levels.map { level ->
                LevelProgressEntity(
                    levelId = level.id,
                    isUnlocked = level.id == 1
                )
            }
            dao.upsertAllProgress(initial)
        }
    }

    suspend fun loadSavedSession(levelId: Int): SavedBoardState? {
        val entity = dao.getSession(levelId) ?: return null
        return runCatching {
            val placed = mutableSetOf<Int>()
            val placedArr = JSONArray(entity.placedIndicesJson)
            for (i in 0 until placedArr.length()) {
                placed.add(placedArr.getInt(i))
            }

            val rotations = mutableMapOf<Int, Int>()
            val rotObj = JSONObject(entity.rotationsJson)
            val keys = rotObj.keys()
            while (keys.hasNext()) {
                val key = keys.next()
                rotations[key.toInt()] = rotObj.getInt(key)
            }

            val trayOrder = mutableListOf<Int>()
            val trayArr = JSONArray(entity.trayOrderJson)
            for (i in 0 until trayArr.length()) {
                trayOrder.add(trayArr.getInt(i))
            }

            SavedBoardState(
                levelId = entity.levelId,
                elapsedSeconds = entity.elapsedSeconds,
                hintsUsed = entity.hintsUsed,
                placedIndices = placed,
                rotations = rotations,
                trayOrder = trayOrder
            )
        }.getOrNull()
    }

    suspend fun saveSession(state: SavedBoardState) {
        val placedArr = JSONArray()
        state.placedIndices.sorted().forEach { placedArr.put(it) }

        val rotObj = JSONObject()
        state.rotations.forEach { (id, angle) -> rotObj.put(id.toString(), angle) }

        val trayArr = JSONArray()
        state.trayOrder.forEach { trayArr.put(it) }

        dao.upsertSession(
            ActiveSessionEntity(
                levelId = state.levelId,
                elapsedSeconds = state.elapsedSeconds,
                hintsUsed = state.hintsUsed,
                placedIndicesJson = placedArr.toString(),
                rotationsJson = rotObj.toString(),
                trayOrderJson = trayArr.toString(),
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun deleteSession(levelId: Int) {
        dao.deleteSession(levelId)
    }

    suspend fun recordLevelCompletion(
        levelId: Int,
        elapsedSeconds: Int,
        starsEarned: Int
    ): CompletionResult {
        val existing = dao.getProgress(levelId) ?: LevelProgressEntity(
            levelId = levelId,
            isUnlocked = true
        )
        val previousBest = existing.bestTimeSeconds
        val isNewBest = previousBest == null || elapsedSeconds < previousBest
        val newBestTime = if (isNewBest) elapsedSeconds else previousBest
        val newBestStars = maxOf(existing.bestStars, starsEarned)

        dao.upsertProgress(
            existing.copy(
                isUnlocked = true,
                bestTimeSeconds = newBestTime,
                bestStars = newBestStars,
                completedCount = existing.completedCount + 1,
                lastPlayedAt = System.currentTimeMillis()
            )
        )

        if (levelId < LevelCatalog.levels.size) {
            val nextId = levelId + 1
            val nextExisting = dao.getProgress(nextId)
            if (nextExisting == null) {
                dao.upsertProgress(
                    LevelProgressEntity(
                        levelId = nextId,
                        isUnlocked = true
                    )
                )
            } else if (!nextExisting.isUnlocked) {
                dao.upsertProgress(nextExisting.copy(isUnlocked = true))
            }
        }

        dao.deleteSession(levelId)

        return CompletionResult(
            starsEarned = starsEarned,
            isNewBestTime = isNewBest,
            previousBestTime = previousBest
        )
    }

    suspend fun resetAllProgress() {
        dao.clearAllSessions()
        dao.clearAllProgress()
        ensureSeeded()
    }
}
