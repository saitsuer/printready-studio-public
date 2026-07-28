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

class ServicesColumnsTest {
    @Test
    fun singleColumnKeepsOrder() {
        val items = listOf("A", "B", "C")
        assertEquals(listOf(items), ServicesColumns.distribute(items, 1))
    }

    @Test
    fun twoColumnsSplitEvenly() {
        val items = listOf("A", "B", "C", "D")
        assertEquals(
            listOf(listOf("A", "B"), listOf("C", "D")),
            ServicesColumns.distribute(items, 2),
        )
    }

    @Test
    fun oddCountPutsExtraItemInFirstColumn() {
        val items = listOf("A", "B", "C", "D", "E")
        assertEquals(
            listOf(listOf("A", "B", "C"), listOf("D", "E")),
            ServicesColumns.distribute(items, 2),
        )
    }

    @Test
    fun perColumnMatchesDistribution() {
        assertEquals(4, ServicesColumns.perColumn(8, 2))
        assertEquals(5, ServicesColumns.perColumn(9, 2))
        assertEquals(9, ServicesColumns.perColumn(9, 1))
    }

    @Test
    fun invalidColumnCountIsClamped() {
        val items = listOf("A", "B")
        assertEquals(listOf(items), ServicesColumns.distribute(items, 0))
        assertEquals(listOf(listOf("A"), listOf("B")), ServicesColumns.distribute(items, 7))
    }
}
