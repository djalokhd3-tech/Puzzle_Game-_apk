package com.example.engine.scenes

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Path
import android.graphics.RectF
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

/** Levels 36–50: 15 completely distinct bold-outlined cartoon scenes (no animals/humans). */
object CartoonScenesC {

    fun midnightClocktower(c: Canvas) {
        val top = Color.rgb(28, 22, 78)
        sky(c, top, Color.rgb(72, 42, 134), Color.rgb(168, 86, 152))
        stars(c, 36, 121, HF * 0.55f)
        moon(c, 965f, 185f, 82f, top)
        // Side rooftops
        roundedBox(c, 20f, 560f, 445f, HF, 14f, Color.rgb(48, 42, 92), 8f)
        roundedBox(c, 755f, 595f, 1180f, HF, 14f, Color.rgb(54, 44, 102), 8f)
        // Iconic chunky golden Clocktower
        roundedBox(c, 455f, 255f, 745f, HF, 14f, Color.rgb(238, 198, 128), 10f)
        val spire = Path().apply { moveTo(435f, 265f); lineTo(600f, 45f); lineTo(765f, 265f); close() }
        c.drawPath(spire, fill(Color.rgb(54, 86, 128))); c.drawPath(spire, ink(10f))
        circle(c, 600f, 415f, 102f, Color.rgb(255, 248, 214), 10f)
        c.drawLine(600f, 415f, 600f, 340f, ink(10f))
        c.drawLine(600f, 415f, 655f, 442f, ink(10f))
        circle(c, 600f, 415f, 12f, Color.rgb(245, 76, 86), 4f)
        for (i in 0..3) roundedBox(c, 495f + i * 58f, 595f, 535f + i * 58f, 685f, 18f, Color.rgb(255, 218, 92), 6f)
    }

    fun campfireTent(c: Canvas) {
        sky(c, Color.rgb(18, 26, 72), Color.rgb(42, 54, 118), Color.rgb(88, 102, 168))
        stars(c, 46, 222, HF * 0.52f)
        moon(c, 220f, 165f, 64f, Color.rgb(18, 26, 72))
        hill(c, 0.68f, 36f, 0.3f, Color.rgb(36, 128, 98))
        pineTree(c, 165f, 695f, 260f, Color.rgb(28, 104, 82))
        pineTree(c, 1015f, 705f, 280f, Color.rgb(28, 104, 82))
        // Bright yellow A-frame tent
        val tent = Path().apply { moveTo(235f, 740f); lineTo(420f, 455f); lineTo(605f, 740f); close() }
        c.drawPath(tent, fill(Color.rgb(255, 204, 62))); c.drawPath(tent, ink(10f))
        val door = Path().apply { moveTo(360f, 740f); lineTo(420f, 555f); lineTo(480f, 740f); close() }
        c.drawPath(door, fill(Color.rgb(255, 138, 42))); c.drawPath(door, ink(8f))
        // Crackling cartoon campfire
        c.drawCircle(815f, 695f, 170f, fill(Color.argb(60, 255, 184, 52)))
        roundedBox(c, 740f, 725f, 895f, 765f, 16f, Color.rgb(138, 78, 42), 7f)
        val flameOuter = Path().apply { moveTo(745f, 730f); cubicTo(740f, 595f, 815f, 530f, 815f, 505f); cubicTo(835f, 545f, 900f, 605f, 885f, 730f); close() }
        c.drawPath(flameOuter, fill(Color.rgb(255, 102, 42))); c.drawPath(flameOuter, ink(8f))
        val flameInner = Path().apply { moveTo(778f, 728f); quadTo(815f, 585f, 852f, 728f); close() }
        c.drawPath(flameInner, fill(Color.rgb(255, 224, 68)))
    }

    fun lanternLake(c: Canvas) {
        sky(c, Color.rgb(24, 18, 72), Color.rgb(78, 36, 118), Color.rgb(168, 68, 128))
        hill(c, 0.58f, 34f, 0.6f, Color.rgb(42, 28, 78))
        waveBand(c, 610f, 12f, Color.rgb(46, 32, 96))
        val rng = Random(303)
        // Rising glowing cartoon sky lanterns + lake reflections
        repeat(20) {
            val lx = 90f + rng.nextFloat() * 1020f
            val ly = 70f + rng.nextFloat() * 440f
            val s = 0.55f + rng.nextFloat() * 0.72f
            c.drawCircle(lx, ly, 58f * s, fill(Color.argb(55, 255, 206, 72)))
            roundedBox(c, lx - 28f * s, ly - 38f * s, lx + 28f * s, ly + 36f * s, 14f * s, Color.rgb(255, 198, 68), 5f)
            c.drawOval(RectF(lx - 20f * s, 665f + (ly * 0.35f), lx + 20f * s, 685f + (ly * 0.35f)), fill(Color.argb(125, 255, 214, 92)))
        }
    }

    fun cactusCanyon(c: Canvas) {
        sky(c, Color.rgb(255, 118, 128), Color.rgb(255, 178, 92), Color.rgb(255, 232, 148))
        sun(c, 585f, 360f, 110f, Color.rgb(255, 244, 172))
        // Terracotta mesas
        roundedBox(c, -20f, 390f, 340f, 700f, 28f, Color.rgb(218, 98, 68), 9f)
        roundedBox(c, 860f, 360f, 1220f, 700f, 28f, Color.rgb(198, 86, 58), 9f)
        hill(c, 0.70f, 32f, 1.0f, Color.rgb(245, 148, 72))
        hill(c, 0.82f, 24f, 2.2f, Color.rgb(228, 118, 56))
        // Cute chunky Saguaro cacti
        fun cactus(cx: Float, by: Float, h: Float) {
            val g = Color.rgb(62, 198, 108)
            roundedBox(c, cx - 28f, by - h, cx + 28f, by, 28f, g, 9f)
            roundedBox(c, cx - 92f, by - h * 0.72f, cx - 28f, by - h * 0.56f, 24f, g, 8f)
            roundedBox(c, cx - 92f, by - h * 0.90f, cx - 52f, by - h * 0.56f, 20f, g, 8f)
            roundedBox(c, cx + 28f, by - h * 0.62f, cx + 92f, by - h * 0.46f, 24f, g, 8f)
            roundedBox(c, cx + 52f, by - h * 0.82f, cx + 92f, by - h * 0.46f, 20f, g, 8f)
            flower(c, cx, by - h - 10f, 18f, Color.rgb(255, 108, 168))
        }
        cactus(315f, 795f, 290f)
        cactus(890f, 800f, 310f)
    }

    fun honeyJarCabin(c: Canvas) {
        sky(c, Color.rgb(122, 224, 255), Color.rgb(255, 246, 178), Color.rgb(255, 234, 142))
        sun(c, 195f, 150f, 68f)
        cloud(c, 920f, 165f, 1.0f)
        hill(c, 0.70f, 38f, 0.3f, Color.rgb(112, 224, 108))
        // Giant golden cartoon honey-jar house (zero bees/animals!)
        roundedBox(c, 395f, 305f, 805f, 760f, 128f, Color.rgb(255, 198, 42), 10f)
        // Dripping golden honey top lid
        val drip = Path().apply {
            moveTo(390f, 315f); lineTo(810f, 315f); lineTo(810f, 395f)
            quadTo(740f, 455f, 695f, 385f); quadTo(615f, 485f, 545f, 385f); quadTo(465f, 455f, 390f, 395f); close()
        }
        c.drawPath(drip, fill(Color.rgb(255, 232, 92))); c.drawPath(drip, ink(9f))
        roundedBox(c, 425f, 245f, 775f, 320f, 28f, Color.rgb(235, 118, 52), 10f)
        roundedBox(c, 550f, 565f, 650f, 760f, 48f, Color.rgb(154, 86, 42), 8f)
        circle(c, 485f, 515f, 34f, Color.rgb(255, 250, 198), 7f)
        circle(c, 715f, 515f, 34f, Color.rgb(255, 250, 198), 7f)
        flower(c, 220f, 770f, 34f, Color.WHITE)
        flower(c, 980f, 775f, 36f, Color.rgb(255, 152, 198))
    }

    fun sakuraGazebo(c: Canvas) {
        sky(c, Color.rgb(255, 188, 224), Color.rgb(255, 226, 242), Color.rgb(218, 246, 255))
        hill(c, 0.72f, 30f, 0.4f, Color.rgb(138, 224, 152))
        roundTree(c, 180f, 720f, 330f, Color.rgb(255, 134, 188), Color.rgb(255, 206, 228))
        roundTree(c, 1020f, 720f, 320f, Color.rgb(255, 134, 188), Color.rgb(255, 206, 228))
        // Gazebo pillars & deck
        roundedBox(c, 365f, 685f, 835f, 740f, 16f, Color.rgb(245, 242, 235), 9f)
        for (px in listOf(420f, 540f, 660f, 780f)) roundedBox(c, px - 14f, 405f, px + 14f, 695f, 8f, Color.WHITE, 7f)
        // Curved pink dome roof
        val dome = Path().apply { moveTo(325f, 415f); cubicTo(360f, 205f, 840f, 205f, 875f, 415f); close() }
        c.drawPath(dome, fill(Color.rgb(255, 92, 152))); c.drawPath(dome, ink(10f))
        circle(c, 600f, 235f, 24f, Color.rgb(255, 224, 72), 7f)
        // Falling sakura petals
        val rng = Random(41)
        repeat(24) {
            c.drawOval(RectF(rng.nextFloat() * WF, rng.nextFloat() * HF * 0.85f, 0f, 0f).apply { right = left + 22f; bottom = top + 14f }, fill(Color.rgb(255, 168, 212)))
        }
    }

    fun retroDiner(c: Canvas) {
        sky(c, Color.rgb(255, 98, 148), Color.rgb(255, 184, 92), Color.rgb(255, 234, 152))
        sun(c, 600f, 385f, 138f, Color.rgb(255, 242, 162))
        palmTree(c, 165f, 720f, 320f, true)
        palmTree(c, 1035f, 720f, 310f, false)
        // Checkered retro patio
        for (i in 0..11) c.drawRect(i * 100f, 735f, (i + 1) * 100f, HF, fill(if (i % 2 == 0) Color.WHITE else Color.rgb(42, 34, 58)))
        // Chrome curved-roof cartoon diner
        roundedBox(c, 285f, 435f, 915f, 740f, 52f, Color.rgb(78, 224, 228), 10f)
        roundedBox(c, 265f, 405f, 935f, 475f, 38f, Color.rgb(232, 242, 250), 9f)
        c.drawLine(285f, 515f, 915f, 515f, ink(18f, Color.rgb(255, 72, 108)))
        listOf(345f, 495f, 735f).forEach { wx -> roundedBox(c, wx, 555f, wx + 125f, 680f, 18f, Color.rgb(255, 228, 128), 8f) }
        roundedBox(c, 635f, 545f, 725f, 740f, 18f, Color.rgb(255, 92, 128), 8f)
    }

    fun pirateGalleon(c: Canvas) {
        sky(c, Color.rgb(78, 198, 255), Color.rgb(168, 236, 255), Color.rgb(255, 244, 198))
        sun(c, 980f, 165f, 76f)
        cloud(c, 210f, 150f, 1.1f)
        waveBand(c, 635f, 20f, Color.rgb(38, 178, 232))
        // Wooden galleon ship
        val hull = Path().apply { moveTo(245f, 520f); lineTo(955f, 520f); lineTo(855f, 705f); lineTo(345f, 705f); close() }
        c.drawPath(hull, fill(Color.rgb(154, 86, 42))); c.drawPath(hull, ink(10f))
        roundedBox(c, 235f, 430f, 395f, 535f, 14f, Color.rgb(186, 108, 52), 8f)
        // Portholes
        listOf(445f, 545f, 645f, 745f).forEach { px -> circle(c, px, 605f, 24f, Color.rgb(255, 224, 92), 6f) }
        // Tall masts & striped sails
        for (mx in listOf(485f, 725f)) {
            c.drawLine(mx, 520f, mx, 155f, ink(16f, Color.rgb(122, 68, 34)))
            roundedBox(c, mx - 96f, 205f, mx + 96f, 435f, 32f, Color.rgb(255, 248, 232), 9f)
            c.drawLine(mx - 88f, 295f, mx + 88f, 295f, ink(18f, Color.rgb(245, 76, 86)))
            c.drawLine(mx - 88f, 355f, mx + 88f, 355f, ink(18f, Color.rgb(245, 76, 86)))
        }
        waveBand(c, 705f, 22f, Color.rgb(28, 142, 208))
    }

    fun bookstackTower(c: Canvas) {
        sky(c, Color.rgb(72, 48, 148), Color.rgb(142, 92, 208), Color.rgb(255, 198, 224))
        stars(c, 28, 444, HF * 0.55f)
        hill(c, 0.78f, 24f, 0.2f, Color.rgb(112, 214, 152))
        val books = listOf(
            Color.rgb(245, 76, 98), Color.rgb(62, 188, 255), Color.rgb(255, 208, 62),
            Color.rgb(112, 228, 142), Color.rgb(184, 108, 255), Color.rgb(255, 142, 62)
        )
        books.forEachIndexed { idx, col ->
            val w = 480f - idx * 42f
            val by = 780f - idx * 96f
            val ox = if (idx % 2 == 0) -18f else 18f
            roundedBox(c, 600f - w * 0.5f + ox, by - 92f, 600f + w * 0.5f + ox, by, 18f, col, 9f)
            roundedBox(c, 600f - w * 0.36f + ox, by - 72f, 600f + w * 0.44f + ox, by - 20f, 10f, Color.rgb(255, 248, 224), 5f)
        }
        // Glowing golden skylight star atop the bookstack
        sparkle(c, 600f, 130f, 64f, Color.rgb(255, 232, 92))
    }

    fun solarpunkGardens(c: Canvas) {
        sky(c, Color.rgb(58, 204, 248), Color.rgb(168, 246, 228), Color.rgb(255, 246, 198))
        sun(c, 985f, 145f, 72f)
        hill(c, 0.72f, 36f, 0.8f, Color.rgb(88, 222, 134))
        // Curved sleek white eco towers with hanging gardens
        listOf(Triple(260f, 300f, 200f), Triple(500f, 165f, 220f), Triple(760f, 265f, 200f)).forEach { (x, top, w) ->
            roundedBox(c, x, top, x + w, 780f, 68f, Color.rgb(245, 252, 255), 9f)
            roundedBox(c, x + 28f, top + 65f, x + w - 28f, top + 145f, 24f, Color.rgb(104, 228, 255), 6f)
            roundedBox(c, x + 18f, top + 205f, x + w - 18f, top + 258f, 24f, Color.rgb(68, 212, 118), 6f)
            roundedBox(c, x + 28f, top + 315f, x + w - 28f, top + 395f, 24f, Color.rgb(104, 228, 255), 6f)
        }
        // Clean pastel wind turbine
        c.drawLine(1045f, 770f, 1045f, 405f, ink(14f, Color.WHITE))
        for (a in listOf(0, 120, 240)) {
            c.save(); c.translate(1045f, 405f); c.rotate(a.toFloat())
            c.drawOval(RectF(-16f, -150f, 16f, 0f), fill(Color.rgb(255, 252, 245)))
            c.drawOval(RectF(-16f, -150f, 16f, 0f), ink(6f))
            c.restore()
        }
        circle(c, 1045f, 405f, 20f, Color.rgb(255, 206, 72), 6f)
    }

    fun origamiValley(c: Canvas) {
        sky(c, Color.rgb(255, 168, 134), Color.rgb(255, 222, 152), Color.rgb(198, 242, 255))
        sun(c, 600f, 235f, 96f, Color.rgb(255, 92, 92), Color.argb(80, 255, 130, 100))
        // Crisp faceted geometric folded-paper mountains
        fun facet(x1: Float, y1: Float, x2: Float, y2: Float, x3: Float, y3: Float, col: Int) {
            val p = Path().apply { moveTo(x1, y1); lineTo(x2, y2); lineTo(x3, y3); close() }
            c.drawPath(p, fill(col)); c.drawPath(p, ink(7f))
        }
        facet(0f, 760f, 260f, 290f, 260f, 760f, Color.rgb(86, 178, 245))
        facet(260f, 290f, 520f, 760f, 260f, 760f, Color.rgb(52, 132, 208))
        facet(420f, 760f, 740f, 220f, 740f, 760f, Color.rgb(168, 118, 245))
        facet(740f, 220f, 1080f, 760f, 740f, 760f, Color.rgb(112, 72, 198))
        facet(840f, 760f, 1090f, 360f, 1200f, 760f, Color.rgb(255, 134, 174))
        facet(0f, 760f, WF, 760f, 600f, HF, Color.rgb(112, 238, 204))
        facet(0f, 760f, 600f, HF, 0f, HF, Color.rgb(58, 198, 168))
        facet(WF, 760f, WF, HF, 600f, HF, Color.rgb(72, 212, 186))
    }

    fun concertStage(c: Canvas) {
        sky(c, Color.rgb(42, 24, 98), Color.rgb(118, 42, 152), Color.rgb(238, 86, 148))
        // Spotlights sweeping down
        c.drawPath(Path().apply { moveTo(240f, 0f); lineTo(520f, HF); lineTo(120f, HF); close() }, fill(Color.argb(46, 255, 242, 128)))
        c.drawPath(Path().apply { moveTo(960f, 0f); lineTo(1080f, HF); lineTo(680f, HF); close() }, fill(Color.argb(46, 112, 242, 255)))
        // Golden arch stage curtain
        c.drawArc(RectF(180f, 165f, 1020f, 1005f), 180f, 180f, true, fill(Color.rgb(255, 212, 86)))
        c.drawArc(RectF(180f, 165f, 1020f, 1005f), 180f, 180f, true, ink(10f))
        c.drawArc(RectF(240f, 225f, 960f, 945f), 180f, 180f, true, fill(Color.rgb(38, 28, 86)))
        c.drawRect(0f, 695f, WF, HF, fill(Color.rgb(198, 122, 62)))
        c.drawLine(0f, 695f, WF, 695f, ink(9f))
        // Giant floating colorful cartoon music notes
        fun note(nx: Float, ny: Float, col: Int) {
            c.drawLine(nx + 28f, ny, nx + 28f, ny - 138f, ink(14f, col))
            c.drawLine(nx + 28f, ny - 138f, nx + 88f, ny - 108f, ink(14f, col))
            circle(c, nx, ny, 34f, col, 7f)
        }
        note(365f, 540f, Color.rgb(78, 242, 255))
        note(575f, 445f, Color.rgb(255, 218, 62))
        note(795f, 555f, Color.rgb(255, 112, 188))
    }

    fun starlightBridge(c: Canvas) {
        sky(c, Color.rgb(16, 18, 64), Color.rgb(68, 34, 148), Color.rgb(184, 72, 198))
        stars(c, 52, 488, HF * 0.65f)
        // Nebula clouds
        c.drawCircle(340f, 240f, 165f, fill(Color.argb(65, 86, 242, 255)))
        c.drawCircle(860f, 265f, 175f, fill(Color.argb(65, 255, 112, 212)))
        // Canyon silhouettes
        hill(c, 0.72f, 40f, 0.1f, Color.rgb(34, 24, 78))
        // Glowing arched crystal bridge
        val arch = Path().apply { moveTo(0f, 705f); quadTo(600f, 285f, WF, 705f); lineTo(WF, 775f); quadTo(600f, 360f, 0f, 775f); close() }
        c.drawPath(arch, fill(Color.rgb(92, 242, 255))); c.drawPath(arch, ink(10f, Color.WHITE))
        for (i in 1..9) {
            val t = i / 10f
            val px = t * WF
            val py = (1 - t) * (1 - t) * 705f + 2 * (1 - t) * t * 285f + t * t * 705f
            c.drawLine(px, py, px, py - 58f, ink(8f, Color.WHITE))
            sparkle(c, px, py - 68f, 22f, Color.rgb(255, 232, 92))
        }
    }

    fun alpineChalet(c: Canvas) {
        sky(c, Color.rgb(255, 142, 184), Color.rgb(255, 206, 214), Color.rgb(198, 224, 255))
        // Pink alpenglow mountain peaks
        c.drawPath(Path().apply { moveTo(-20f, HF); lineTo(340f, 185f); lineTo(760f, HF); close() }, fill(Color.rgb(168, 178, 235)))
        c.drawPath(Path().apply { moveTo(420f, HF); lineTo(880f, 155f); lineTo(1220f, HF); close() }, fill(Color.rgb(198, 168, 228)))
        hill(c, 0.68f, 34f, 0.4f, Color.WHITE)
        // Tiered Swiss-style alpine chalets
        fun chalet(cx: Float, by: Float, s: Float, wall: Int, roofCol: Int) {
            roundedBox(c, cx - 125f * s, by - 165f * s, cx + 125f * s, by, 14f * s, wall, 8f)
            val rf = Path().apply { moveTo(cx - 165f * s, by - 148f * s); lineTo(cx, by - 255f * s); lineTo(cx + 165f * s, by - 148f * s); close() }
            c.drawPath(rf, fill(roofCol)); c.drawPath(rf, ink(8f))
            roundedBox(c, cx - 68f * s, by - 108f * s, cx - 18f * s, by - 58f * s, 8f, Color.rgb(255, 224, 96), 5f)
            roundedBox(c, cx + 18f * s, by - 108f * s, cx + 68f * s, by - 58f * s, 8f, Color.rgb(255, 224, 96), 5f)
        }
        chalet(310f, 705f, 0.85f, Color.rgb(245, 212, 168), Color.rgb(168, 86, 62))
        chalet(645f, 760f, 1.15f, Color.rgb(255, 228, 184), Color.rgb(224, 72, 86))
        chalet(970f, 700f, 0.80f, Color.rgb(235, 206, 178), Color.rgb(72, 138, 168))
        pineTree(c, 130f, 760f, 215f, Color.rgb(42, 158, 138), snow = true)
    }

    fun fireworksFinale(c: Canvas) {
        sky(c, Color.rgb(26, 22, 86), Color.rgb(72, 34, 142), Color.rgb(142, 52, 152))
        stars(c, 42, 500, HF * 0.55f)
        rainbow(c, 600f, 680f, 440f, 20f)
        // Festive bursting cartoon fireworks
        fun burst(bx: Float, by: Float, r: Float, col: Int) {
            for (i in 0..11) {
                val a = i * (2.0 * PI / 12.0)
                val ex = bx + cos(a).toFloat() * r
                val ey = by + sin(a).toFloat() * r
                c.drawLine(bx + cos(a).toFloat() * r * 0.25f, by + sin(a).toFloat() * r * 0.25f, ex, ey, ink(10f, col))
                circle(c, ex, ey, 11f, Color.WHITE, 3f)
            }
            sparkle(c, bx, by, 30f, Color.rgb(255, 242, 118))
        }
        burst(255f, 220f, 128f, Color.rgb(255, 92, 152))
        burst(600f, 185f, 142f, Color.rgb(255, 218, 62))
        burst(950f, 230f, 122f, Color.rgb(78, 242, 255))
        // Grand golden finale castle silhouette
        roundedBox(c, 395f, 520f, 805f, 825f, 16f, Color.rgb(255, 224, 148), 9f)
        roundedBox(c, 325f, 435f, 435f, 825f, 14f, Color.rgb(255, 198, 112), 9f)
        roundedBox(c, 765f, 435f, 875f, 825f, 14f, Color.rgb(255, 198, 112), 9f)
        for ((tx, ty, col) in listOf(Triple(380f, 305f, Color.rgb(245, 76, 112)), Triple(600f, 285f, Color.rgb(78, 198, 255)), Triple(820f, 305f, Color.rgb(168, 108, 255)))) {
            val cone = Path().apply { moveTo(tx - 72f, ty + 145f); lineTo(tx, ty); lineTo(tx + 72f, ty + 145f); close() }
            c.drawPath(cone, fill(col)); c.drawPath(cone, ink(9f))
        }
        roundedBox(c, 545f, 645f, 655f, 825f, 54f, Color.rgb(255, 242, 138), 8f)
    }
}
