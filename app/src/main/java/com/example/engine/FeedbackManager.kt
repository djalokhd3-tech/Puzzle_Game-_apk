package com.example.engine

import android.media.AudioManager
import android.media.ToneGenerator
import android.view.HapticFeedbackConstants
import android.view.View

/**
 * Provides subtle tactile haptics and gentle chime audio cues with zero permissions required.
 */
class FeedbackManager {
    private var toneGenerator: ToneGenerator? = null

    private fun ensureTone(): ToneGenerator? {
        if (toneGenerator == null) {
            toneGenerator = runCatching {
                ToneGenerator(AudioManager.STREAM_MUSIC, 28)
            }.getOrNull()
        }
        return toneGenerator
    }

    fun onSnap(view: View?, hapticsEnabled: Boolean, soundEnabled: Boolean) {
        if (hapticsEnabled) {
            view?.performHapticFeedback(HapticFeedbackConstants.CONFIRM)
        }
        if (soundEnabled) {
            runCatching { ensureTone()?.startTone(ToneGenerator.TONE_PROP_ACK, 70) }
        }
    }

    fun onRotate(view: View?, hapticsEnabled: Boolean, soundEnabled: Boolean) {
        if (hapticsEnabled) {
            view?.performHapticFeedback(HapticFeedbackConstants.CLOCK_TICK)
        }
        if (soundEnabled) {
            runCatching { ensureTone()?.startTone(ToneGenerator.TONE_PROP_BEEP, 35) }
        }
    }

    fun onWrongAngle(view: View?, hapticsEnabled: Boolean) {
        if (hapticsEnabled) {
            view?.performHapticFeedback(HapticFeedbackConstants.REJECT)
        }
    }

    fun onComplete(view: View?, hapticsEnabled: Boolean, soundEnabled: Boolean) {
        if (hapticsEnabled) {
            view?.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS)
        }
        if (soundEnabled) {
            runCatching { ensureTone()?.startTone(ToneGenerator.TONE_PROP_BEEP2, 180) }
        }
    }

    fun release() {
        runCatching { toneGenerator?.release() }
        toneGenerator = null
    }
}
