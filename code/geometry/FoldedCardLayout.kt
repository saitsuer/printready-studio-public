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

/** The four panels of a single-fold card. */
enum class FoldedPanel { FRONT_COVER, BACK_COVER, INSIDE_LEFT, INSIDE_RIGHT }

/**
 * Panel ordering for a single-fold card printed on a landscape sheet.
 *
 * The open sheet is twice as wide as the folded card. After a vertical
 * center fold:
 * - Outside page: left half = back cover, right half = front cover.
 * - Inside page:  left half = inside left, right half = inside right.
 */
object FoldedCardLayout {
    /** Left-to-right panel order on the outside (page 1). */
    fun outsidePanels(): List<FoldedPanel> = listOf(FoldedPanel.BACK_COVER, FoldedPanel.FRONT_COVER)

    /** Left-to-right panel order on the inside (page 2). */
    fun insidePanels(): List<FoldedPanel> = listOf(FoldedPanel.INSIDE_LEFT, FoldedPanel.INSIDE_RIGHT)

    /**
     * Splits an open-card rectangle into its two panel rectangles in
     * left-to-right order.
     */
    fun panelRects(openRect: RectPt): List<RectPt> {
        val half = openRect.width / 2
        return listOf(
            openRect.copy(width = half),
            openRect.copy(x = openRect.x + half, width = half),
        )
    }

    /** X coordinate of the vertical fold line inside the open-card rect. */
    fun foldLineX(openRect: RectPt): Double = openRect.x + openRect.width / 2
}
