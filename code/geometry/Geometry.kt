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

/** Axis-aligned rectangle in PDF points, origin at the page top-left. */
data class RectPt(
    val x: Double,
    val y: Double,
    val width: Double,
    val height: Double,
) {
    val right: Double get() = x + width
    val bottom: Double get() = y + height
    val centerX: Double get() = x + width / 2
    val centerY: Double get() = y + height / 2

    fun translated(
        dx: Double,
        dy: Double,
    ): RectPt = copy(x = x + dx, y = y + dy)
}

/** A normalized rectangle with coordinates in the 0.0..1.0 design space. */
data class NormalizedRect(
    val x: Double,
    val y: Double,
    val width: Double,
    val height: Double,
) {
    fun toRectPt(
        containerWidth: Double,
        containerHeight: Double,
        offsetX: Double = 0.0,
        offsetY: Double = 0.0,
    ): RectPt =
        RectPt(
            x = offsetX + x * containerWidth,
            y = offsetY + y * containerHeight,
            width = width * containerWidth,
            height = height * containerHeight,
        )
}
