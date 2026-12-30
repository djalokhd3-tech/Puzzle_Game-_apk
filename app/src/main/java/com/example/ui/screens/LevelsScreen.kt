package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.RotateRight
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.StarOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.LevelProgressEntity
import com.example.domain.LevelCatalog
import com.example.domain.LevelSpec
import com.example.domain.RotationMode
import com.example.engine.ArtworkFactory
import com.example.ui.components.LevelThumbnail
import com.example.ui.components.formatDuration
import com.example.ui.state.HubUiState
import com.example.ui.theme.DeepEspresso
import com.example.ui.theme.FrostSkyBlue
import com.example.ui.theme.LanternAmber
import com.example.ui.theme.MidnightDeep
import com.example.ui.theme.MidnightNavy
import com.example.ui.theme.PineSage
import com.example.ui.theme.SlateDusk
import com.example.ui.theme.SoftPineBlue
import com.example.ui.theme.SoftPineBorder
import com.example.ui.theme.StarGold
import com.example.ui.theme.StarMuted
import com.example.ui.theme.WarmSnowCream

@Composable
fun LevelsScreen(
    uiState: HubUiState,
    artworkFactory: ArtworkFactory,
    onSelectChapter: (Int) -> Unit,
    onLevelClick: (LevelSpec, Boolean) -> Unit,
    onOpenSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    val activeChapter = remember(uiState.selectedChapter) {
        if (uiState.selectedChapter == 0) null
        else LevelCatalog.chapters.firstOrNull { it.number == uiState.selectedChapter }
    }
    val chapterLevels = remember(uiState.selectedChapter) {
        if (uiState.selectedChapter == 0) LevelCatalog.levels
        else LevelCatalog.levels.filter { it.chapter == uiState.selectedChapter }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(Color(0xFF102438), MidnightNavy, MidnightDeep))
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp)
                .align(Alignment.TopCenter)
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Levels 1–50",
                        style = MaterialTheme.typography.displayMedium,
                        color = WarmSnowCream
                    )
                    Text(
                        text = if (activeChapter != null) {
                            "Ch. ${activeChapter.number} • ${activeChapter.title} (${activeChapter.subtitle})"
                        } else {
                            "All 50 cartoon puzzles • Easy to Extreme"
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                IconButton(
                    onClick = onOpenSettings,
                    modifier = Modifier
                        .testTag("levels_settings_button")
                        .background(SlateDusk.copy(alpha = 0.85f), CircleShape)
                        .border(1.dp, SoftPineBorder, CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Settings,
                        contentDescription = stringResource(R.string.action_settings),
                        tint = WarmSnowCream
                    )
                }
            }

            // Chapter pill selector (with All 1–50 pill!)
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item(key = "all_levels") {
                    val selected = uiState.selectedChapter == 0
                    Surface(
                        modifier = Modifier
                            .testTag("chapter_tab_all")
                            .clickable { onSelectChapter(0) },
                        shape = RoundedCornerShape(50),
                        color = if (selected) LanternAmber else SlateDusk,
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (selected) LanternAmber else SoftPineBorder
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "All 1–50",
                                style = MaterialTheme.typography.labelLarge,
                                color = if (selected) DeepEspresso else WarmSnowCream
                            )
                            Text(
                                text = "${uiState.solvedCount}/50",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (selected) DeepEspresso.copy(alpha = 0.8f) else FrostSkyBlue
                            )
                        }
                    }
                }

                items(LevelCatalog.chapters, key = { it.number }) { chapter ->
                    val selected = chapter.number == uiState.selectedChapter
                    val solved = chapter.levelRange.count { id ->
                        (uiState.progressByLevel[id]?.completedCount ?: 0) > 0
                    }
                    Surface(
                        modifier = Modifier
                            .testTag("chapter_tab_${chapter.number}")
                            .clickable { onSelectChapter(chapter.number) },
                        shape = RoundedCornerShape(50),
                        color = if (selected) LanternAmber else SlateDusk,
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (selected) LanternAmber else SoftPineBorder
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "${chapter.levelRange.first}–${chapter.levelRange.last}",
                                style = MaterialTheme.typography.labelLarge,
                                color = if (selected) DeepEspresso else WarmSnowCream
                            )
                            Text(
                                text = "$solved/10",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (selected) DeepEspresso.copy(alpha = 0.8f) else FrostSkyBlue
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(6.dp))

            // Adaptive grid of the 10 chapter levels
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 152.dp),
                contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 6.dp, bottom = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(chapterLevels, key = { it.id }) { level ->
                    val progress = uiState.progressByLevel[level.id]
                    val unlocked = progress?.isUnlocked == true || level.id == 1
                    val inProgress = uiState.activeSessionsByLevel.containsKey(level.id)
                    LevelGridCard(
                        level = level,
                        progress = progress,
                        isUnlocked = unlocked,
                        isInProgress = inProgress,
                        artworkFactory = artworkFactory,
                        onClick = { onLevelClick(level, unlocked) }
                    )
                }
            }
        }
    }
}

@Composable
private fun LevelGridCard(
    level: LevelSpec,
    progress: LevelProgressEntity?,
    isUnlocked: Boolean,
    isInProgress: Boolean,
    artworkFactory: ArtworkFactory,
    onClick: () -> Unit
) {
    val stars = progress?.bestStars ?: 0
    val bestTime = progress?.bestTimeSeconds

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("level_card_${level.id}")
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        color = SlateDusk,
        tonalElevation = if (isUnlocked) 2.dp else 0.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    width = 1.dp,
                    color = when {
                        isInProgress -> LanternAmber.copy(alpha = 0.8f)
                        stars == 3 -> PineSage.copy(alpha = 0.65f)
                        else -> SoftPineBorder.copy(alpha = 0.6f)
                    },
                    shape = RoundedCornerShape(18.dp)
                )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(4f / 3f)
                    .clip(RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp))
            ) {
                LevelThumbnail(
                    level = level,
                    artworkFactory = artworkFactory,
                    modifier = Modifier
                        .fillMaxSize()
                        .alpha(if (isUnlocked) 1f else 0.36f)
                )

                // Dark scrim for badges
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                0f to Color.Black.copy(alpha = 0.35f),
                                0.5f to Color.Transparent,
                                1f to MidnightDeep.copy(alpha = 0.65f)
                            )
                        )
                )

                // Level number badge
                Surface(
                    color = if (isUnlocked) MidnightDeep.copy(alpha = 0.78f) else SoftPineBlue.copy(alpha = 0.9f),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(8.dp)
                ) {
                    Text(
                        text = "#${level.id}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (isUnlocked) WarmSnowCream else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }

                // Grid & rotation badges
                Row(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    if (level.rotationMode != RotationMode.NONE) {
                        Surface(
                            color = MidnightDeep.copy(alpha = 0.78f),
                            shape = CircleShape
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.RotateRight,
                                contentDescription = stringResource(R.string.cd_rotate_badge),
                                tint = FrostSkyBlue,
                                modifier = Modifier
                                    .padding(4.dp)
                                    .size(13.dp)
                            )
                        }
                    }
                    Surface(
                        color = MidnightDeep.copy(alpha = 0.78f),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = level.gridLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = LanternAmber,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                        )
                    }
                }

                if (!isUnlocked) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .align(Alignment.Center)
                            .background(MidnightDeep.copy(alpha = 0.78f), CircleShape)
                            .border(1.dp, SoftPineBorder, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Lock,
                            contentDescription = stringResource(R.string.cd_locked_icon),
                            tint = WarmSnowCream.copy(alpha = 0.85f),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                } else if (isInProgress) {
                    Surface(
                        color = LanternAmber,
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(bottom = 8.dp)
                    ) {
                        Text(
                            text = "In Progress",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = DeepEspresso,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 2.dp)
                        )
                    }
                }
            }

            // Card footer
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 9.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = level.title,
                    style = MaterialTheme.typography.labelLarge,
                    color = if (isUnlocked) WarmSnowCream else MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                        for (i in 1..3) {
                            Icon(
                                imageVector = if (i <= stars) Icons.Rounded.Star else Icons.Rounded.StarOutline,
                                contentDescription = stringResource(
                                    if (i <= stars) R.string.cd_star_earned else R.string.cd_star_empty
                                ),
                                tint = if (i <= stars) StarGold else StarMuted,
                                modifier = Modifier.size(15.dp)
                            )
                        }
                    }

                    if (bestTime != null) {
                        Text(
                            text = formatDuration(bestTime),
                            style = MaterialTheme.typography.labelSmall,
                            color = PineSage
                        )
                    } else {
                        Text(
                            text = "${level.pieceCount} pcs",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
