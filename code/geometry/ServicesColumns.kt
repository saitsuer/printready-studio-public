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

/** Pure column-distribution logic for the services list. */
object ServicesColumns {
    /**
     * Splits [items] into [columns] column lists, filling the first column
     * first (top-to-bottom, then left-to-right).
     */
    fun distribute(
        items: List<String>,
        columns: Int,
    ): List<List<String>> {
        val safeColumns = columns.coerceIn(1, 2)
        if (items.isEmpty()) return List(safeColumns) { emptyList() }
        val perColumn = (items.size + safeColumns - 1) / safeColumns
        return (0 until safeColumns).map { column ->
            items.drop(column * perColumn).take(perColumn)
        }
    }

    /** Items per column when distributing [count] items over [columns]. */
    fun perColumn(
        count: Int,
        columns: Int,
    ): Int {
        val safeColumns = columns.coerceIn(1, 2)
        return (count + safeColumns - 1) / safeColumns
    }
}
