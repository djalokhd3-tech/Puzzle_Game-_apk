package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.RotateRight
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.ChapterSpec
import com.example.domain.LevelCatalog
import com.example.domain.RotationMode
import com.example.engine.ArtworkFactory
import com.example.ui.components.LevelThumbnail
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
import com.example.ui.theme.WarmSnowCream

@Composable
fun HomeScreen(
    uiState: HubUiState,
    artworkFactory: ArtworkFactory,
    onPlayLevel: (Int) -> Unit,
    onOpenChapter: (Int) -> Unit,
    onOpenSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    val progressFraction by animateFloatAsState(
        targetValue = (uiState.solvedCount.toFloat() / LevelCatalog.levels.size.toFloat()).coerceIn(0f, 1f),
        animationSpec = spring(),
        label = "journey_progress"
    )
    val frontier = uiState.frontierLevel
    val hasResume = uiState.resumeSession != null && uiState.resumeSession.levelId == frontier.id

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF102438), MidnightNavy, MidnightDeep)
                )
            )
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 640.dp)
                .align(Alignment.TopCenter),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            // Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = stringResource(R.string.app_name),
                            style = MaterialTheme.typography.displayMedium,
                            color = WarmSnowCream
                        )
                        Text(
                            text = stringResource(R.string.tagline),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(
                        onClick = onOpenSettings,
                        modifier = Modifier
                            .testTag("home_settings_button")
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
            }

            // Hero Featured Level Card
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(4f / 3.15f)
                        .testTag("home_hero_card")
                        .clickable { onPlayLevel(frontier.id) },
                    shape = RoundedCornerShape(26.dp),
                    colors = CardDefaults.cardColors(containerColor = SlateDusk),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        LevelThumbnail(
                            level = frontier,
                            artworkFactory = artworkFactory,
                            modifier = Modifier.fillMaxSize()
                        )

                        // Rich twilight gradient scrim
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        0f to Color.Black.copy(alpha = 0.25f),
                                        0.48f to Color.Black.copy(alpha = 0.12f),
                                        1f to MidnightDeep.copy(alpha = 0.92f)
                                    )
                                )
                        )

                        // Top badges
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            HeroPill(
                                text = "Level ${frontier.id} • ${frontier.difficultyLabel}",
                                bgColor = MidnightDeep.copy(alpha = 0.72f),
                                textColor = WarmSnowCream
                            )
                            HeroPill(
                                text = frontier.gridLabel,
                                bgColor = MidnightDeep.copy(alpha = 0.72f),
                                textColor = LanternAmber
                            )
                            if (frontier.rotationMode != RotationMode.NONE) {
                                Surface(
                                    color = MidnightDeep.copy(alpha = 0.72f),
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.RotateRight,
                                            contentDescription = stringResource(R.string.cd_rotate_badge),
                                            tint = FrostSkyBlue,
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Text(
                                            text = if (frontier.rotationMode == RotationMode.HALF_TURN) "180°" else "90°",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = FrostSkyBlue
                                        )
                                    }
                                }
                            }
                        }

                        // Bottom hero content
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .align(Alignment.BottomCenter)
                                .padding(18.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Bottom
                        ) {
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(end = 12.dp)
                            ) {
                                Text(
                                    text = if (hasResume) "Continue Puzzle" else "Next Vista",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = LanternAmber
                                )
                                Text(
                                    text = frontier.title,
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = WarmSnowCream,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                val subtitleText = if (hasResume) {
                                    "Saved session in progress • ${frontier.pieceCount} pieces"
                                } else {
                                    "${frontier.pieceCount} interlocking pieces"
                                }
                                Text(
                                    text = subtitleText,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = WarmSnowCream.copy(alpha = 0.80f)
                                )
                            }

                            Button(
                                onClick = { onPlayLevel(frontier.id) },
                                modifier = Modifier.testTag("home_play_button"),
                                shape = RoundedCornerShape(50),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = LanternAmber,
                                    contentColor = DeepEspresso
                                ),
                                contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.PlayArrow,
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text(
                                    text = stringResource(
                                        if (hasResume) R.string.action_resume else R.string.action_play
                                    ),
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        }
                    }
                }
            }

            // Progress Summary Card
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = SlateDusk,
                    tonalElevation = 2.dp
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, SoftPineBorder.copy(alpha = 0.7f), RoundedCornerShape(20.dp))
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(34.dp)
                                        .background(SoftPineBlue, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.GridView,
                                        contentDescription = null,
                                        tint = PineSage,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                                Column {
                                    Text(
                                        text = "${uiState.solvedCount} / ${LevelCatalog.levels.size} Solved",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = WarmSnowCream
                                    )
                                    Text(
                                        text = "Easy to Extreme Mastery",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            Surface(
                                color = SoftPineBlue,
                                shape = RoundedCornerShape(50)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Star,
                                        contentDescription = stringResource(R.string.cd_star_earned),
                                        tint = StarGold,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = "${uiState.totalStars}/${uiState.maxStars}",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = WarmSnowCream
                                    )
                                }
                            }
                        }

                        LinearProgressIndicator(
                            progress = { progressFraction },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(50)),
                            color = LanternAmber,
                            trackColor = SoftPineBlue,
                            strokeCap = StrokeCap.Round
                        )
                    }
                }
            }

            // Chapters Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Cartoon Chapters",
                        style = MaterialTheme.typography.titleLarge,
                        color = WarmSnowCream
                    )
                    Text(
                        text = "Levels 1–50",
                        style = MaterialTheme.typography.labelMedium,
                        color = FrostSkyBlue
                    )
                }
            }

            // Chapter Cards
            items(LevelCatalog.chapters, key = { it.number }) { chapter ->
                val solvedInChapter = chapter.levelRange.count { id ->
                    (uiState.progressByLevel[id]?.completedCount ?: 0) > 0
                }
                val unlockedInChapter = chapter.levelRange.count { id ->
                    uiState.progressByLevel[id]?.isUnlocked == true
                }
                val chapterStars = chapter.levelRange.sumOf { id ->
                    uiState.progressByLevel[id]?.bestStars ?: 0
                }
                ChapterJourneyRow(
                    chapter = chapter,
                    solvedCount = solvedInChapter,
                    unlockedCount = unlockedInChapter,
                    starsEarned = chapterStars,
                    artworkFactory = artworkFactory,
                    onClick = { onOpenChapter(chapter.number) }
                )
            }
        }
    }
}

@Composable
private fun HeroPill(text: String, bgColor: Color, textColor: Color) {
    Surface(color = bgColor, shape = RoundedCornerShape(50)) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = textColor,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
        )
    }
}

@Composable
private fun ChapterJourneyRow(
    chapter: ChapterSpec,
    solvedCount: Int,
    unlockedCount: Int,
    starsEarned: Int,
    artworkFactory: ArtworkFactory,
    onClick: () -> Unit
) {
    val previewLevel = LevelCatalog.getLevel(chapter.levelRange.first)
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("chapter_card_${chapter.number}")
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        color = SlateDusk,
        tonalElevation = 1.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, SoftPineBorder.copy(alpha = 0.55f), RoundedCornerShape(20.dp))
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            LevelThumbnail(
                level = previewLevel,
                artworkFactory = artworkFactory,
                modifier = Modifier
                    .size(width = 84.dp, height = 66.dp)
                    .clip(RoundedCornerShape(14.dp))
            )

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "CH. ${chapter.number} • LV. ${chapter.levelRange.first}–${chapter.levelRange.last}",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (unlockedCount > 0) LanternAmber else MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = chapter.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = WarmSnowCream,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = chapter.subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "$solvedCount/10",
                    style = MaterialTheme.typography.labelLarge,
                    color = if (solvedCount == 10) PineSage else WarmSnowCream
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Star,
                        contentDescription = null,
                        tint = StarGold,
                        modifier = Modifier.size(13.dp)
                    )
                    Text(
                        text = "$starsEarned",
                        style = MaterialTheme.typography.labelSmall,
                        color = StarGold
                    )
                    Spacer(Modifier.width(2.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(15.dp)
                    )
                }
            }
        }
    }
}
