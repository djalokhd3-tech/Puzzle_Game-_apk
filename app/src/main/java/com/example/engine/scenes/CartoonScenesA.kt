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
import com.example.engine.scenes.CartoonDrawUtils.stars
import com.example.engine.scenes.CartoonDrawUtils.sun
import com.example.engine.scenes.CartoonDrawUtils.waveBand
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

/** Levels 6–20: 15 completely distinct bold-outlined cartoon scenes (no animals/humans). */
object CartoonScenesA {

    fun rocketLaunch(c: Canvas) {
        sky(c, Color.rgb(42, 22, 108), Color.rgb(98, 42, 166), Color.rgb(26, 68, 152))
        circle(c, 240f, 220f, 106f, Color.rgb(255, 164, 92), 10f)
        c.save(); c.rotate(-22f, 240f, 220f)
        c.drawOval(RectF(68f, 185f, 412f, 255f), ink(40f))
        c.drawOval(RectF(68f, 185f, 412f, 255f), ink(24f, Color.rgb(255, 224, 130)))
        c.restore()
        circle(c, 985f, 620f, 132f, Color.rgb(112, 238, 206), 10f)
        c.drawCircle(935f, 580f, 26f, fill(Color.rgb(66, 194, 170)))
        c.drawCircle(1042f, 648f, 20f, fill(Color.rgb(66, 194, 170)))
        circle(c, 975f, 185f, 68f, Color.rgb(255, 98, 162), 9f)
        stars(c, 34, 202, HF)
        cloud(c, 385f, 710f, 1.45f, Color.rgb(255, 232, 192))
        cloud(c, 300f, 770f, 1.25f, Color.rgb(255, 250, 235))
        c.save(); c.translate(585f, 445f); c.rotate(28f)
        val flame = Path().apply { moveTo(-48f, 160f); quadTo(0f, 308f, 48f, 160f); close() }
        c.drawPath(flame, fill(Color.rgb(255, 194, 48))); c.drawPath(flame, ink(9f))
        val lFin = Path().apply { moveTo(-76f, 48f); quadTo(-152f, 118f, -138f, 188f); lineTo(-58f, 148f); close() }
        val rFin = Path().apply { moveTo(76f, 48f); quadTo(152f, 118f, 138f, 188f); lineTo(58f, 148f); close() }
        c.drawPath(lFin, fill(Color.rgb(245, 76, 86))); c.drawPath(lFin, ink(9f))
        c.drawPath(rFin, fill(Color.rgb(245, 76, 86))); c.drawPath(rFin, ink(9f))
        val body = Path().apply { moveTo(0f, -206f); cubicTo(116f, -96f, 108f, 95f, 74f, 164f); lineTo(-74f, 164f); cubicTo(-108f, 95f, -116f, -96f, 0f, -206f); close() }
        c.drawPath(body, fill(Color.rgb(250, 246, 255)))
        c.save(); c.clipPath(body)
        c.drawRect(-140f, -230f, 140f, -92f, fill(Color.rgb(245, 76, 86)))
        c.drawRect(-140f, 112f, 140f, 180f, fill(Color.rgb(72, 188, 255)))
        c.restore(); c.drawPath(body, ink(10f))
        circle(c, 0f, -15f, 50f, Color.rgb(255, 208, 72), 9f)
        circle(c, 0f, -15f, 32f, Color.rgb(98, 224, 255), 6f)
        c.drawCircle(-11f, -26f, 9f, fill(Color.WHITE))
        c.restore()
    }

    fun balloonMeadow(c: Canvas) {
        sky(c, Color.rgb(52, 178, 255), Color.rgb(142, 228, 255), Color.rgb(255, 242, 178))
        sun(c, 1010f, 148f, 72f)
        cloud(c, 220f, 170f, 1.2f); cloud(c, 690f, 128f, 1.05f)
        hill(c, 0.64f, 46f, 0.2f, Color.rgb(122, 224, 118))
        hill(c, 0.74f, 42f, 1.6f, Color.rgb(252, 214, 88))
        hill(c, 0.84f, 38f, 2.7f, Color.rgb(74, 196, 128))
        val items = listOf(
            Triple(295f, 340f, 112f) to intArrayOf(Color.rgb(255, 92, 112), Color.rgb(255, 218, 72), Color.rgb(92, 212, 255)),
            Triple(625f, 285f, 138f) to intArrayOf(Color.rgb(168, 98, 255), Color.rgb(255, 138, 196), Color.rgb(255, 232, 92)),
            Triple(910f, 410f, 92f) to intArrayOf(Color.rgb(58, 214, 178), Color.rgb(255, 164, 68), Color.rgb(255, 96, 126))
        )
        items.forEach { (g, cols) ->
            val (bx, by, br) = g
            c.drawLine(bx - br * 0.24f, by + br * 0.85f, bx - br * 0.16f, by + br * 1.28f, ink(5f))
            c.drawLine(bx + br * 0.24f, by + br * 0.85f, bx + br * 0.16f, by + br * 1.28f, ink(5f))
            roundedBox(c, bx - br * 0.22f, by + br * 1.24f, bx + br * 0.22f, by + br * 1.56f, 10f, Color.rgb(198, 126, 62), 6f)
            val env = Path().apply { addCircle(bx, by, br, Path.Direction.CW) }
            c.drawCircle(bx, by, br, fill(cols[0]))
            c.save(); c.clipPath(env)
            c.drawOval(RectF(bx - br * 0.62f, by - br * 1.1f, bx + br * 0.62f, by + br * 1.1f), fill(cols[1]))
            c.drawOval(RectF(bx - br * 0.28f, by - br * 1.1f, bx + br * 0.28f, by + br * 1.1f), fill(cols[2]))
            c.restore(); c.drawCircle(bx, by, br, ink(8f))
            c.drawOval(RectF(bx - br * 0.58f, by - br * 0.56f, bx - br * 0.24f, by - br * 0.08f), fill(Color.argb(115, 255, 255, 255)))
        }
    }

    fun candyCupcakeHouse(c: Canvas) {
        sky(c, Color.rgb(255, 168, 224), Color.rgb(255, 214, 240), Color.rgb(198, 244, 255))
        rainbow(c, WF * 0.5f, HF * 0.64f, 470f, 34f)
        hill(c, 0.60f, 52f, 0.4f, Color.rgb(255, 146, 194))
        hill(c, 0.74f, 44f, 1.9f, Color.rgb(122, 236, 206))
        listOf(Triple(185f, 470f, Color.rgb(255, 86, 142)), Triple(1015f, 455f, Color.rgb(168, 108, 255)), Triple(865f, 545f, Color.rgb(255, 178, 52))).forEach { (lx, ly, col) ->
            roundedBox(c, lx - 14f, ly, lx + 14f, ly + 210f, 6f, Color.WHITE, 6f)
            circle(c, lx, ly, 72f, col, 8f)
            c.drawArc(RectF(lx - 44f, ly - 44f, lx + 44f, ly + 44f), 0f, 245f, false, ink(12f, Color.WHITE))
        }
        roundedBox(c, 455f, 558f, 745f, 785f, 34f, Color.rgb(255, 224, 152), 9f)
        val roof = Path().apply {
            moveTo(425f, 576f); cubicTo(418f, 402f, 782f, 402f, 775f, 576f)
            quadTo(690f, 616f, 600f, 576f); quadTo(510f, 616f, 425f, 576f); close()
        }
        c.drawPath(roof, fill(Color.rgb(255, 112, 168))); c.drawPath(roof, ink(9f))
        circle(c, 600f, 422f, 34f, Color.rgb(245, 48, 72), 8f)
        roundedBox(c, 558f, 650f, 642f, 785f, 40f, Color.rgb(128, 78, 52), 8f)
        val rng = Random(88); val spCols = intArrayOf(Color.YELLOW, Color.CYAN, Color.WHITE, Color.rgb(120, 255, 160))
        repeat(16) {
            val sx = 478f + rng.nextFloat() * 244f; val sy = 468f + rng.nextFloat() * 76f
            c.drawRoundRect(RectF(sx, sy, sx + 18f, sy + 8f), 4f, 4f, fill(spCols[rng.nextInt(spCols.size)]))
        }
    }

    fun magicTreehouse(c: Canvas) {
        sky(c, Color.rgb(72, 188, 255), Color.rgb(184, 242, 224), Color.rgb(255, 232, 152))
        cloud(c, 210f, 148f, 1.15f); cloud(c, 980f, 172f, 1.2f)
        c.drawOval(RectF(-160f, 680f, 1360f, 1080f), fill(Color.rgb(104, 214, 92)))
        c.drawOval(RectF(-160f, 680f, 1360f, 1080f), ink(9f))
        val trunk = Path().apply { moveTo(465f, 760f); quadTo(510f, 540f, 480f, 340f); lineTo(720f, 340f); quadTo(690f, 540f, 735f, 760f); close() }
        c.drawPath(trunk, fill(Color.rgb(168, 104, 58))); c.drawPath(trunk, ink(9f))
        val leaves = listOf(Triple(360f, 220f, 154f) to Color.rgb(58, 186, 86), Triple(840f, 225f, 154f) to Color.rgb(58, 186, 86), Triple(600f, 145f, 178f) to Color.rgb(86, 218, 92), Triple(490f, 250f, 128f) to Color.rgb(112, 232, 98), Triple(720f, 240f, 128f) to Color.rgb(112, 232, 98))
        leaves.forEach { (g, _) -> c.drawCircle(g.first, g.second, g.third, ink(16f)) }
        leaves.forEach { (g, col) -> c.drawCircle(g.first, g.second, g.third, fill(col)) }
        roundedBox(c, 410f, 470f, 790f, 515f, 14f, Color.rgb(218, 148, 74))
        roundedBox(c, 465f, 315f, 735f, 475f, 22f, Color.rgb(245, 184, 96))
        val roof = Path().apply { moveTo(420f, 330f); lineTo(600f, 205f); lineTo(780f, 330f); close() }
        c.drawPath(roof, fill(Color.rgb(235, 86, 68))); c.drawPath(roof, ink(9f))
        circle(c, 600f, 392f, 44f, Color.rgb(255, 232, 108), 8f)
        c.drawLine(556f, 392f, 644f, 392f, ink(6f)); c.drawLine(600f, 348f, 600f, 436f, ink(6f))
        c.drawLine(455f, 515f, 455f, 760f, ink(8f)); c.drawLine(520f, 515f, 520f, 760f, ink(8f))
        for (ry in 550..740 step 42) roundedBox(c, 442f, ry.toFloat(), 533f, (ry + 16).toFloat(), 6f, Color.rgb(232, 168, 86), 5f)
        listOf(385f to 395f, 815f to 395f).forEach { (lx, ly) -> c.drawLine(lx, 310f, lx, ly - 24f, ink(4f)); circle(c, lx, ly, 24f, Color.rgb(255, 224, 96), 5f) }
    }

    fun coralBubbleReef(c: Canvas) {
        sky(c, Color.rgb(64, 232, 245), Color.rgb(28, 168, 222), Color.rgb(20, 96, 178))
        val beam = fill(Color.argb(46, 255, 255, 210))
        for (i in 0..3) {
            val bx = 180f + i * 240f
            c.drawPath(Path().apply { moveTo(bx, 0f); lineTo(bx + 110f, 0f); lineTo(bx + 260f, HF); lineTo(bx + 80f, HF); close() }, beam)
        }
        hill(c, 0.76f, 40f, 0.3f, Color.rgb(255, 222, 134))
        val arch = Path().apply { moveTo(220f, 760f); cubicTo(220f, 220f, 980f, 220f, 980f, 760f); lineTo(840f, 760f); cubicTo(840f, 380f, 360f, 380f, 360f, 760f); close() }
        c.drawPath(arch, fill(Color.rgb(255, 118, 164))); c.drawPath(arch, ink(9f))
        listOf(Triple(160f, 620f, 72f) to Color.rgb(255, 164, 58), Triple(1050f, 610f, 82f) to Color.rgb(174, 112, 255), Triple(595f, 650f, 64f) to Color.rgb(88, 242, 198), Triple(470f, 695f, 50f) to Color.rgb(255, 92, 114), Triple(735f, 690f, 52f) to Color.rgb(255, 226, 72)).forEach { (g, col) -> circle(c, g.first, g.second, g.third, col) }
        val rng = Random(91)
        repeat(24) {
            val bx = rng.nextFloat() * WF; val by = rng.nextFloat() * (HF * 0.7f); val br = 12f + rng.nextFloat() * 32f
            c.drawCircle(bx, by, br, fill(Color.argb(120, 225, 252, 255)))
            c.drawCircle(bx, by, br, ink(5f, Color.WHITE))
            c.drawCircle(bx - br * 0.32f, by - br * 0.32f, br * 0.2f, fill(Color.WHITE))
        }
    }

    fun observatoryDome(c: Canvas) {
        val topCol = Color.rgb(24, 34, 86)
        sky(c, topCol, Color.rgb(52, 62, 142), Color.rgb(112, 92, 178))
        stars(c, 42, 111, HF * 0.65f)
        moon(c, 220f, 175f, 76f, topCol)
        hill(c, 0.72f, 44f, 0.5f, Color.rgb(46, 134, 138))
        pineTree(c, 160f, 760f, 220f, Color.rgb(34, 112, 112))
        pineTree(c, 1020f, 750f, 240f, Color.rgb(34, 112, 112))
        // Dome base
        roundedBox(c, 410f, 470f, 790f, 760f, 18f, Color.rgb(232, 236, 250), 9f)
        // Telescope tube sticking out
        c.save(); c.translate(640f, 340f); c.rotate(-34f)
        roundedBox(c, 0f, -34f, 230f, 34f, 14f, Color.rgb(255, 198, 72), 8f)
        roundedBox(c, 210f, -44f, 245f, 44f, 10f, Color.rgb(245, 104, 88), 8f)
        c.restore()
        // Dome top
        c.drawArc(RectF(400f, 250f, 800f, 650f), 180f, 180f, true, fill(Color.rgb(74, 168, 245)))
        c.drawArc(RectF(400f, 250f, 800f, 650f), 180f, 180f, true, ink(9f))
        roundedBox(c, 390f, 442f, 810f, 480f, 14f, Color.rgb(255, 204, 82), 8f)
        // Glowing arch door & round windows
        roundedBox(c, 556f, 615f, 644f, 760f, 42f, Color.rgb(255, 218, 108), 8f)
        circle(c, 495f, 560f, 28f, Color.rgb(255, 234, 128), 7f)
        circle(c, 705f, 560f, 28f, Color.rgb(255, 234, 128), 7f)
    }

    fun toriiBridge(c: Canvas) {
        sky(c, Color.rgb(255, 162, 198), Color.rgb(255, 212, 224), Color.rgb(255, 244, 210))
        sun(c, 600f, 290f, 118f, Color.rgb(255, 244, 198), Color.argb(80, 255, 160, 180))
        cloud(c, 190f, 190f, 1.0f, Color.rgb(255, 238, 244))
        cloud(c, 1010f, 210f, 1.0f, Color.rgb(255, 238, 244))
        hill(c, 0.56f, 38f, 0.4f, Color.rgb(122, 196, 152))
        waveBand(c, 650f, 14f, Color.rgb(68, 186, 228))
        // Sakura trees flanking
        roundTree(c, 145f, 650f, 310f, Color.rgb(255, 148, 192), Color.rgb(255, 198, 224))
        roundTree(c, 1060f, 650f, 300f, Color.rgb(255, 148, 192), Color.rgb(255, 198, 224))
        // Iconic vermilion Torii gate
        val red = Color.rgb(235, 62, 56)
        roundedBox(c, 455f, 290f, 505f, 680f, 10f, red, 9f)
        roundedBox(c, 695f, 290f, 745f, 680f, 10f, red, 9f)
        roundedBox(c, 405f, 360f, 795f, 402f, 12f, red, 8f)
        val topBeam = Path().apply { moveTo(330f, 248f); quadTo(600f, 286f, 870f, 248f); lineTo(855f, 304f); quadTo(600f, 336f, 345f, 304f); close() }
        c.drawPath(topBeam, fill(red)); c.drawPath(topBeam, ink(9f))
        roundedBox(c, 578f, 318f, 622f, 368f, 6f, Color.rgb(42, 32, 48), 6f)
        // Curved red bridge
        val bridge = Path().apply { moveTo(120f, 740f); quadTo(600f, 560f, 1080f, 740f); lineTo(1080f, 810f); quadTo(600f, 635f, 120f, 810f); close() }
        c.drawPath(bridge, fill(Color.rgb(220, 74, 62))); c.drawPath(bridge, ink(9f))
        for (i in 0..8) {
            val t = i / 8f
            val bx = 140f + t * 920f
            val by = (1 - t) * (1 - t) * 740f + 2 * (1 - t) * t * 560f + t * t * 740f
            c.drawLine(bx, by, bx, by - 46f, ink(9f, red))
            circle(c, bx, by - 48f, 9f, Color.rgb(255, 214, 88), 4f)
        }
    }

    fun desertPyramids(c: Canvas) {
        sky(c, Color.rgb(255, 134, 84), Color.rgb(255, 198, 92), Color.rgb(255, 242, 168))
        sun(c, 920f, 220f, 96f, Color.rgb(255, 246, 178))
        cloud(c, 250f, 180f, 1.1f, Color.rgb(255, 232, 200))
        hill(c, 0.62f, 40f, 1.1f, Color.rgb(245, 186, 82))
        // Big Pyramid
        val p1L = Path().apply { moveTo(460f, 190f); lineTo(160f, 660f); lineTo(460f, 660f); close() }
        val p1R = Path().apply { moveTo(460f, 190f); lineTo(740f, 660f); lineTo(460f, 660f); close() }
        c.drawPath(p1L, fill(Color.rgb(252, 206, 88))); c.drawPath(p1L, ink(9f))
        c.drawPath(p1R, fill(Color.rgb(220, 148, 52))); c.drawPath(p1R, ink(9f))
        // Second Pyramid
        val p2L = Path().apply { moveTo(815f, 325f); lineTo(610f, 660f); lineTo(815f, 660f); close() }
        val p2R = Path().apply { moveTo(815f, 325f); lineTo(1005f, 660f); lineTo(815f, 660f); close() }
        c.drawPath(p2L, fill(Color.rgb(252, 214, 102))); c.drawPath(p2L, ink(8f))
        c.drawPath(p2R, fill(Color.rgb(212, 138, 48))); c.drawPath(p2R, ink(8f))
        // Foreground dunes + Oasis pool
        hill(c, 0.72f, 34f, 2.2f, Color.rgb(238, 172, 68))
        c.drawOval(RectF(280f, 690f, 920f, 860f), fill(Color.rgb(52, 208, 224)))
        c.drawOval(RectF(280f, 690f, 920f, 860f), ink(8f))
        palmTree(c, 260f, 775f, 270f, true)
        palmTree(c, 955f, 775f, 260f, false)
    }

    fun trainViaduct(c: Canvas) {
        sky(c, Color.rgb(86, 194, 255), Color.rgb(172, 232, 255), Color.rgb(245, 252, 255))
        sun(c, 1010f, 145f, 68f)
        cloud(c, 220f, 165f, 1.1f); cloud(c, 660f, 130f, 0.95f)
        hill(c, 0.54f, 52f, 0.2f, Color.rgb(104, 208, 138))
        hill(c, 0.78f, 38f, 1.4f, Color.rgb(72, 182, 112))
        // River under arches
        c.drawRect(0f, 760f, WF, HF, fill(Color.rgb(62, 188, 238)))
        // Brick viaduct bridge
        val viaduct = Path().apply {
            moveTo(0f, 440f); lineTo(WF, 440f); lineTo(WF, 800f); lineTo(0f, 800f); close()
        }
        c.drawPath(viaduct, fill(Color.rgb(228, 118, 86))); c.drawPath(viaduct, ink(9f))
        for (i in 0..3) {
            val ax = 75f + i * 285f
            val arch = Path().apply {
                moveTo(ax, 810f); lineTo(ax, 600f)
                arcTo(RectF(ax, 495f, ax + 190f, 705f), 180f, 180f, false)
                lineTo(ax + 190f, 810f); close()
            }
            c.drawPath(arch, fill(Color.rgb(112, 212, 245))); c.drawPath(arch, ink(8f))
        }
        // Cute cartoon puffing steam train
        cloud(c, 420f, 245f, 0.72f); cloud(c, 530f, 205f, 0.85f); cloud(c, 660f, 195f, 0.95f)
        roundedBox(c, 240f, 325f, 465f, 422f, 22f, Color.rgb(245, 76, 86), 8f)
        roundedBox(c, 410f, 265f, 495f, 422f, 14f, Color.rgb(52, 168, 245), 8f)
        roundedBox(c, 430f, 290f, 475f, 340f, 8f, Color.rgb(255, 228, 108), 5f)
        roundedBox(c, 275f, 265f, 322f, 330f, 8f, Color.rgb(52, 58, 78), 7f)
        // Coaches
        roundedBox(c, 520f, 315f, 735f, 422f, 16f, Color.rgb(255, 198, 68), 8f)
        roundedBox(c, 760f, 315f, 975f, 422f, 16f, Color.rgb(104, 214, 142), 8f)
        listOf(550f, 610f, 670f, 790f, 850f, 910f).forEach { wx -> roundedBox(c, wx, 338f, wx + 42f, 378f, 8f, Color.rgb(218, 246, 255), 5f) }
        listOf(290f, 360f, 445f, 560f, 695f, 800f, 935f).forEach { cx -> circle(c, cx, 426f, 24f, Color.rgb(58, 62, 82), 7f); circle(c, cx, 426f, 9f, Color.rgb(255, 216, 82), 3f) }
    }

    fun floatingSkyIsland(c: Canvas) {
        sky(c, Color.rgb(58, 158, 255), Color.rgb(142, 218, 255), Color.rgb(255, 232, 244))
        sun(c, 195f, 165f, 72f)
        cloud(c, 920f, 210f, 1.35f); cloud(c, 260f, 690f, 1.55f); cloud(c, 960f, 710f, 1.45f)
        // Floating underside rock cone
        val rock = Path().apply { moveTo(260f, 420f); lineTo(940f, 420f); lineTo(760f, 680f); lineTo(600f, 760f); lineTo(420f, 650f); close() }
        c.drawPath(rock, fill(Color.rgb(168, 114, 82))); c.drawPath(rock, ink(10f))
        // Waterfall spilling off edge into clouds
        roundedBox(c, 685f, 412f, 765f, 895f, 24f, Color.rgb(86, 224, 255), 7f)
        cloud(c, 725f, 855f, 1.1f)
        // Lush grassy dome top
        c.drawOval(RectF(230f, 345f, 970f, 475f), fill(Color.rgb(92, 222, 112)))
        c.drawOval(RectF(230f, 345f, 970f, 475f), ink(9f))
        // Tiny cottage on top
        roundedBox(c, 455f, 260f, 645f, 395f, 16f, Color.rgb(255, 238, 198), 8f)
        val roof = Path().apply { moveTo(425f, 275f); lineTo(550f, 175f); lineTo(675f, 275f); close() }
        c.drawPath(roof, fill(Color.rgb(245, 96, 112))); c.drawPath(roof, ink(8f))
        roundedBox(c, 520f, 315f, 578f, 395f, 26f, Color.rgb(154, 92, 54), 6f)
        roundTree(c, 355f, 390f, 195f, Color.rgb(64, 198, 92), Color.rgb(138, 238, 128))
        roundTree(c, 835f, 390f, 165f, Color.rgb(255, 168, 206), Color.rgb(255, 214, 232))
    }

    fun tropicalWaterfall(c: Canvas) {
        sky(c, Color.rgb(52, 204, 245), Color.rgb(152, 242, 228), Color.rgb(255, 242, 185))
        sun(c, 600f, 165f, 82f)
        cloud(c, 220f, 150f, 1.0f); cloud(c, 980f, 175f, 1.0f)
        // Twin cliffs
        roundedBox(c, -20f, 320f, 450f, 700f, 50f, Color.rgb(142, 102, 78), 9f)
        roundedBox(c, 750f, 320f, 1220f, 700f, 50f, Color.rgb(142, 102, 78), 9f)
        roundedBox(c, -20f, 300f, 465f, 365f, 36f, Color.rgb(68, 208, 108), 8f)
        roundedBox(c, 735f, 300f, 1220f, 365f, 36f, Color.rgb(68, 208, 108), 8f)
        // Bright turquoise cascading waterfall
        roundedBox(c, 420f, 320f, 780f, 730f, 16f, Color.rgb(68, 224, 255), 9f)
        for (i in 0..4) {
            val lx = 470f + i * 64f
            c.drawLine(lx, 355f, lx, 685f, ink(10f, Color.rgb(185, 248, 255)))
        }
        // Splash lagoon
        waveBand(c, 685f, 18f, Color.rgb(38, 194, 238))
        cloud(c, 500f, 705f, 0.85f); cloud(c, 700f, 705f, 0.85f)
        palmTree(c, 160f, 345f, 240f, true)
        palmTree(c, 1040f, 345f, 240f, false)
        flower(c, 190f, 785f, 34f, Color.rgb(255, 86, 148))
        flower(c, 1010f, 790f, 32f, Color.rgb(255, 164, 52))
        flower(c, 310f, 825f, 26f, Color.rgb(255, 224, 68))
    }

    fun arcticIglooAurora(c: Canvas) {
        sky(c, Color.rgb(16, 26, 78), Color.rgb(22, 68, 118), Color.rgb(36, 134, 152))
        stars(c, 48, 404, HF * 0.55f)
        // Glowing cartoon Aurora ribbons
        listOf(Color.rgb(88, 248, 196), Color.rgb(168, 112, 255), Color.rgb(82, 224, 255)).forEachIndexed { i, col ->
            val p = Path().apply {
                moveTo(0f, 150f + i * 70f)
                cubicTo(320f, 40f + i * 65f, 760f, 290f + i * 40f, WF, 120f + i * 65f)
            }
            c.drawPath(p, ink(44f, Color.argb(145, Color.red(col), Color.green(col), Color.blue(col))))
            c.drawPath(p, ink(16f, Color.argb(220, Color.red(col), Color.green(col), Color.blue(col))))
        }
        hill(c, 0.68f, 36f, 0.3f, Color.rgb(218, 242, 255))
        hill(c, 0.78f, 26f, 1.8f, Color.WHITE)
        pineTree(c, 180f, 730f, 230f, Color.rgb(42, 138, 148), snow = true)
        pineTree(c, 1020f, 740f, 250f, Color.rgb(42, 138, 148), snow = true)
        // Chunky smiling-free dome Igloo
        c.drawArc(RectF(360f, 390f, 840f, 870f), 180f, 180f, true, fill(Color.rgb(232, 246, 255)))
        c.drawArc(RectF(360f, 390f, 840f, 870f), 180f, 180f, true, ink(10f))
        // Ice brick seams
        c.drawLine(395f, 540f, 805f, 540f, ink(5f, Color.rgb(122, 188, 228)))
        c.drawLine(460f, 465f, 740f, 465f, ink(5f, Color.rgb(122, 188, 228)))
        // Warm glowing doorway tunnel
        c.drawArc(RectF(505f, 555f, 695f, 745f), 180f, 180f, true, fill(Color.rgb(210, 236, 255)))
        c.drawArc(RectF(505f, 555f, 695f, 745f), 180f, 180f, true, ink(9f))
        c.drawArc(RectF(535f, 585f, 665f, 715f), 180f, 180f, true, fill(Color.rgb(255, 206, 92)))
        c.drawArc(RectF(535f, 585f, 665f, 715f), 180f, 180f, true, ink(7f))
    }

    fun sailboatHarbor(c: Canvas) {
        sky(c, Color.rgb(255, 146, 118), Color.rgb(255, 206, 112), Color.rgb(162, 234, 255))
        sun(c, 600f, 420f, 125f, Color.rgb(255, 242, 152))
        cloud(c, 220f, 165f, 1.1f); cloud(c, 960f, 190f, 1.0f)
        waveBand(c, 520f, 18f, Color.rgb(42, 178, 232))
        waveBand(c, 650f, 22f, Color.rgb(28, 138, 208))
        // Cute striped wooden boats
        fun boat(bx: Float, by: Float, s: Float, hull: Int, sailA: Int, sailB: Int) {
            c.drawLine(bx, by, bx, by - 250f * s, ink(8f * s))
            val lSail = Path().apply { moveTo(bx, by - 245f * s); lineTo(bx - 125f * s, by - 36f * s); lineTo(bx, by - 36f * s); close() }
            val rSail = Path().apply { moveTo(bx, by - 220f * s); lineTo(bx + 108f * s, by - 36f * s); lineTo(bx, by - 36f * s); close() }
            c.drawPath(lSail, fill(sailA)); c.drawPath(lSail, ink(8f * s))
            c.drawPath(rSail, fill(sailB)); c.drawPath(rSail, ink(8f * s))
            val h = Path().apply { moveTo(bx - 155f * s, by - 20f * s); lineTo(bx + 155f * s, by - 20f * s); lineTo(bx + 115f * s, by + 56f * s); lineTo(bx - 115f * s, by + 56f * s); close() }
            c.drawPath(h, fill(hull)); c.drawPath(h, ink(9f * s))
        }
        boat(340f, 595f, 0.92f, Color.rgb(245, 76, 86), Color.WHITE, Color.rgb(255, 214, 72))
        boat(845f, 645f, 1.05f, Color.rgb(168, 92, 245), Color.rgb(255, 198, 224), Color.rgb(112, 242, 214))
        waveBand(c, 740f, 20f, Color.rgb(68, 218, 245))
    }

    fun mushroomVillage(c: Canvas) {
        sky(c, Color.rgb(118, 222, 255), Color.rgb(198, 248, 224), Color.rgb(255, 248, 204))
        sun(c, 190f, 150f, 68f)
        cloud(c, 890f, 160f, 1.1f)
        hill(c, 0.62f, 44f, 0.4f, Color.rgb(104, 212, 114))
        hill(c, 0.78f, 32f, 1.9f, Color.rgb(68, 186, 98))
        fun shroom(cx: Float, baseY: Float, s: Float, capCol: Int) {
            roundedBox(c, cx - 86f * s, baseY - 190f * s, cx + 86f * s, baseY, 34f * s, Color.rgb(255, 244, 218), 8f)
            c.drawArc(RectF(cx - 165f * s, baseY - 345f * s, cx + 165f * s, baseY - 70f * s), 180f, 180f, true, fill(capCol))
            c.drawArc(RectF(cx - 165f * s, baseY - 345f * s, cx + 165f * s, baseY - 70f * s), 180f, 180f, true, ink(9f))
            // Spots
            c.drawCircle(cx - 65f * s, baseY - 235f * s, 26f * s, fill(Color.WHITE))
            c.drawCircle(cx + 55f * s, baseY - 255f * s, 22f * s, fill(Color.WHITE))
            c.drawCircle(cx, baseY - 295f * s, 20f * s, fill(Color.WHITE))
            // Door & glowing window
            roundedBox(c, cx - 32f * s, baseY - 102f * s, cx + 32f * s, baseY, 32f * s, Color.rgb(255, 204, 72), 7f)
            circle(c, cx, baseY - 142f * s, 20f * s, Color.rgb(138, 232, 255), 6f)
        }
        shroom(280f, 700f, 0.85f, Color.rgb(174, 98, 245))
        shroom(620f, 755f, 1.15f, Color.rgb(245, 72, 86))
        shroom(940f, 705f, 0.82f, Color.rgb(255, 162, 58))
        flower(c, 160f, 800f, 24f, Color.rgb(255, 128, 184))
        flower(c, 1040f, 805f, 24f, Color.rgb(255, 224, 72))
    }

    fun neonSkyline(c: Canvas) {
        sky(c, Color.rgb(28, 16, 72), Color.rgb(86, 32, 132), Color.rgb(238, 72, 152))
        stars(c, 36, 555, HF * 0.45f)
        circle(c, 600f, 360f, 165f, Color.rgb(255, 212, 88), 8f)
        // Retro horizontal sun stripes
        for (i in 0..4) {
            c.drawRect(420f, 355f + i * 28f, 780f, 368f + i * 28f, fill(Color.rgb(154, 48, 138)))
        }
        val blds = listOf(
            Triple(40f, 390f, 150f) to Color.rgb(42, 34, 98),
            Triple(200f, 250f, 175f) to Color.rgb(54, 42, 118),
            Triple(390f, 320f, 145f) to Color.rgb(34, 28, 86),
            Triple(560f, 175f, 190f) to Color.rgb(48, 38, 114),
            Triple(770f, 290f, 170f) to Color.rgb(38, 30, 92),
            Triple(960f, 220f, 195f) to Color.rgb(58, 42, 126)
        )
        blds.forEach { (g, col) ->
            roundedBox(c, g.first, g.second, g.first + g.third, 760f, 14f, col, 8f)
            val winCol = if (g.first.toInt() % 2 == 0) Color.rgb(82, 242, 255) else Color.rgb(255, 218, 92)
            var y = g.second + 34f
            while (y < 690f) {
                var x = g.first + 24f
                while (x + 28f < g.first + g.third - 12f) {
                    roundedBox(c, x, y, x + 28f, y + 28f, 6f, winCol, 4f)
                    x += 46f
                }
                y += 52f
            }
        }
        // Sleek glowing monorail beam across foreground
        roundedBox(c, -10f, 700f, WF + 10f, 738f, 8f, Color.rgb(68, 228, 255), 7f)
        roundedBox(c, 360f, 646f, 820f, 704f, 28f, Color.rgb(255, 92, 168), 8f)
        for (i in 0..4) roundedBox(c, 405f + i * 76f, 660f, 462f + i * 76f, 690f, 8f, Color.rgb(225, 250, 255), 4f)
        c.drawRect(0f, 738f, WF, HF, fill(Color.rgb(22, 16, 56)))
    }
}
