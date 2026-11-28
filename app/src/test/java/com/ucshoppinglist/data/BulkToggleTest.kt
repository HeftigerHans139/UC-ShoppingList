package com.ucshoppinglist.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class BulkToggleTest {
    private fun item(status: String, done: Boolean = false) =
        ShoppingItem(id = status, name = "Test", quantity = "1", status = status, done = done)

    @Test
    fun emptyListHasNoTarget() {
        assertNull(bulkToggleTarget(emptyList()))
    }

    @Test
    fun mixedAndPreparedItemsAreMarkedDone() {
        assertEquals(true, bulkToggleTarget(listOf(item("done", true), item("prepared"))))
        assertEquals(true, bulkToggleTarget(listOf(item("open"))))
    }

    @Test
    fun allDoneItemsAreUnmarkedIncludingLegacyStatus() {
        assertEquals(false, bulkToggleTarget(listOf(item("done", true), item("", true))))
    }
}
