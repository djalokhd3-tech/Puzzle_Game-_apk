package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.domain.LevelCatalog
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LevelsScreen
import com.example.ui.screens.PuzzleBoardScreen
import com.example.ui.screens.SettingsSheet
import com.example.ui.state.PuzzleGameViewModel
import com.example.ui.state.VistaViewModel
import com.example.ui.theme.DeepEspresso
import com.example.ui.theme.LanternAmber
import com.example.ui.theme.MidnightNavy
import com.example.ui.theme.MistBlue
import com.example.ui.theme.SlateDusk
import com.example.ui.theme.SoftPineBlue
import com.example.ui.theme.VistaJigsawTheme
import com.example.ui.theme.WarmSnowCream
import kotlinx.coroutines.launch

private sealed interface AppRoute {
    data object Home : AppRoute
    data object Levels : AppRoute
    data class Play(val levelId: Int) : AppRoute
}

class MainActivity : ComponentActivity() {

    private lateinit var appContainer: AppContainer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        appContainer = AppContainer(applicationContext)

        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )

        setContent {
            VistaJigsawTheme {
                VistaJigsawApp(appContainer = appContainer)
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        if (::appContainer.isInitialized) {
            appContainer.feedbackManager.release()
        }
    }
}

@Composable
private fun VistaJigsawApp(appContainer: AppContainer) {
    val vistaViewModel: VistaViewModel = viewModel(
        factory = VistaViewModel.Factory(appContainer.repository)
    )
    val hubState by vistaViewModel.uiState.collectAsStateWithLifecycle()

    var currentRoute by remember { mutableStateOf<AppRoute>(AppRoute.Home) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    fun showMessage(msg: String) {
        scope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(
                message = msg,
                duration = SnackbarDuration.Short
            )
        }
    }

    // Back from Levels returns smoothly to Home
    if (currentRoute is AppRoute.Levels) {
        BackHandler { currentRoute = AppRoute.Home }
    }

    val showBottomBar = currentRoute !is AppRoute.Play

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MidnightNavy,
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState) { data ->
                Snackbar(
                    snackbarData = data,
                    containerColor = SoftPineBlue,
                    contentColor = WarmSnowCream,
                    actionColor = LanternAmber
                )
            }
        },
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = SlateDusk,
                    contentColor = WarmSnowCream,
                    windowInsets = WindowInsets.navigationBars
                ) {
                    val isHome = currentRoute is AppRoute.Home
                    val isLevels = currentRoute is AppRoute.Levels

                    NavigationBarItem(
                        selected = isHome,
                        onClick = { currentRoute = AppRoute.Home },
                        modifier = Modifier.testTag("nav_home_tab"),
                        icon = {
                            Icon(
                                imageVector = if (isHome) Icons.Rounded.Home else Icons.Outlined.Home,
                                contentDescription = stringResource(R.string.nav_home)
                            )
                        },
                        label = {
                            Text(
                                text = stringResource(R.string.nav_home),
                                style = MaterialTheme.typography.labelMedium
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = DeepEspresso,
                            selectedTextColor = LanternAmber,
                            indicatorColor = LanternAmber,
                            unselectedIconColor = MistBlue,
                            unselectedTextColor = MistBlue
                        )
                    )

                    NavigationBarItem(
                        selected = isLevels,
                        onClick = { currentRoute = AppRoute.Levels },
                        modifier = Modifier.testTag("nav_levels_tab"),
                        icon = {
                            Icon(
                                imageVector = if (isLevels) Icons.Rounded.GridView else Icons.Outlined.GridView,
                                contentDescription = stringResource(R.string.nav_levels)
                            )
                        },
                        label = {
                            Text(
                                text = stringResource(R.string.nav_levels),
                                style = MaterialTheme.typography.labelMedium
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = DeepEspresso,
                            selectedTextColor = LanternAmber,
                            indicatorColor = LanternAmber,
                            unselectedIconColor = MistBlue,
                            unselectedTextColor = MistBlue
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    top = if (showBottomBar) innerPadding.calculateTopPadding() else 0.dp,
                    bottom = if (showBottomBar) innerPadding.calculateBottomPadding() else 0.dp
                )
        ) {
            Crossfade(
                targetState = currentRoute,
                animationSpec = tween(220),
                label = "route_crossfade"
            ) { route ->
                when (route) {
                    is AppRoute.Home -> {
                        HomeScreen(
                            uiState = hubState,
                            artworkFactory = appContainer.artworkFactory,
                            onPlayLevel = { levelId ->
                                currentRoute = AppRoute.Play(levelId)
                            },
                            onOpenChapter = { chapterNum ->
                                vistaViewModel.selectChapter(chapterNum)
                                currentRoute = AppRoute.Levels
                            },
                            onOpenSettings = { vistaViewModel.setSettingsVisible(true) }
                        )
                    }

                    is AppRoute.Levels -> {
                        LevelsScreen(
                            uiState = hubState,
                            artworkFactory = appContainer.artworkFactory,
                            onSelectChapter = { vistaViewModel.selectChapter(it) },
                            onLevelClick = { level, unlocked ->
                                if (unlocked) {
                                    currentRoute = AppRoute.Play(level.id)
                                } else {
                                    showMessage("Complete Level ${(level.id - 1).coerceAtLeast(1)} to unlock")
                                }
                            },
                            onOpenSettings = { vistaViewModel.setSettingsVisible(true) }
                        )
                    }

                    is AppRoute.Play -> {
                        val gameViewModel: PuzzleGameViewModel = viewModel(
                            key = "puzzle_level_${route.levelId}",
                            factory = PuzzleGameViewModel.Factory(
                                levelId = route.levelId,
                                repository = appContainer.repository,
                                artworkFactory = appContainer.artworkFactory
                            )
                        )
                        PuzzleBoardScreen(
                            viewModel = gameViewModel,
                            feedbackManager = appContainer.feedbackManager,
                            onBack = {
                                val chapter = LevelCatalog.getLevel(route.levelId).chapter
                                vistaViewModel.selectChapter(chapter)
                                currentRoute = AppRoute.Levels
                            },
                            onOpenNextLevel = { nextId ->
                                currentRoute = AppRoute.Play(nextId)
                            },
                            onShowMessage = ::showMessage
                        )
                    }
                }
            }
        }
    }

    if (hubState.showSettings) {
        SettingsSheet(
            preferences = hubState.preferences,
            onDismiss = { vistaViewModel.setSettingsVisible(false) },
            onToggleHaptics = { vistaViewModel.setHapticsEnabled(it) },
            onToggleSound = { vistaViewModel.setSoundEnabled(it) },
            onToggleDefaultGhost = { vistaViewModel.setDefaultGhostEnabled(it) },
            onResetProgress = {
                vistaViewModel.resetAllProgress()
                showMessage("Progress reset. Start fresh from Level 1!")
            }
        )
    }
}
