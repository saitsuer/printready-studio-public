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

/** How the paper is turned between printing the front and back pages. */
enum class DuplexFlip { LONG_EDGE, SHORT_EDGE }

/**
 * Computes where each back-side item must be placed on page 2 so that it
 * physically aligns with its front-side counterpart after the sheet is
 * flipped.
 *
 * Page 2 is authored so it reads upright after the selected flip:
 * - LONG_EDGE (portrait pages, book-style flip): positions mirror
 *   horizontally, content stays upright.
 * - SHORT_EDGE (calendar-style flip): positions mirror vertically, content
 *   stays upright.
 */
object DuplexTransform {
    fun backRect(
        frontRect: RectPt,
        pageWidth: Double,
        pageHeight: Double,
        flip: DuplexFlip,
    ): RectPt =
        when (flip) {
            DuplexFlip.LONG_EDGE ->
                frontRect.copy(x = pageWidth - frontRect.x - frontRect.width)
            DuplexFlip.SHORT_EDGE ->
                frontRect.copy(y = pageHeight - frontRect.y - frontRect.height)
        }

    /**
     * Maps every front cell to its aligned back cell, keeping the original
     * item index so front N and back N belong to the same physical card.
     */
    fun backArrangement(
        front: SheetArrangement,
        pageWidth: Double,
        pageHeight: Double,
        flip: DuplexFlip,
    ): SheetArrangement =
        front.copy(
            cells =
                front.cells.map { cell ->
                    cell.copy(rect = backRect(cell.rect, pageWidth, pageHeight, flip))
                },
        )

    /**
     * Applies the user's printer calibration offsets (already converted to
     * points). On back pages the offset along the mirrored axis is inverted,
     * because the sheet travels through the printer flipped on that axis.
     */
    fun calibrationOffset(
        offsetX: Double,
        offsetY: Double,
        isBackPage: Boolean,
        flip: DuplexFlip,
    ): Pair<Double, Double> {
        if (!isBackPage) return offsetX to offsetY
        return when (flip) {
            DuplexFlip.LONG_EDGE -> -offsetX to offsetY
            DuplexFlip.SHORT_EDGE -> offsetX to -offsetY
        }
    }
}
