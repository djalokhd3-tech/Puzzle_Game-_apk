package com.example.engine.scenes

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Shader
import com.example.engine.scenes.CartoonDrawUtils.HF
import com.example.engine.scenes.CartoonDrawUtils.W
import com.example.engine.scenes.CartoonDrawUtils.WF
import com.example.engine.scenes.CartoonDrawUtils.circle
import com.example.engine.scenes.CartoonDrawUtils.cloud
import com.example.engine.scenes.CartoonDrawUtils.fill
import com.example.engine.scenes.CartoonDrawUtils.flower
import com.example.engine.scenes.CartoonDrawUtils.hill
import com.example.engine.scenes.CartoonDrawUtils.ink
import com.example.engine.scenes.CartoonDrawUtils.moon
import com.example.engine.scenes.CartoonDrawUtils.palmTree
import com.example.engine.scenes.CartoonDrawUtils.pineTree
import com.example.engine.scenes.CartoonDrawUtils.rainbow
import com.example.engine.scenes.CartoonDrawUtils.roundTree
import com.example.engine.scenes.CartoonDrawUtils.roundedBox
import com.example.engine.scenes.CartoonDrawUtils.sky
import com.example.engine.scenes.CartoonDrawUtils.sparkle
import com.example.engine.scenes.CartoonDrawUtils.stars
import com.example.engine.scenes.CartoonDrawUtils.sun
import com.example.engine.scenes.CartoonDrawUtils.waveBand
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

/** Levels 21–35: 15 completely distinct bold-outlined cartoon scenes (no animals/humans). */
object CartoonScenesB {

    fun autumnPagoda(c: Canvas) {
        sky(c, Color.rgb(255, 168, 92), Color.rgb(255, 224, 148), Color.rgb(255, 246, 206))
        sun(c, 920f, 180f, 88f)
        hill(c, 0.72f, 36f, 0.5f, Color.rgb(228, 126, 48))
        roundTree(c, 165f, 710f, 290f, Color.rgb(235, 92, 46), Color.rgb(255, 178, 72))
        roundTree(c, 1025f, 715f, 300f, Color.rgb(245, 158, 42), Color.rgb(255, 224, 92))
        // Multi-tiered golden & red Pagoda
        for (tier in 0..3) {
            val w = 310f - tier * 54f
            val by = 710f - tier * 126f
            val ty = by - 96f
            roundedBox(c, 600f - w * 0.5f, ty, 600f + w * 0.5f, by, 10f, Color.rgb(255, 242, 212), 8f)
            roundedBox(c, 600f - 28f, ty + 20f, 600f + 28f, by, 12f, Color.rgb(224, 64, 54), 6f)
            val roof = Path().apply {
                moveTo(600f - w * 0.74f, ty + 8f)
                quadTo(600f, ty - 48f, 600f + w * 0.74f, ty + 8f)
                lineTo(600f + w * 0.62f, ty + 24f)
                lineTo(600f - w * 0.62f, ty + 24f)
                close()
            }
            c.drawPath(roof, fill(Color.rgb(218, 58, 52))); c.drawPath(roof, ink(8f))
        }
        c.drawLine(600f, 210f, 600f, 118f, ink(10f, Color.rgb(255, 206, 68)))
        circle(c, 600f, 112f, 16f, Color.rgb(255, 214, 72), 6f)
    }

    fun crystalCave(c: Canvas) {
        sky(c, Color.rgb(34, 18, 68), Color.rgb(72, 34, 118), Color.rgb(42, 92, 138))
        waveBand(c, 710f, 12f, Color.rgb(42, 204, 232))
        fun crystal(cx: Float, by: Float, w: Float, h: Float, angle: Float, col: Int) {
            c.save(); c.translate(cx, by); c.rotate(angle)
            val p = Path().apply {
                moveTo(-w * 0.5f, 0f); lineTo(-w * 0.5f, -h * 0.72f)
                lineTo(0f, -h); lineTo(w * 0.5f, -h * 0.72f); lineTo(w * 0.5f, 0f); close()
            }
            c.drawPath(p, fill(col)); c.drawPath(p, ink(8f))
            c.drawLine(0f, -h, 0f, 0f, ink(5f, Color.argb(140, 255, 255, 255)))
            c.restore()
        }
        crystal(260f, 750f, 110f, 340f, -18f, Color.rgb(198, 92, 255))
        crystal(380f, 760f, 88f, 240f, 12f, Color.rgb(255, 112, 212))
        crystal(600f, 750f, 138f, 430f, 0f, Color.rgb(78, 242, 248))
        crystal(835f, 760f, 102f, 290f, -10f, Color.rgb(138, 128, 255))
        crystal(955f, 755f, 118f, 360f, 20f, Color.rgb(255, 98, 188))
        // Hanging ceiling stalactites
        listOf(150f, 340f, 600f, 880f, 1050f).forEachIndexed { i, x ->
            val p = Path().apply { moveTo(x - 65f, 0f); lineTo(x + 65f, 0f); lineTo(x, 150f + (i % 2) * 70f); close() }
            c.drawPath(p, fill(Color.rgb(54, 28, 92))); c.drawPath(p, ink(8f))
        }
        stars(c, 22, 333, HF * 0.7f)
    }

    fun iceCreamParlor(c: Canvas) {
        sky(c, Color.rgb(154, 232, 255), Color.rgb(255, 214, 236), Color.rgb(255, 248, 206))
        cloud(c, 210f, 155f, 1.1f); cloud(c, 980f, 185f, 1.0f)
        c.drawRect(0f, 735f, WF, HF, fill(Color.rgb(245, 198, 152)))
        c.drawLine(0f, 735f, WF, 735f, ink(8f))
        // Shop base
        roundedBox(c, 320f, 430f, 880f, 750f, 24f, Color.rgb(255, 246, 228), 9f)
        // Striped pastel awning
        for (i in 0..7) {
            val col = if (i % 2 == 0) Color.rgb(255, 92, 146) else Color.WHITE
            roundedBox(c, 290f + i * 77.5f, 415f, 367.5f + i * 77.5f, 495f, 22f, col, 7f)
        }
        // Giant 3-scoop ice cream cone roof!
        circle(c, 600f, 205f, 118f, Color.rgb(255, 128, 186), 9f)
        circle(c, 495f, 310f, 96f, Color.rgb(122, 242, 204), 9f)
        circle(c, 705f, 310f, 96f, Color.rgb(255, 224, 108), 9f)
        circle(c, 600f, 96f, 28f, Color.rgb(245, 48, 72), 7f)
        // Shop window & door
        roundedBox(c, 385f, 540f, 650f, 685f, 18f, Color.rgb(152, 232, 255), 8f)
        roundedBox(c, 695f, 535f, 820f, 750f, 26f, Color.rgb(174, 118, 245), 8f)
        circle(c, 722f, 645f, 10f, Color.rgb(255, 222, 72), 4f)
    }

    fun volcanoPeak(c: Canvas) {
        sky(c, Color.rgb(255, 128, 86), Color.rgb(255, 198, 82), Color.rgb(255, 236, 152))
        cloud(c, 580f, 110f, 1.35f, Color.rgb(255, 234, 212))
        cloud(c, 680f, 175f, 1.05f, Color.rgb(255, 212, 188))
        waveBand(c, 710f, 20f, Color.rgb(42, 188, 224))
        // Big cartoon volcano island
        val volc = Path().apply { moveTo(180f, 740f); lineTo(475f, 280f); lineTo(725f, 280f); lineTo(1020f, 740f); close() }
        c.drawPath(volc, fill(Color.rgb(122, 72, 68))); c.drawPath(volc, ink(10f))
        // Glowing lava river flowing down
        val lava = Path().apply {
            moveTo(500f, 280f); lineTo(700f, 280f)
            cubicTo(650f, 430f, 735f, 560f, 645f, 740f)
            lineTo(545f, 740f); cubicTo(615f, 555f, 540f, 430f, 500f, 280f); close()
        }
        c.drawPath(lava, fill(Color.rgb(255, 112, 36))); c.drawPath(lava, ink(7f))
        c.drawOval(RectF(475f, 255f, 725f, 305f), fill(Color.rgb(255, 218, 62)))
        c.drawOval(RectF(475f, 255f, 725f, 305f), ink(8f))
        palmTree(c, 225f, 740f, 220f, false)
        palmTree(c, 980f, 740f, 220f, true)
    }

    fun carnivalFerris(c: Canvas) {
        sky(c, Color.rgb(124, 62, 188), Color.rgb(255, 124, 152), Color.rgb(255, 218, 122))
        stars(c, 24, 707, HF * 0.45f)
        hill(c, 0.78f, 24f, 0.2f, Color.rgb(68, 198, 134))
        // Support legs
        c.drawLine(600f, 370f, 425f, 760f, ink(16f, Color.rgb(245, 248, 255)))
        c.drawLine(600f, 370f, 775f, 760f, ink(16f, Color.rgb(245, 248, 255)))
        // Giant rainbow Ferris wheel
        val r = 265f
        for (i in 0..11) {
            val a = i * (2.0 * PI / 12.0)
            val gx = 600f + cos(a).toFloat() * r
            val gy = 370f + sin(a).toFloat() * r
            c.drawLine(600f, 370f, gx, gy, ink(5f, Color.WHITE))
        }
        c.drawCircle(600f, 370f, r, ink(18f, Color.rgb(255, 218, 72)))
        c.drawCircle(600f, 370f, r * 0.65f, ink(8f, Color.WHITE))
        val podCols = intArrayOf(Color.rgb(255, 86, 112), Color.rgb(78, 224, 255), Color.rgb(255, 212, 68), Color.rgb(112, 238, 138), Color.rgb(184, 112, 255))
        for (i in 0..11) {
            val a = i * (2.0 * PI / 12.0)
            val gx = 600f + cos(a).toFloat() * r
            val gy = 370f + sin(a).toFloat() * r
            roundedBox(c, gx - 26f, gy - 20f, gx + 26f, gy + 26f, 12f, podCols[i % podCols.size], 6f)
        }
        circle(c, 600f, 370f, 36f, Color.rgb(255, 92, 142), 8f)
        // Side circus tent
        val tent = Path().apply { moveTo(90f, 760f); lineTo(225f, 560f); lineTo(360f, 760f); close() }
        c.drawPath(tent, fill(Color.rgb(245, 76, 86))); c.drawPath(tent, ink(8f))
    }

    fun yellowSubmarine(c: Canvas) {
        sky(c, Color.rgb(28, 186, 232), Color.rgb(16, 128, 198), Color.rgb(14, 72, 148))
        hill(c, 0.80f, 32f, 0.8f, Color.rgb(242, 206, 112))
        // Kelp fronds
        for (kx in listOf(120f, 180f, 1020f, 1085f)) {
            val kp = Path().apply { moveTo(kx, 800f); cubicTo(kx - 45f, 640f, kx + 45f, 480f, kx - 10f, 320f) }
            c.drawPath(kp, ink(28f, Color.rgb(42, 188, 118)))
            c.drawPath(kp, ink(6f, Color.rgb(28, 128, 86)))
        }
        // Cute yellow cartoon submarine (no humans inside)
        roundedBox(c, 535f, 295f, 695f, 405f, 26f, Color.rgb(255, 208, 48), 9f)
        c.drawLine(610f, 295f, 610f, 225f, ink(16f, Color.rgb(255, 208, 48)))
        roundedBox(c, 600f, 212f, 672f, 244f, 10f, Color.rgb(245, 86, 72), 7f)
        c.drawOval(RectF(290f, 360f, 920f, 645f), fill(Color.rgb(255, 214, 58)))
        c.drawOval(RectF(290f, 360f, 920f, 645f), ink(10f))
        c.drawLine(312f, 515f, 898f, 515f, ink(18f, Color.rgb(245, 92, 68)))
        listOf(445f, 605f, 765f).forEach { px ->
            circle(c, px, 470f, 46f, Color.rgb(255, 236, 152), 8f)
            circle(c, px, 470f, 30f, Color.rgb(92, 228, 255), 5f)
        }
        // Propeller & bubbles
        roundedBox(c, 228f, 470f, 295f, 530f, 12f, Color.rgb(245, 86, 72), 8f)
        listOf(185f to 450f, 145f to 395f, 195f to 335f, 130f to 270f).forEachIndexed { i, (bx, by) ->
            c.drawCircle(bx, by, 14f + i * 5f, fill(Color.argb(140, 225, 252, 255)))
            c.drawCircle(bx, by, 14f + i * 5f, ink(5f, Color.WHITE))
        }
    }

    fun mountainCableCar(c: Canvas) {
        sky(c, Color.rgb(86, 186, 255), Color.rgb(174, 232, 255), Color.WHITE)
        sun(c, 210f, 145f, 68f)
        cloud(c, 880f, 150f, 1.15f)
        // Jagged snowy alpine peaks
        val p1 = Path().apply { moveTo(-20f, HF); lineTo(240f, 260f); lineTo(580f, HF); close() }
        val p2 = Path().apply { moveTo(420f, HF); lineTo(760f, 195f); lineTo(1220f, HF); close() }
        c.drawPath(p1, fill(Color.rgb(92, 138, 198))); c.drawPath(p1, ink(9f))
        c.drawPath(p2, fill(Color.rgb(112, 158, 218))); c.drawPath(p2, ink(9f))
        // Snow caps
        c.drawPath(Path().apply { moveTo(240f, 260f); lineTo(148f, 440f); lineTo(240f, 405f); lineTo(348f, 445f); close() }, fill(Color.WHITE))
        c.drawPath(Path().apply { moveTo(760f, 195f); lineTo(648f, 415f); lineTo(760f, 365f); lineTo(892f, 425f); close() }, fill(Color.WHITE))
        // Cable wire across sky
        c.drawLine(0f, 265f, WF, 445f, ink(10f, Color.rgb(42, 48, 68)))
        // Cheerful red alpine gondola
        c.save(); c.translate(600f, 455f)
        c.drawLine(0f, -100f, 0f, -20f, ink(9f))
        roundedBox(c, -110f, -25f, 110f, 140f, 32f, Color.rgb(245, 68, 78), 10f)
        roundedBox(c, -82f, 8f, -10f, 76f, 12f, Color.rgb(185, 242, 255), 6f)
        roundedBox(c, 10f, 8f, 82f, 76f, 12f, Color.rgb(185, 242, 255), 6f)
        c.drawLine(-102f, 102f, 102f, 102f, ink(10f, Color.rgb(255, 224, 72)))
        c.restore()
    }

    fun botanicalDome(c: Canvas) {
        sky(c, Color.rgb(138, 228, 255), Color.rgb(225, 252, 224), Color.rgb(255, 248, 198))
        hill(c, 0.72f, 26f, 0.4f, Color.rgb(88, 206, 118))
        // Inside tropical plants behind glass
        c.drawArc(RectF(210f, 165f, 990f, 945f), 180f, 180f, true, fill(Color.rgb(205, 252, 244)))
        roundTree(c, 450f, 690f, 280f, Color.rgb(48, 186, 98), Color.rgb(112, 232, 128))
        roundTree(c, 740f, 690f, 320f, Color.rgb(62, 206, 122), Color.rgb(138, 242, 152))
        flower(c, 585f, 520f, 44f, Color.rgb(255, 92, 152))
        flower(c, 390f, 585f, 32f, Color.rgb(255, 212, 62))
        flower(c, 810f, 590f, 34f, Color.rgb(255, 148, 52))
        // Glass dome frame ribs
        c.drawArc(RectF(210f, 165f, 990f, 945f), 180f, 180f, true, ink(14f, Color.rgb(52, 134, 148)))
        for (ox in listOf(380f, 510f, 690f, 820f)) {
            c.drawArc(RectF(ox - 120f, 165f, ox + 120f, 945f), 180f, 180f, false, ink(7f, Color.rgb(72, 168, 178)))
        }
        roundedBox(c, 195f, 665f, 1005f, 755f, 22f, Color.rgb(255, 242, 214), 9f)
        roundedBox(c, 535f, 560f, 665f, 755f, 58f, Color.rgb(245, 218, 122), 9f)
    }

    fun bambooLanterns(c: Canvas) {
        sky(c, Color.rgb(28, 72, 68), Color.rgb(62, 154, 118), Color.rgb(142, 224, 168))
        val xs = listOf(120f, 250f, 390f, 790f, 930f, 1070f)
        xs.forEachIndexed { idx, bx ->
            val col = if (idx % 2 == 0) Color.rgb(72, 198, 92) else Color.rgb(48, 164, 78)
            val bw = 54f
            for (y in -20..880 step 140) {
                roundedBox(c, bx - bw * 0.5f, y.toFloat(), bx + bw * 0.5f, (y + 132).toFloat(), 16f, col, 7f)
            }
        }
        // Hanging warm paper lanterns
        val lanterns = listOf(Triple(600f, 250f, 74f), Triple(440f, 455f, 58f), Triple(765f, 435f, 62f), Triple(595f, 640f, 66f))
        lanterns.forEach { (lx, ly, r) ->
            c.drawLine(lx, 0f, lx, ly - r, ink(5f, Color.rgb(42, 28, 22)))
            c.drawCircle(lx, ly, r * 1.6f, fill(Color.argb(65, 255, 216, 86)))
            roundedBox(c, lx - r * 0.85f, ly - r, lx + r * 0.85f, ly + r, r * 0.65f, Color.rgb(255, 192, 58), 8f)
            roundedBox(c, lx - r * 0.4f, ly - r - 12f, lx + r * 0.4f, ly - r + 10f, 6f, Color.rgb(224, 62, 54), 5f)
            roundedBox(c, lx - r * 0.4f, ly + r - 10f, lx + r * 0.4f, ly + r + 12f, 6f, Color.rgb(224, 62, 54), 5f)
        }
    }

    fun winterSnowglobe(c: Canvas) {
        sky(c, Color.rgb(34, 48, 108), Color.rgb(86, 62, 152), Color.rgb(168, 92, 168))
        stars(c, 34, 808, HF)
        // Wooden pedestal base
        val ped = Path().apply { moveTo(360f, 685f); lineTo(840f, 685f); lineTo(905f, 825f); lineTo(295f, 825f); close() }
        c.drawPath(ped, fill(Color.rgb(168, 86, 52))); c.drawPath(ped, ink(10f))
        roundedBox(c, 455f, 725f, 745f, 785f, 18f, Color.rgb(255, 206, 72), 7f)
        // Glass globe interior
        val globe = Path().apply { addCircle(600f, 415f, 325f, Path.Direction.CW) }
        c.drawCircle(600f, 415f, 325f, fill(Color.rgb(112, 198, 255)))
        c.save(); c.clipPath(globe)
        c.drawRect(260f, 545f, 940f, 760f, fill(Color.WHITE))
        pineTree(c, 415f, 585f, 190f, Color.rgb(42, 162, 128), snow = true)
        pineTree(c, 785f, 595f, 200f, Color.rgb(42, 162, 128), snow = true)
        roundedBox(c, 525f, 435f, 675f, 595f, 12f, Color.rgb(255, 232, 198), 7f)
        val spire = Path().apply { moveTo(500f, 445f); lineTo(600f, 295f); lineTo(700f, 445f); close() }
        c.drawPath(spire, fill(Color.rgb(235, 72, 86))); c.drawPath(spire, ink(7f))
        circle(c, 600f, 515f, 26f, Color.rgb(255, 224, 92), 6f)
        val rng = Random(44)
        repeat(28) { c.drawCircle(310f + rng.nextFloat() * 580f, 120f + rng.nextFloat() * 440f, 7f + rng.nextFloat() * 9f, fill(Color.WHITE)) }
        c.restore()
        c.drawCircle(600f, 415f, 325f, ink(12f, Color.WHITE))
        c.drawArc(RectF(330f, 145f, 870f, 685f), 205f, 58f, false, ink(22f, Color.argb(115, 255, 255, 255)))
    }

    fun waterwheelMill(c: Canvas) {
        sky(c, Color.rgb(92, 198, 255), Color.rgb(184, 242, 255), Color.rgb(255, 244, 192))
        rainbow(c, 260f, 540f, 380f, 24f)
        hill(c, 0.62f, 42f, 0.4f, Color.rgb(112, 218, 114))
        waveBand(c, 680f, 16f, Color.rgb(52, 198, 242))
        roundedBox(c, 455f, 355f, 885f, 720f, 22f, Color.rgb(245, 224, 186), 9f)
        val roof = Path().apply { moveTo(410f, 375f); lineTo(670f, 185f); lineTo(930f, 375f); close() }
        c.drawPath(roof, fill(Color.rgb(218, 86, 62))); c.drawPath(roof, ink(9f))
        roundedBox(c, 640f, 545f, 745f, 720f, 48f, Color.rgb(148, 88, 52), 8f)
        // Spinning wooden waterwheel
        circle(c, 435f, 585f, 145f, Color.rgb(178, 114, 58), 10f)
        circle(c, 435f, 585f, 95f, Color.rgb(86, 212, 245), 8f)
        for (i in 0..7) {
            val a = i * (2.0 * PI / 8.0)
            c.drawLine(435f, 585f, 435f + cos(a).toFloat() * 165f, 585f + sin(a).toFloat() * 165f, ink(14f, Color.rgb(138, 78, 38)))
        }
        circle(c, 435f, 585f, 28f, Color.rgb(255, 206, 72), 7f)
    }

    fun teapotCottage(c: Canvas) {
        sky(c, Color.rgb(184, 242, 255), Color.rgb(255, 226, 244), Color.rgb(255, 248, 206))
        cloud(c, 920f, 145f, 1.0f); cloud(c, 220f, 195f, 0.85f)
        hill(c, 0.68f, 36f, 0.2f, Color.rgb(122, 226, 128))
        // Handle & spout
        c.drawArc(RectF(720f, 380f, 975f, 650f), -80f, 185f, false, ink(36f, Color.rgb(148, 198, 255)))
        val spout = Path().apply { moveTo(360f, 520f); cubicTo(220f, 520f, 215f, 330f, 280f, 300f); lineTo(340f, 345f); cubicTo(295f, 375f, 330f, 440f, 395f, 455f); close() }
        c.drawPath(spout, fill(Color.rgb(255, 168, 204))); c.drawPath(spout, ink(9f))
        cloud(c, 235f, 215f, 0.65f)
        // Teapot dome house body
        c.drawOval(RectF(330f, 335f, 870f, 755f), fill(Color.rgb(255, 246, 252)))
        c.drawOval(RectF(330f, 335f, 870f, 755f), ink(10f))
        // Lid & knob
        c.drawArc(RectF(410f, 255f, 790f, 465f), 180f, 180f, true, fill(Color.rgb(255, 118, 174)))
        c.drawArc(RectF(410f, 255f, 790f, 465f), 180f, 180f, true, ink(9f))
        circle(c, 600f, 245f, 34f, Color.rgb(255, 214, 72), 8f)
        roundedBox(c, 550f, 565f, 650f, 738f, 48f, Color.rgb(122, 224, 204), 8f)
        circle(c, 455f, 525f, 36f, Color.rgb(255, 234, 118), 7f)
        circle(c, 745f, 525f, 36f, Color.rgb(255, 234, 118), 7f)
    }

    fun treasureChest(c: Canvas) {
        sky(c, Color.rgb(42, 218, 245), Color.rgb(20, 152, 212), Color.rgb(18, 72, 148))
        hill(c, 0.72f, 28f, 0.5f, Color.rgb(255, 222, 128))
        // Golden glowing rays behind open chest
        for (i in -3..3) {
            c.drawPath(Path().apply { moveTo(600f, 515f); lineTo(600f + i * 165f - 45f, 40f); lineTo(600f + i * 165f + 45f, 40f); close() }, fill(Color.argb(46, 255, 242, 148)))
        }
        // Open wooden chest lid
        c.drawArc(RectF(365f, 235f, 835f, 555f), 180f, 180f, true, fill(Color.rgb(168, 92, 46)))
        c.drawArc(RectF(365f, 235f, 835f, 555f), 180f, 180f, true, ink(10f))
        // Overflowing gems & gold coins
        val gemCols = intArrayOf(Color.rgb(255, 218, 62), Color.rgb(255, 78, 138), Color.rgb(78, 248, 206), Color.rgb(184, 108, 255))
        val rng = Random(77)
        repeat(24) {
            circle(c, 420f + rng.nextFloat() * 360f, 385f + rng.nextFloat() * 115f, 24f + rng.nextFloat() * 16f, gemCols[rng.nextInt(gemCols.size)], 6f)
        }
        // Chest front box
        roundedBox(c, 355f, 475f, 845f, 755f, 24f, Color.rgb(178, 98, 48), 10f)
        roundedBox(c, 355f, 475f, 845f, 525f, 14f, Color.rgb(255, 208, 58), 8f)
        roundedBox(c, 558f, 490f, 642f, 585f, 18f, Color.rgb(255, 224, 72), 8f)
        circle(c, 600f, 536f, 14f, Color.rgb(42, 30, 48), 4f)
        stars(c, 16, 999, HF * 0.65f)
    }

    fun sunflowerBarn(c: Canvas) {
        sky(c, Color.rgb(86, 198, 255), Color.rgb(174, 236, 255), Color.rgb(255, 248, 196))
        sun(c, 980f, 148f, 76f)
        cloud(c, 220f, 155f, 1.1f)
        hill(c, 0.62f, 28f, 0.2f, Color.rgb(122, 222, 102))
        // Silo & Bright Red Barn
        roundedBox(c, 775f, 295f, 925f, 665f, 36f, Color.rgb(218, 228, 242), 9f)
        c.drawArc(RectF(775f, 225f, 925f, 365f), 180f, 180f, true, fill(Color.rgb(245, 92, 82)))
        c.drawArc(RectF(775f, 225f, 925f, 365f), 180f, 180f, true, ink(9f))
        roundedBox(c, 360f, 365f, 800f, 675f, 14f, Color.rgb(235, 62, 62), 10f)
        val barnRoof = Path().apply { moveTo(320f, 380f); lineTo(425f, 245f); lineTo(580f, 190f); lineTo(735f, 245f); lineTo(840f, 380f); close() }
        c.drawPath(barnRoof, fill(Color.rgb(154, 52, 48))); c.drawPath(barnRoof, ink(9f))
        roundedBox(c, 495f, 475f, 665f, 675f, 12f, Color.rgb(185, 38, 38), 8f)
        c.drawLine(495f, 475f, 665f, 675f, ink(8f, Color.WHITE)); c.drawLine(665f, 475f, 495f, 675f, ink(8f, Color.WHITE))
        // Foreground row of giant smiling-free sunflowers
        listOf(140f, 285f, 430f, 770f, 915f, 1060f).forEachIndexed { idx, fx ->
            val fy = 665f + (idx % 2) * 35f
            c.drawLine(fx, fy, fx, 895f, ink(14f, Color.rgb(48, 168, 72)))
            flower(c, fx, fy, 46f, Color.rgb(255, 214, 48), Color.rgb(112, 68, 36))
            c.drawCircle(fx, fy, 26f, ink(5f))
        }
    }

    fun stainedGlassRose(c: Canvas) {
        c.drawColor(Color.rgb(22, 24, 48))
        val cols = intArrayOf(Color.rgb(42, 128, 245), Color.rgb(245, 72, 98), Color.rgb(255, 206, 52), Color.rgb(48, 208, 158), Color.rgb(168, 92, 245), Color.rgb(255, 134, 52))
        val lead = ink(9f, Color.rgb(18, 18, 32))
        val cx = WF * 0.5f; val cy = HF * 0.5f; val maxR = 420f
        listOf(1.0f, 0.78f, 0.54f, 0.30f).forEachIndexed { rIdx, sc ->
            val r = maxR * sc
            val petals = 16
            for (i in 0 until petals) {
                val rect = RectF(cx - r, cy - r, cx + r, cy + r)
                c.drawArc(rect, i * 22.5f + rIdx * 11.25f, 22.5f, true, fill(cols[(i + rIdx * 2) % cols.size]))
                c.drawArc(rect, i * 22.5f + rIdx * 11.25f, 22.5f, true, lead)
            }
            c.drawCircle(cx, cy, r, ink(12f, Color.rgb(18, 18, 32)))
        }
        circle(c, cx, cy, 62f, Color.rgb(255, 232, 92), 10f)
        // Corner jewel arches
        listOf(120f to 140f, 1080f to 140f, 120f to 760f, 1080f to 760f).forEachIndexed { i, (x, y) ->
            circle(c, x, y, 76f, cols[i % cols.size], 9f)
            circle(c, x, y, 36f, cols[(i + 2) % cols.size], 7f)
        }
    }
}
