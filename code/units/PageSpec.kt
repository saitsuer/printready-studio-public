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
package com.printreadystudio.app.core.units

/**
 * Supported physical page sizes. Dimensions are stored in points (1/72 inch)
 * in portrait orientation.
 */
enum class PageSpec(
    val widthPoints: Double,
    val heightPoints: Double,
) {
    US_LETTER(
        widthPoints = Units.inchesToPoints(8.5),
        heightPoints = Units.inchesToPoints(11.0),
    ),
    A4(
        widthPoints = Units.mmToPoints(210.0),
        heightPoints = Units.mmToPoints(297.0),
    ),
    ;

    val widthInches: Double get() = Units.pointsToInches(widthPoints)
    val heightInches: Double get() = Units.pointsToInches(heightPoints)
    val widthMm: Double get() = Units.pointsToMm(widthPoints)
    val heightMm: Double get() = Units.pointsToMm(heightPoints)
}
