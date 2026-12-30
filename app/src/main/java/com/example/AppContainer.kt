package com.example

import android.content.Context
import com.example.data.local.PreferencesStore
import com.example.data.local.PuzzleRepository
import com.example.data.local.VistaDatabase
import com.example.engine.ArtworkFactory
import com.example.engine.FeedbackManager

class AppContainer(context: Context) {
    private val appContext = context.applicationContext
    val database: VistaDatabase = VistaDatabase.getInstance(appContext)
    val preferencesStore: PreferencesStore = PreferencesStore(appContext)
    val repository: PuzzleRepository = PuzzleRepository(
        dao = database.puzzleDao(),
        preferencesStore = preferencesStore
    )
    val artworkFactory: ArtworkFactory = ArtworkFactory(appContext)
    val feedbackManager: FeedbackManager = FeedbackManager()
}
