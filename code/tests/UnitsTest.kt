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

import org.junit.Assert.assertEquals
import org.junit.Test

class UnitsTest {
    @Test
    fun inchesToMm() {
        assertEquals(25.4, Units.inchesToMm(1.0), 1e-9)
        assertEquals(88.9, Units.inchesToMm(3.5), 1e-9)
    }

    @Test
    fun mmToInches() {
        assertEquals(1.0, Units.mmToInches(25.4), 1e-9)
    }

    @Test
    fun inchesToPoints() {
        assertEquals(72.0, Units.inchesToPoints(1.0), 1e-9)
        assertEquals(252.0, Units.inchesToPoints(3.5), 1e-9)
        assertEquals(144.0, Units.inchesToPoints(2.0), 1e-9)
    }

    @Test
    fun mmToPoints() {
        assertEquals(72.0, Units.mmToPoints(25.4), 1e-9)
        // A4 width: 210 mm = 595.27... pt
        assertEquals(595.2755905511811, Units.mmToPoints(210.0), 1e-6)
    }

    @Test
    fun roundTrips() {
        assertEquals(12.7, Units.pointsToMm(Units.mmToPoints(12.7)), 1e-9)
        assertEquals(5.5, Units.pointsToInches(Units.inchesToPoints(5.5)), 1e-9)
    }

    @Test
    fun usLetterDimensions() {
        assertEquals(612.0, PageSpec.US_LETTER.widthPoints, 1e-9)
        assertEquals(792.0, PageSpec.US_LETTER.heightPoints, 1e-9)
        assertEquals(8.5, PageSpec.US_LETTER.widthInches, 1e-9)
        assertEquals(11.0, PageSpec.US_LETTER.heightInches, 1e-9)
    }

    @Test
    fun a4Dimensions() {
        assertEquals(210.0, PageSpec.A4.widthMm, 1e-9)
        assertEquals(297.0, PageSpec.A4.heightMm, 1e-9)
        assertEquals(595.2755905511811, PageSpec.A4.widthPoints, 1e-6)
        assertEquals(841.8897637795275, PageSpec.A4.heightPoints, 1e-6)
    }
}
