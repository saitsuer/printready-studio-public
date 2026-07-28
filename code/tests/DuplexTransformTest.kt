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
import org.junit.Test

class DuplexTransformTest {
    private val page = PageSpec.US_LETTER
    private val cardW = Units.inchesToPoints(3.5)
    private val cardH = Units.inchesToPoints(2.0)

    private fun frontGrid(): SheetArrangement =
        SheetLayout.fixedGrid(page.widthPoints, page.heightPoints, cardW, cardH, 2, 5)

    @Test
    fun longEdgeMirrorsHorizontally() {
        val front = RectPt(x = 54.0, y = 100.0, width = cardW, height = cardH)
        val back = DuplexTransform.backRect(front, page.widthPoints, page.heightPoints, DuplexFlip.LONG_EDGE)
        assertEquals(page.widthPoints - front.x - cardW, back.x, 1e-9)
        assertEquals(front.y, back.y, 1e-9)
    }

    @Test
    fun shortEdgeMirrorsVertically() {
        val front = RectPt(x = 54.0, y = 100.0, width = cardW, height = cardH)
        val back = DuplexTransform.backRect(front, page.widthPoints, page.heightPoints, DuplexFlip.SHORT_EDGE)
        assertEquals(front.x, back.x, 1e-9)
        assertEquals(page.heightPoints - front.y - cardH, back.y, 1e-9)
    }

    /**
     * Physical alignment proof for the long-edge flip: after flipping the
     * sheet about its vertical axis, the physical location of back cell N
     * (mirrored back to front coordinates) must equal front cell N.
     */
    @Test
    fun longEdgeBackCellsPhysicallyAlignWithFrontCells() {
        val front = frontGrid()
        val back =
            DuplexTransform.backArrangement(front, page.widthPoints, page.heightPoints, DuplexFlip.LONG_EDGE)
        front.cells.zip(back.cells).forEach { (frontCell, backCell) ->
            assertEquals(frontCell.index, backCell.index)
            // Flip the printed back page about the vertical axis to see where
            // the ink lands on the physical front-side coordinate system.
            val physicalX = page.widthPoints - backCell.rect.x - backCell.rect.width
            assertEquals(frontCell.rect.x, physicalX, 1e-6)
            assertEquals(frontCell.rect.y, backCell.rect.y, 1e-6)
        }
    }

    @Test
    fun shortEdgeBackCellsPhysicallyAlignWithFrontCells() {
        val front = frontGrid()
        val back =
            DuplexTransform.backArrangement(front, page.widthPoints, page.heightPoints, DuplexFlip.SHORT_EDGE)
        front.cells.zip(back.cells).forEach { (frontCell, backCell) ->
            val physicalY = page.heightPoints - backCell.rect.y - backCell.rect.height
            assertEquals(frontCell.rect.y, physicalY, 1e-6)
            assertEquals(frontCell.rect.x, backCell.rect.x, 1e-6)
        }
    }

    @Test
    fun backPagesKeepExactCardSize() {
        val front = frontGrid()
        listOf(DuplexFlip.LONG_EDGE, DuplexFlip.SHORT_EDGE).forEach { flip ->
            val back = DuplexTransform.backArrangement(front, page.widthPoints, page.heightPoints, flip)
            back.cells.forEach { cell ->
                assertEquals(cardW, cell.rect.width, 1e-9)
                assertEquals(cardH, cell.rect.height, 1e-9)
            }
        }
    }

    @Test
    fun calibrationOffsetUnchangedOnFrontPages() {
        val (x, y) = DuplexTransform.calibrationOffset(3.0, -2.0, isBackPage = false, DuplexFlip.LONG_EDGE)
        assertEquals(3.0, x, 1e-9)
        assertEquals(-2.0, y, 1e-9)
    }

    @Test
    fun calibrationOffsetInvertsMirroredAxisOnBackPages() {
        val (longX, longY) =
            DuplexTransform.calibrationOffset(3.0, -2.0, isBackPage = true, DuplexFlip.LONG_EDGE)
        assertEquals(-3.0, longX, 1e-9)
        assertEquals(-2.0, longY, 1e-9)

        val (shortX, shortY) =
            DuplexTransform.calibrationOffset(3.0, -2.0, isBackPage = true, DuplexFlip.SHORT_EDGE)
        assertEquals(3.0, shortX, 1e-9)
        assertEquals(2.0, shortY, 1e-9)
    }
}
