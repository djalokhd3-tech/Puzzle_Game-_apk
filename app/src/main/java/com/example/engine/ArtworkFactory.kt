package com.example.engine

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Rect
import android.util.LruCache
import com.example.R
import com.example.domain.ArtSource
import com.example.domain.LevelSpec
import com.example.engine.scenes.CartoonDrawUtils
import com.example.engine.scenes.CartoonScenesA
import com.example.engine.scenes.CartoonScenesB
import com.example.engine.scenes.CartoonScenesC

/**
 * Generates and caches 50 completely unique cartoon puzzle bitmaps — one dedicated
 * illustration per level (strictly zero duplicates, zero animals, zero humans).
 */
class ArtworkFactory(private val context: Context) {

    private val rawCache = LruCache<ArtSource, Bitmap>(12)
    private val thumbCache = LruCache<Int, Bitmap>(56)

    fun renderLevelBitmap(level: LevelSpec, targetWidth: Int, targetHeight: Int): Bitmap {
        val base = getOrCreateUniqueArt(level.artSource)
        if (base.width == targetWidth && base.height == targetHeight) {
            return base.copy(Bitmap.Config.ARGB_8888, false)
        }
        val out = Bitmap.createBitmap(targetWidth, targetHeight, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(out)
        val paint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG)
        canvas.drawBitmap(
            base,
            Rect(0, 0, base.width, base.height),
            Rect(0, 0, targetWidth, targetHeight),
            paint
        )
        return out
    }

    fun getOrCreateThumbnail(level: LevelSpec): Bitmap {
        thumbCache.get(level.id)?.let { return it }
        val bmp = renderLevelBitmap(level, 280, 210)
        thumbCache.put(level.id, bmp)
        return bmp
    }

    private fun getOrCreateUniqueArt(source: ArtSource): Bitmap {
        rawCache.get(source)?.let { return it }

        val bmp = when (source) {
            // 1–5: Generated master cartoon images
            ArtSource.CARTOON_PARIS -> decodeSampled(R.drawable.img_cartoon_paris, CartoonDrawUtils.W, CartoonDrawUtils.H)
            ArtSource.CARTOON_CABIN -> decodeSampled(R.drawable.img_cartoon_cabin, CartoonDrawUtils.W, CartoonDrawUtils.H)
            ArtSource.CARTOON_CASTLE -> decodeSampled(R.drawable.img_cartoon_castle, CartoonDrawUtils.W, CartoonDrawUtils.H)
            ArtSource.CARTOON_LIGHTHOUSE -> decodeSampled(R.drawable.img_cartoon_lighthouse, CartoonDrawUtils.W, CartoonDrawUtils.H)
            ArtSource.CARTOON_WINDMILL -> decodeSampled(R.drawable.img_cartoon_windmill, CartoonDrawUtils.W, CartoonDrawUtils.H)

            // 6–20: Scenes A
            ArtSource.ROCKET_LAUNCH -> renderCanvas(CartoonScenesA::rocketLaunch)
            ArtSource.BALLOON_MEADOW -> renderCanvas(CartoonScenesA::balloonMeadow)
            ArtSource.CANDY_CUPCAKE_HOUSE -> renderCanvas(CartoonScenesA::candyCupcakeHouse)
            ArtSource.MAGIC_TREEHOUSE -> renderCanvas(CartoonScenesA::magicTreehouse)
            ArtSource.CORAL_BUBBLE_REEF -> renderCanvas(CartoonScenesA::coralBubbleReef)
            ArtSource.OBSERVATORY_DOME -> renderCanvas(CartoonScenesA::observatoryDome)
            ArtSource.TORII_BRIDGE -> renderCanvas(CartoonScenesA::toriiBridge)
            ArtSource.DESERT_PYRAMIDS -> renderCanvas(CartoonScenesA::desertPyramids)
            ArtSource.TRAIN_VIADUCT -> renderCanvas(CartoonScenesA::trainViaduct)
            ArtSource.FLOATING_SKY_ISLAND -> renderCanvas(CartoonScenesA::floatingSkyIsland)
            ArtSource.TROPICAL_WATERFALL -> renderCanvas(CartoonScenesA::tropicalWaterfall)
            ArtSource.ARCTIC_IGLOO_AURORA -> renderCanvas(CartoonScenesA::arcticIglooAurora)
            ArtSource.SAILBOAT_HARBOR -> renderCanvas(CartoonScenesA::sailboatHarbor)
            ArtSource.MUSHROOM_VILLAGE -> renderCanvas(CartoonScenesA::mushroomVillage)
            ArtSource.NEON_SKYLINE -> renderCanvas(CartoonScenesA::neonSkyline)

            // 21–35: Scenes B
            ArtSource.AUTUMN_PAGODA -> renderCanvas(CartoonScenesB::autumnPagoda)
            ArtSource.CRYSTAL_CAVE -> renderCanvas(CartoonScenesB::crystalCave)
            ArtSource.ICE_CREAM_PARLOR -> renderCanvas(CartoonScenesB::iceCreamParlor)
            ArtSource.VOLCANO_PEAK -> renderCanvas(CartoonScenesB::volcanoPeak)
            ArtSource.CARNIVAL_FERRIS -> renderCanvas(CartoonScenesB::carnivalFerris)
            ArtSource.YELLOW_SUBMARINE -> renderCanvas(CartoonScenesB::yellowSubmarine)
            ArtSource.MOUNTAIN_CABLE_CAR -> renderCanvas(CartoonScenesB::mountainCableCar)
            ArtSource.BOTANICAL_DOME -> renderCanvas(CartoonScenesB::botanicalDome)
            ArtSource.BAMBOO_LANTERNS -> renderCanvas(CartoonScenesB::bambooLanterns)
            ArtSource.WINTER_SNOWGLOBE -> renderCanvas(CartoonScenesB::winterSnowglobe)
            ArtSource.WATERWHEEL_MILL -> renderCanvas(CartoonScenesB::waterwheelMill)
            ArtSource.TEAPOT_COTTAGE -> renderCanvas(CartoonScenesB::teapotCottage)
            ArtSource.TREASURE_CHEST -> renderCanvas(CartoonScenesB::treasureChest)
            ArtSource.SUNFLOWER_BARN -> renderCanvas(CartoonScenesB::sunflowerBarn)
            ArtSource.STAINED_GLASS_ROSE -> renderCanvas(CartoonScenesB::stainedGlassRose)

            // 36–50: Scenes C
            ArtSource.MIDNIGHT_CLOCKTOWER -> renderCanvas(CartoonScenesC::midnightClocktower)
            ArtSource.CAMPFIRE_TENT -> renderCanvas(CartoonScenesC::campfireTent)
            ArtSource.LANTERN_LAKE -> renderCanvas(CartoonScenesC::lanternLake)
            ArtSource.CACTUS_CANYON -> renderCanvas(CartoonScenesC::cactusCanyon)
            ArtSource.HONEY_JAR_CABIN -> renderCanvas(CartoonScenesC::honeyJarCabin)
            ArtSource.SAKURA_GAZEBO -> renderCanvas(CartoonScenesC::sakuraGazebo)
            ArtSource.RETRO_DINER -> renderCanvas(CartoonScenesC::retroDiner)
            ArtSource.PIRATE_GALLEON -> renderCanvas(CartoonScenesC::pirateGalleon)
            ArtSource.BOOKSTACK_TOWER -> renderCanvas(CartoonScenesC::bookstackTower)
            ArtSource.SOLARPUNK_GARDENS -> renderCanvas(CartoonScenesC::solarpunkGardens)
            ArtSource.ORIGAMI_VALLEY -> renderCanvas(CartoonScenesC::origamiValley)
            ArtSource.CONCERT_STAGE -> renderCanvas(CartoonScenesC::concertStage)
            ArtSource.STARLIGHT_BRIDGE -> renderCanvas(CartoonScenesC::starlightBridge)
            ArtSource.ALPINE_CHALET -> renderCanvas(CartoonScenesC::alpineChalet)
            ArtSource.FIREWORKS_FINALE -> renderCanvas(CartoonScenesC::fireworksFinale)
        }

        rawCache.put(source, bmp)
        return bmp
    }

    private fun renderCanvas(drawer: (Canvas) -> Unit): Bitmap {
        val bmp = Bitmap.createBitmap(CartoonDrawUtils.W, CartoonDrawUtils.H, Bitmap.Config.ARGB_8888)
        drawer(Canvas(bmp))
        return bmp
    }

    private fun decodeSampled(resId: Int, reqW: Int, reqH: Int): Bitmap {
        val options = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeResource(context.resources, resId, options)
        var inSampleSize = 1
        while ((options.outHeight / inSampleSize) > reqH * 1.5 && (options.outWidth / inSampleSize) > reqW * 1.5) {
            inSampleSize *= 2
        }
        val decodeOptions = BitmapFactory.Options().apply {
            this.inSampleSize = inSampleSize
            inPreferredConfig = Bitmap.Config.ARGB_8888
        }
        return BitmapFactory.decodeResource(context.resources, resId, decodeOptions)
            ?: Bitmap.createBitmap(reqW, reqH, Bitmap.Config.ARGB_8888)
    }
}
