/*
 * PrintReady Studio — © 2026 saitsuer. All rights reserved.
 *
 * Published excerpt of a proprietary Android application.
 * Provided for review only. Reuse, redistribution, or publication
 * of this code or any derivative is not permitted. See LICENSE.
 *
 * Authorship signature — release signing certificate SHA-256:
 * 62:29:3C:07…F3:F0:9C:1D  (full value in NOTICE.md)
 */
package com.printreadystudio.app.core.geometry

import kotlin.math.floor
import kotlin.math.min

/** One placed item cell on a printed sheet. */
data class SheetCell(
    val index: Int,
    val column: Int,
    val row: Int,
    val rect: RectPt,
)

/** A computed sheet arrangement for one page. */
data class SheetArrangement(
    val columns: Int,
    val rows: Int,
    val cells: List<SheetCell>,
)

/**
 * Pure sheet-layout math shared by the on-screen preview and the PDF engine.
 * All values are PDF points with the origin at the page top-left.
 */
object SheetLayout {
    /** Minimum unprintable margin most desktop printers require. */
    const val DEFAULT_PRINTER_MARGIN_PT = 18.0 // 0.25 inch

    /**
     * Lays out a fixed grid (for example 2x5 business cards) centered on the
     * page with equal gutters.
     */
    fun fixedGrid(
        pageWidth: Double,
        pageHeight: Double,
        itemWidth: Double,
        itemHeight: Double,
        columns: Int,
        rows: Int,
        gutter: Double = 0.0,
    ): SheetArrangement {
        require(columns > 0 && rows > 0) { "Grid must have at least one column and row" }
        val gridWidth = columns * itemWidth + (columns - 1) * gutter
        val gridHeight = rows * itemHeight + (rows - 1) * gutter
        val originX = (pageWidth - gridWidth) / 2
        val originY = (pageHeight - gridHeight) / 2
        val cells = mutableListOf<SheetCell>()
        var index = 0
        for (row in 0 until rows) {
            for (column in 0 until columns) {
                cells +=
                    SheetCell(
                        index = index,
                        column = column,
                        row = row,
                        rect =
                            RectPt(
                                x = originX + column * (itemWidth + gutter),
                                y = originY + row * (itemHeight + gutter),
                                width = itemWidth,
                                height = itemHeight,
                            ),
                    )
                index++
            }
        }
        return SheetArrangement(columns, rows, cells)
    }

    /**
     * Largest column/row grid of [itemWidth] x [itemHeight] items that fits
     * inside the page margins with [gutter] spacing. Falls back to 1x1 when a
     * single item is larger than the usable area, so oversized products still
     * print centered instead of failing.
     */
    fun maxFitGrid(
        pageWidth: Double,
        pageHeight: Double,
        itemWidth: Double,
        itemHeight: Double,
        margin: Double = DEFAULT_PRINTER_MARGIN_PT,
        gutter: Double = 0.0,
    ): Pair<Int, Int> {
        val usableWidth = pageWidth - 2 * margin
        val usableHeight = pageHeight - 2 * margin
        val columns =
            floor((usableWidth + gutter) / (itemWidth + gutter)).toInt().coerceAtLeast(1)
        val rows =
            floor((usableHeight + gutter) / (itemHeight + gutter)).toInt().coerceAtLeast(1)
        return columns to rows
    }

    /** Result of the automatic label layout calculation. */
    data class AutoGridResult(
        val columns: Int,
        val rows: Int,
        val perPage: Int,
        val pageCount: Int,
        val pages: List<SheetArrangement>,
    )

    /**
     * Computes how many labels fit per page and produces per-page
     * arrangements until [quantity] items are placed.
     */
    fun autoGrid(
        pageWidth: Double,
        pageHeight: Double,
        itemWidth: Double,
        itemHeight: Double,
        quantity: Int,
        margin: Double = DEFAULT_PRINTER_MARGIN_PT,
        horizontalGutter: Double = 0.0,
        verticalGutter: Double = 0.0,
    ): AutoGridResult {
        require(quantity > 0) { "Quantity must be positive" }
        val usableWidth = pageWidth - 2 * margin
        val usableHeight = pageHeight - 2 * margin
        val columns =
            floor((usableWidth + horizontalGutter) / (itemWidth + horizontalGutter)).toInt().coerceAtLeast(0)
        val rows =
            floor((usableHeight + verticalGutter) / (itemHeight + verticalGutter)).toInt().coerceAtLeast(0)
        require(columns > 0 && rows > 0) {
            "Item of ${itemWidth}x$itemHeight pt does not fit on the selected page"
        }
        val perPage = columns * rows
        val pageCount = (quantity + perPage - 1) / perPage
        val pages =
            (0 until pageCount).map { page ->
                val remaining = quantity - page * perPage
                val countOnPage = min(perPage, remaining)
                val full = fixedGrid(pageWidth, pageHeight, itemWidth, itemHeight, columns, rows, horizontalGutter)
                SheetArrangement(columns, rows, full.cells.take(countOnPage))
            }
        return AutoGridResult(columns, rows, perPage, pageCount, pages)
    }
}
