package com.example.engine

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PorterDuff
import android.graphics.PorterDuffXfermode
import kotlin.random.Random

/**
 * Represents one classic interlocking jigsaw piece sliced from the level artwork.
 */
data class JigsawPiece(
    val id: Int,
    val row: Int,
    val col: Int,
    val topTab: Int,    // -1 blank, 0 flat edge, +1 tab
    val rightTab: Int,
    val bottomTab: Int,
    val leftTab: Int,
    val isEdgePiece: Boolean,
    val bitmap: Bitmap,
    val boardCellLeft: Float,
    val boardCellTop: Float,
    val padLeft: Float,
    val padTop: Float,
    val cellWidth: Float,
    val cellHeight: Float
)

data class SlicedPuzzle(
    val sourceBitmap: Bitmap,
    val rows: Int,
    val cols: Int,
    val boardWidth: Int,
    val boardHeight: Int,
    val cellWidth: Float,
    val cellHeight: Float,
    val pieces: List<JigsawPiece>,
    val guidePaths: List<Path>
)

/**
 * Deterministically slices any bitmap into authentic curved-tab interlocking jigsaw pieces
 * with beveled inner edges and matching board guide outlines.
 */
object JigsawSlicer {

    private const val TAB_RATIO = 0.22f

    fun slice(
        source: Bitmap,
        rows: Int,
        cols: Int,
        levelSeed: Int
    ): SlicedPuzzle {
        val boardW = source.width
        val boardH = source.height
        val cellW = boardW.toFloat() / cols
        val cellH = boardH.toFloat() / rows
        val tabPad = (minOf(cellW, cellH) * TAB_RATIO * 1.38f)
        val rng = Random(levelSeed * 9973 + rows * 31 + cols)

        // Generate interlocking horizontal & vertical shared edges
        val horizontalEdges = Array(rows + 1) { r ->
            IntArray(cols) {
                if (r == 0 || r == rows) 0 else if (rng.nextBoolean()) 1 else -1
            }
        }
        val verticalEdges = Array(rows) {
            IntArray(cols + 1) { c ->
                if (c == 0 || c == cols) 0 else if (rng.nextBoolean()) 1 else -1
            }
        }

        val pieces = mutableListOf<JigsawPiece>()
        val guidePaths = mutableListOf<Path>()

        val maskPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            style = Paint.Style.FILL
        }
        val srcPaint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG).apply {
            xfermode = PorterDuffXfermode(PorterDuff.Mode.SRC_IN)
        }
        val bevelLightPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.argb(120, 255, 245, 224)
            style = Paint.Style.STROKE
            strokeWidth = maxOf(1.6f, minOf(cellW, cellH) * 0.022f)
        }
        val bevelDarkPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.argb(140, 12, 18, 30)
            style = Paint.Style.STROKE
            strokeWidth = maxOf(1.4f, minOf(cellW, cellH) * 0.018f)
        }

        for (r in 0 until rows) {
            for (c in 0 until cols) {
                val id = r * cols + c
                val topTab = -horizontalEdges[r][c]
                val bottomTab = horizontalEdges[r + 1][c]
                val leftTab = -verticalEdges[r][c]
                val rightTab = verticalEdges[r][c + 1]

                val isEdge = (r == 0 || r == rows - 1 || c == 0 || c == cols - 1)

                val padL = tabPad
                val padT = tabPad
                val pieceW = (cellW + tabPad * 2f).toInt().coerceAtLeast(16)
                val pieceH = (cellH + tabPad * 2f).toInt().coerceAtLeast(16)

                val piecePathLocal = buildPiecePath(
                    left = padL,
                    top = padT,
                    width = cellW,
                    height = cellH,
                    topTab = topTab,
                    rightTab = rightTab,
                    bottomTab = bottomTab,
                    leftTab = leftTab
                )

                val pieceBitmap = Bitmap.createBitmap(pieceW, pieceH, Bitmap.Config.ARGB_8888)
                val canvas = Canvas(pieceBitmap)
                canvas.drawPath(piecePathLocal, maskPaint)

                val matrix = Matrix().apply {
                    setTranslate(padL - c * cellW, padT - r * cellH)
                }
                canvas.drawBitmap(source, matrix, srcPaint)

                // Crisp tactile edge highlight + subtle shadow rim
                canvas.drawPath(piecePathLocal, bevelLightPaint)
                canvas.drawPath(piecePathLocal, bevelDarkPaint)

                pieces.add(
                    JigsawPiece(
                        id = id,
                        row = r,
                        col = c,
                        topTab = topTab,
                        rightTab = rightTab,
                        bottomTab = bottomTab,
                        leftTab = leftTab,
                        isEdgePiece = isEdge,
                        bitmap = pieceBitmap,
                        boardCellLeft = c * cellW,
                        boardCellTop = r * cellH,
                        padLeft = padL,
                        padTop = padT,
                        cellWidth = cellW,
                        cellHeight = cellH
                    )
                )

                // Board guide path in board coordinates
                guidePaths.add(
                    buildPiecePath(
                        left = c * cellW,
                        top = r * cellH,
                        width = cellW,
                        height = cellH,
                        topTab = topTab,
                        rightTab = rightTab,
                        bottomTab = bottomTab,
                        leftTab = leftTab
                    )
                )
            }
        }

        return SlicedPuzzle(
            sourceBitmap = source,
            rows = rows,
            cols = cols,
            boardWidth = boardW,
            boardHeight = boardH,
            cellWidth = cellW,
            cellHeight = cellH,
            pieces = pieces,
            guidePaths = guidePaths
        )
    }

    private fun buildPiecePath(
        left: Float,
        top: Float,
        width: Float,
        height: Float,
        topTab: Int,
        rightTab: Int,
        bottomTab: Int,
        leftTab: Int
    ): Path {
        val path = Path()
        val right = left + width
        val bottom = top + height
        val tabSize = minOf(width, height) * TAB_RATIO

        path.moveTo(left, top)

        // Top edge (left -> right, outward normal = -y)
        appendEdge(path, left, top, right, top, topTab, tabSize)
        // Right edge (top -> bottom, outward normal = +x)
        appendEdge(path, right, top, right, bottom, rightTab, tabSize)
        // Bottom edge (right -> left, outward normal = +y)
        appendEdge(path, right, bottom, left, bottom, bottomTab, tabSize)
        // Left edge (bottom -> top, outward normal = -x)
        appendEdge(path, left, bottom, left, top, leftTab, tabSize)

        path.close()
        return path
    }

    /**
     * Appends a smooth classic jigsaw tab (tabDir = +1 outward, -1 inward, 0 straight)
     * going clockwise from (x0, y0) to (x1, y1).
     */
    private fun appendEdge(
        path: Path,
        x0: Float,
        y0: Float,
        x1: Float,
        y1: Float,
        tabDir: Int,
        tabSize: Float
    ) {
        if (tabDir == 0) {
            path.lineTo(x1, y1)
            return
        }
        val dx = x1 - x0
        val dy = y1 - y0
        val len = kotlin.math.hypot(dx.toDouble(), dy.toDouble()).toFloat()
        val ux = dx / len
        val uy = dy / len
        // Left-hand outward normal for clockwise traversal
        val nx = uy * tabDir
        val ny = -ux * tabDir

        fun pt(u: Float, v: Float): Pair<Float, Float> =
            (x0 + dx * u + nx * v) to (y0 + dy * u + ny * v)

        val p1 = pt(0.36f, 0f)
        val c1 = pt(0.42f, -tabSize * 0.14f)
        val c2 = pt(0.33f, tabSize * 0.68f)
        val p2 = pt(0.42f, tabSize * 0.96f)
        val c3 = pt(0.47f, tabSize * 1.16f)
        val c4 = pt(0.53f, tabSize * 1.16f)
        val p3 = pt(0.58f, tabSize * 0.96f)
        val c5 = pt(0.67f, tabSize * 0.68f)
        val c6 = pt(0.58f, -tabSize * 0.14f)
        val p4 = pt(0.64f, 0f)

        path.lineTo(p1.first, p1.second)
        path.cubicTo(c1.first, c1.second, c2.first, c2.second, p2.first, p2.second)
        path.cubicTo(c3.first, c3.second, c4.first, c4.second, p3.first, p3.second)
        path.cubicTo(c5.first, c5.second, c6.first, c6.second, p4.first, p4.second)
        path.lineTo(x1, y1)
    }
}
