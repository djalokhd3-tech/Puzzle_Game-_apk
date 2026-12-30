package com.example.ui.components

import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import com.example.R
import com.example.domain.LevelSpec
import com.example.engine.ArtworkFactory
import com.example.ui.theme.MidnightDeep
import com.example.ui.theme.SlateDusk
import com.example.ui.theme.SoftPineBlue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
fun LevelThumbnail(
    level: LevelSpec,
    artworkFactory: ArtworkFactory,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop
) {
    val bitmap by produceState<Bitmap?>(initialValue = null, key1 = level.id) {
        value = withContext(Dispatchers.Default) {
            artworkFactory.getOrCreateThumbnail(level)
        }
    }

    Box(
        modifier = modifier.background(
            Brush.linearGradient(listOf(SlateDusk, SoftPineBlue, MidnightDeep))
        )
    ) {
        bitmap?.let { bmp ->
            Image(
                bitmap = bmp.asImageBitmap(),
                contentDescription = stringResource(R.string.cd_level_preview, level.title),
                modifier = Modifier.fillMaxSize(),
                contentScale = contentScale
            )
        }
    }
}
