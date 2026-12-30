package com.example.engine.scenes

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RadialGradient
import android.graphics.RectF
import android.graphics.Shader
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

/**
 * Shared bold-outlined storybook cartoon drawing primitives.
 * All helpers guarantee zero animals, zero birds, zero fish, and zero humans.
 */
object CartoonDrawUtils {
    const val W = 1200
    const val H = 900
    const val WF = 1200f
    const val HF = 900f

    val inkColor: Int = Color.rgb(34, 24, 58)

    fun ink(width: Float = 8f, color: Int = inkColor): Paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        this.color = color
        style = Paint.Style.STROKE
        strokeWidth = width
        strokeJoin = Paint.Join.ROUND
        strokeCap = Paint.Cap.ROUND
    }

    fun fill(color: Int): Paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        this.color = color
        style = Paint.Style.FILL
    }

    fun sky(c: Canvas, vararg colors: Int) {
        c.drawRect(
            0f, 0f, WF, HF,
            Paint().apply {
                shader = LinearGradient(0f, 0f, 0f, HF, colors, null, Shader.TileMode.CLAMP)
            }
        )
    }

    fun sun(c: Canvas, cx: Float, cy: Float, r: Float, core: Int = Color.rgb(255, 224, 86), glow: Int = Color.argb(95, 255, 210, 90)) {
        c.drawCircle(
            cx, cy, r * 1.9f,
            Paint(Paint.ANTI_ALIAS_FLAG).apply {
                shader = RadialGradient(cx, cy, r * 1.9f, glow, Color.TRANSPARENT, Shader.TileMode.CLAMP)
            }
        )
        c.drawCircle(cx, cy, r, fill(core))
        c.drawCircle(cx, cy, r, ink(8f))
    }

    fun moon(c: Canvas, cx: Float, cy: Float, r: Float, skyColor: Int) {
        c.drawCircle(
            cx, cy, r * 1.75f,
            Paint(Paint.ANTI_ALIAS_FLAG).apply {
                shader = RadialGradient(cx, cy, r * 1.75f, Color.argb(90, 255, 244, 195), Color.TRANSPARENT, Shader.TileMode.CLAMP)
            }
        )
        c.drawCircle(cx, cy, r, fill(Color.rgb(255, 245, 200)))
        c.drawCircle(cx, cy, r, ink(7f))
        c.drawCircle(cx + r * 0.42f, cy - r * 0.2f, r * 0.85f, fill(skyColor))
    }

    fun cloud(c: Canvas, cx: Float, cy: Float, scale: Float = 1f, color: Int = Color.WHITE) {
        val p = fill(color)
        val k = ink(6f)
        val puffs = listOf(
            Triple(-52f * scale, 12f * scale, 34f * scale),
            Triple(-22f * scale, -18f * scale, 42f * scale),
            Triple(22f * scale, -14f * scale, 40f * scale),
            Triple(54f * scale, 12f * scale, 32f * scale),
            Triple(0f, 16f * scale, 38f * scale)
        )
        puffs.forEach { (ox, oy, r) -> c.drawCircle(cx + ox, cy + oy, r, k) }
        puffs.forEach { (ox, oy, r) -> c.drawCircle(cx + ox, cy + oy, r, p) }
    }

    fun sparkle(c: Canvas, cx: Float, cy: Float, r: Float, color: Int = Color.rgb(255, 244, 138)) {
        val path = Path().apply {
            moveTo(cx, cy - r)
            quadTo(cx + r * 0.18f, cy - r * 0.18f, cx + r, cy)
            quadTo(cx + r * 0.18f, cy + r * 0.18f, cx, cy + r)
            quadTo(cx - r * 0.18f, cy + r * 0.18f, cx - r, cy)
            quadTo(cx - r * 0.18f, cy - r * 0.18f, cx, cy - r)
            close()
        }
        c.drawPath(path, fill(color))
    }

    fun stars(c: Canvas, count: Int, seed: Int, maxY: Float = HF * 0.6f) {
        val rng = Random(seed)
        val palette = intArrayOf(Color.WHITE, Color.rgb(255, 244, 138), Color.rgb(162, 242, 255))
        repeat(count) {
            sparkle(
                c,
                rng.nextFloat() * WF,
                rng.nextFloat() * maxY,
                7f + rng.nextFloat() * 17f,
                palette[rng.nextInt(palette.size)]
            )
        }
    }

    fun hill(c: Canvas, yFrac: Float, amp: Float, phase: Float, color: Int, freq: Double = 2.0) {
        val p = Path().apply { moveTo(-10f, HF + 10f) }
        for (x in -10..W + 10 step 24) {
            val t = x / WF
            p.lineTo(x.toFloat(), HF * yFrac + sin(t * PI * freq + phase).toFloat() * amp)
        }
        p.lineTo(WF + 10f, HF + 10f)
        p.close()
        c.drawPath(p, fill(color))
        c.drawPath(p, ink(8f))
    }

    fun pineTree(c: Canvas, cx: Float, baseY: Float, h: Float, leaf: Int = Color.rgb(48, 178, 112), snow: Boolean = false) {
        val k = ink(7f)
        val trunk = RectF(cx - h * 0.08f, baseY - h * 0.25f, cx + h * 0.08f, baseY)
        c.drawRect(trunk, fill(Color.rgb(138, 86, 48)))
        c.drawRect(trunk, k)

        for (i in 0..2) {
            val topY = baseY - h + i * h * 0.22f
            val botY = baseY - h * (0.56f - i * 0.18f)
            val halfW = h * (0.20f + i * 0.10f)
            val tri = Path().apply {
                moveTo(cx, topY)
                lineTo(cx + halfW, botY)
                quadTo(cx, botY + 14f, cx - halfW, botY)
                close()
            }
            c.drawPath(tri, fill(leaf))
            c.drawPath(tri, k)
            if (snow) {
                val cap = Path().apply {
                    moveTo(cx, topY)
                    lineTo(cx + halfW * 0.55f, topY + (botY - topY) * 0.45f)
                    quadTo(cx, topY + (botY - topY) * 0.62f, cx - halfW * 0.55f, topY + (botY - topY) * 0.45f)
                    close()
                }
                c.drawPath(cap, fill(Color.WHITE))
            }
        }
    }

    fun roundTree(c: Canvas, cx: Float, baseY: Float, h: Float, leaf: Int, highlight: Int? = null) {
        val k = ink(7f)
        c.drawRoundRect(
            RectF(cx - h * 0.08f, baseY - h * 0.45f, cx + h * 0.08f, baseY),
            8f, 8f, fill(Color.rgb(154, 96, 52))
        )
        c.drawRoundRect(
            RectF(cx - h * 0.08f, baseY - h * 0.45f, cx + h * 0.08f, baseY),
            8f, 8f, k
        )
        val r = h * 0.34f
        c.drawCircle(cx, baseY - h * 0.62f, r, fill(leaf))
        c.drawCircle(cx, baseY - h * 0.62f, r, k)
        if (highlight != null) {
            c.drawCircle(cx - r * 0.28f, baseY - h * 0.72f, r * 0.42f, fill(highlight))
        }
    }

    fun palmTree(c: Canvas, bx: Float, by: Float, height: Float, leanRight: Boolean) {
        val dir = if (leanRight) 1f else -1f
        val tx = bx + dir * height * 0.26f
        val ty = by - height
        val trunk = Path().apply {
            moveTo(bx - 16f, by)
            quadTo(bx + dir * 24f, by - height * 0.5f, tx - 9f, ty)
            lineTo(tx + 9f, ty)
            quadTo(bx + dir * 56f, by - height * 0.5f, bx + 16f, by)
            close()
        }
        c.drawPath(trunk, fill(Color.rgb(186, 122, 64)))
        c.drawPath(trunk, ink(7f))

        val leafFill = fill(Color.rgb(58, 198, 98))
        val leafInk = ink(6f)
        for (a in listOf(-145, -105, -55, -20, 20, 155)) {
            c.save()
            c.translate(tx, ty)
            c.rotate(a.toFloat())
            val frond = Path().apply {
                moveTo(0f, 0f)
                quadTo(65f, -34f, 128f, 12f)
                quadTo(58f, 8f, 0f, 0f)
                close()
            }
            c.drawPath(frond, leafFill)
            c.drawPath(frond, leafInk)
            c.restore()
        }
    }

    fun roundedBox(c: Canvas, l: Float, t: Float, r: Float, b: Float, rad: Float, color: Int, strokeW: Float = 8f) {
        val rect = RectF(l, t, r, b)
        c.drawRoundRect(rect, rad, rad, fill(color))
        c.drawRoundRect(rect, rad, rad, ink(strokeW))
    }

    fun circle(c: Canvas, cx: Float, cy: Float, r: Float, color: Int, strokeW: Float = 8f) {
        c.drawCircle(cx, cy, r, fill(color))
        c.drawCircle(cx, cy, r, ink(strokeW))
    }

    fun rainbow(c: Canvas, cx: Float, cy: Float, maxR: Float, thickness: Float = 28f) {
        val cols = intArrayOf(
            Color.rgb(255, 92, 114),
            Color.rgb(255, 178, 72),
            Color.rgb(255, 238, 92),
            Color.rgb(98, 228, 138),
            Color.rgb(92, 198, 255),
            Color.rgb(168, 112, 255)
        )
        cols.forEachIndexed { idx, col ->
            val r = maxR - idx * (thickness - 2f)
            c.drawArc(
                RectF(cx - r, cy - r, cx + r, cy + r),
                180f, 180f, false,
                Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    color = col
                    style = Paint.Style.STROKE
                    strokeWidth = thickness
                }
            )
        }
    }

    fun flower(c: Canvas, cx: Float, cy: Float, r: Float, petal: Int, center: Int = Color.rgb(255, 218, 68)) {
        val p = fill(petal)
        for (i in 0..4) {
            val a = i * (2.0 * PI / 5.0)
            c.drawCircle(cx + cos(a).toFloat() * r, cy + sin(a).toFloat() * r, r * 0.62f, p)
        }
        c.drawCircle(cx, cy, r * 0.56f, fill(center))
    }

    fun waveBand(c: Canvas, y: Float, amp: Float, color: Int, bottomY: Float = HF) {
        val p = Path().apply { moveTo(0f, bottomY) }
        for (x in 0..W step 24) {
            p.lineTo(x.toFloat(), y + sin(x * 0.018).toFloat() * amp)
        }
        p.lineTo(WF, bottomY)
        p.close()
        c.drawPath(p, fill(color))
        c.drawPath(p, ink(7f))
    }
}
