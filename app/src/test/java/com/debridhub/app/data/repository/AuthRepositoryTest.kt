package com.debridhub.app.data.repository

import com.debridhub.app.util.toFileSize
import com.debridhub.app.util.toFormattedDuration
import org.junit.Test
import kotlin.test.assertEquals

class UtilsTest {

    @Test
    fun `toFileSize formats bytes correctly`() {
        assertEquals("1.00 KB", 1024L.toFileSize())
        assertEquals("1.00 MB", (1024L * 1024).toFileSize())
        assertEquals("1.00 GB", (1024L * 1024 * 1024).toFileSize())
        assertEquals("500 B", 500L.toFileSize())
    }

    @Test
    fun `toFormattedDuration formats milliseconds correctly`() {
        assertEquals("0:05", 5000L.toFormattedDuration())
        assertEquals("1:00", 60000L.toFormattedDuration())
        assertEquals("1:00:00", 3600000L.toFormattedDuration())
    }
}
