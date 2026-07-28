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

import com.printreadystudio.app.core.units.PageSpec
import com.printreadystudio.app.core.units.Units
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SheetLayoutTest {
    private val cardW = Units.inchesToPoints(3.5)
    private val cardH = Units.inchesToPoints(2.0)
    private val page = PageSpec.US_LETTER

    @Test
    fun businessCardGridIs2x5Centered() {
        val arrangement =
            SheetLayout.fixedGrid(page.widthPoints, page.heightPoints, cardW, cardH, 2, 5)
        assertEquals(10, arrangement.cells.size)

        // The grid must be horizontally and vertically centered.
        val first = arrangement.cells.first().rect
        val last = arrangement.cells.last().rect
        val leftGap = first.x
        val rightGap = page.widthPoints - last.right
        val topGap = first.y
        val bottomGap = page.heightPoints - last.bottom
        assertEquals(leftGap, rightGap, 1e-6)
        assertEquals(topGap, bottomGap, 1e-6)

        // Cards keep their exact physical size.
        arrangement.cells.forEach { cell ->
            assertEquals(cardW, cell.rect.width, 1e-9)
            assertEquals(cardH, cell.rect.height, 1e-9)
        }
    }

    @Test
    fun gridIndexingIsRowMajor() {
        val arrangement =
            SheetLayout.fixedGrid(page.widthPoints, page.heightPoints, cardW, cardH, 2, 5)
        val cell3 = arrangement.cells[3]
        assertEquals(1, cell3.column)
        assertEquals(1, cell3.row)
    }

    @Test
    fun maxFitGridBusinessCardIs2x5OnLetterAndA4() {
        val letter = SheetLayout.maxFitGrid(page.widthPoints, page.heightPoints, cardW, cardH)
        assertEquals(2 to 5, letter)

        val a4 = PageSpec.A4
        val onA4 = SheetLayout.maxFitGrid(a4.widthPoints, a4.heightPoints, cardW, cardH)
        assertEquals(2 to 5, onA4)
    }

    @Test
    fun maxFitGridFlatCardIsSingle() {
        val flatW = Units.inchesToPoints(5.0)
        val flatH = Units.inchesToPoints(7.0)
        val grid = SheetLayout.maxFitGrid(page.widthPoints, page.heightPoints, flatW, flatH)
        assertEquals(1 to 1, grid)
    }

    @Test
    fun maxFitGridGiftTagFillsThePage() {
        val tagW = Units.inchesToPoints(2.0)
        val tagH = Units.inchesToPoints(3.5)
        val (columns, rows) = SheetLayout.maxFitGrid(page.widthPoints, page.heightPoints, tagW, tagH)
        assertEquals(4, columns)
        assertEquals(3, rows)
    }

    @Test
    fun maxFitGridFallsBackTo1x1ForOversizedItems() {
        val hugeW = Units.inchesToPoints(9.0)
        val hugeH = Units.inchesToPoints(12.0)
        val grid = SheetLayout.maxFitGrid(page.widthPoints, page.heightPoints, hugeW, hugeH)
        assertEquals(1 to 1, grid)
    }

    @Test
    fun addressLabelAutoGrid() {
        val labelW = Units.inchesToPoints(2.625)
        val labelH = Units.inchesToPoints(1.0)
        val result =
            SheetLayout.autoGrid(
                pageWidth = page.widthPoints,
                pageHeight = page.heightPoints,
                itemWidth = labelW,
                itemHeight = labelH,
                quantity = 30,
            )
        assertEquals(3, result.columns)
        assertEquals(10, result.rows)
        assertEquals(30, result.perPage)
        assertEquals(1, result.pageCount)
        assertEquals(30, result.pages.first().cells.size)
    }

    @Test
    fun autoGridContinuesToMorePages() {
        val labelW = Units.inchesToPoints(2.625)
        val labelH = Units.inchesToPoints(1.0)
        val result =
            SheetLayout.autoGrid(
                pageWidth = page.widthPoints,
                pageHeight = page.heightPoints,
                itemWidth = labelW,
                itemHeight = labelH,
                quantity = 45,
            )
        assertEquals(2, result.pageCount)
        assertEquals(30, result.pages[0].cells.size)
        assertEquals(15, result.pages[1].cells.size)
    }

    @Test
    fun autoGridNeverStretchesItems() {
        val stickerEdge = Units.inchesToPoints(2.0)
        val result =
            SheetLayout.autoGrid(
                pageWidth = page.widthPoints,
                pageHeight = page.heightPoints,
                itemWidth = stickerEdge,
                itemHeight = stickerEdge,
                quantity = 12,
            )
        result.pages.flatMap { it.cells }.forEach { cell ->
            assertEquals(stickerEdge, cell.rect.width, 1e-9)
            assertEquals(stickerEdge, cell.rect.height, 1e-9)
        }
        assertTrue(result.columns >= 1 && result.rows >= 1)
    }
}
