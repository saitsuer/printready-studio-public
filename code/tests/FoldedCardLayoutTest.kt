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

import org.junit.Assert.assertEquals
import org.junit.Test

class FoldedCardLayoutTest {
    @Test
    fun outsidePageOrderIsBackCoverThenFrontCover() {
        assertEquals(
            listOf(FoldedPanel.BACK_COVER, FoldedPanel.FRONT_COVER),
            FoldedCardLayout.outsidePanels(),
        )
    }

    @Test
    fun insidePageOrderIsLeftThenRight() {
        assertEquals(
            listOf(FoldedPanel.INSIDE_LEFT, FoldedPanel.INSIDE_RIGHT),
            FoldedCardLayout.insidePanels(),
        )
    }

    @Test
    fun panelRectsSplitOpenSheetInHalf() {
        val open = RectPt(x = 36.0, y = 50.0, width = 720.0, height = 504.0)
        val rects = FoldedCardLayout.panelRects(open)
        assertEquals(2, rects.size)
        assertEquals(36.0, rects[0].x, 1e-9)
        assertEquals(360.0, rects[0].width, 1e-9)
        assertEquals(396.0, rects[1].x, 1e-9)
        assertEquals(360.0, rects[1].width, 1e-9)
        assertEquals(open.height, rects[0].height, 1e-9)
    }

    @Test
    fun foldLineIsAtHorizontalCenter() {
        val open = RectPt(x = 36.0, y = 50.0, width = 720.0, height = 504.0)
        assertEquals(396.0, FoldedCardLayout.foldLineX(open), 1e-9)
    }
}
