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
 * Physical unit conversions used across the app.
 *
 * 1 inch = 25.4 mm
 * 1 inch = 72 PDF points
 */
object Units {
    const val MM_PER_INCH = 25.4
    const val POINTS_PER_INCH = 72.0
    const val POINTS_PER_MM = POINTS_PER_INCH / MM_PER_INCH

    fun inchesToMm(inches: Double): Double = inches * MM_PER_INCH

    fun mmToInches(mm: Double): Double = mm / MM_PER_INCH

    fun inchesToPoints(inches: Double): Double = inches * POINTS_PER_INCH

    fun pointsToInches(points: Double): Double = points / POINTS_PER_INCH

    fun mmToPoints(mm: Double): Double = mm * POINTS_PER_MM

    fun pointsToMm(points: Double): Double = points / POINTS_PER_MM
}

/** Unit the user prefers to see in dimension labels. */
enum class DisplayUnit { INCHES, MILLIMETERS }
