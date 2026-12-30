package com.example.ui.state

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.local.ActiveSessionEntity
import com.example.data.local.LevelProgressEntity
import com.example.data.local.PuzzleRepository
import com.example.data.local.UserPreferences
import com.example.domain.LevelCatalog
import com.example.domain.LevelSpec
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class HubUiState(
    val progressByLevel: Map<Int, LevelProgressEntity> = emptyMap(),
    val activeSessionsByLevel: Map<Int, ActiveSessionEntity> = emptyMap(),
    val preferences: UserPreferences = UserPreferences(),
    val selectedChapter: Int = 1,
    val solvedCount: Int = 0,
    val totalStars: Int = 0,
    val maxStars: Int = LevelCatalog.levels.size * 3,
    val frontierLevel: LevelSpec = LevelCatalog.levels.first(),
    val resumeSession: ActiveSessionEntity? = null,
    val showSettings: Boolean = false
)

class VistaViewModel(
    private val repository: PuzzleRepository
) : ViewModel() {

    private val selectedChapter = MutableStateFlow(0)
    private val showSettings = MutableStateFlow(false)

    val uiState: StateFlow<HubUiState> = combine(
        repository.allProgressMap,
        repository.activeSessionsMap,
        repository.preferencesStore.preferences,
        selectedChapter,
        showSettings
    ) { progressMap, sessionsMap, prefs, chapter, settingsOpen ->
        val solved = progressMap.values.count { it.completedCount > 0 }
        val stars = progressMap.values.sumOf { it.bestStars }
        val latestSession = sessionsMap.values.maxByOrNull { it.updatedAt }
        val nextUnsolved = LevelCatalog.levels.firstOrNull { level ->
            val p = progressMap[level.id]
            (p?.isUnlocked == true) && (p.completedCount == 0)
        } ?: LevelCatalog.levels.last()
        val frontier = latestSession?.let { LevelCatalog.getLevel(it.levelId) } ?: nextUnsolved

        HubUiState(
            progressByLevel = progressMap,
            activeSessionsByLevel = sessionsMap,
            preferences = prefs,
            selectedChapter = chapter,
            solvedCount = solved,
            totalStars = stars,
            frontierLevel = frontier,
            resumeSession = latestSession,
            showSettings = settingsOpen
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = HubUiState()
    )

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
        }
    }

    fun selectChapter(chapterNumber: Int) {
        selectedChapter.value = chapterNumber.coerceIn(0, LevelCatalog.chapters.size)
    }

    fun setSettingsVisible(visible: Boolean) {
        showSettings.value = visible
    }

    fun setHapticsEnabled(enabled: Boolean) {
        viewModelScope.launch { repository.preferencesStore.setHapticsEnabled(enabled) }
    }

    fun setSoundEnabled(enabled: Boolean) {
        viewModelScope.launch { repository.preferencesStore.setSoundEnabled(enabled) }
    }

    fun setDefaultGhostEnabled(enabled: Boolean) {
        viewModelScope.launch { repository.preferencesStore.setDefaultGhostEnabled(enabled) }
    }

    fun resetAllProgress() {
        viewModelScope.launch {
            repository.resetAllProgress()
            selectedChapter.value = 1
            showSettings.value = false
        }
    }

    class Factory(private val repository: PuzzleRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return VistaViewModel(repository) as T
        }
    }
}
