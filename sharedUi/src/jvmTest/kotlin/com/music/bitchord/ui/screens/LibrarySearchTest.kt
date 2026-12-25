package com.music.bitchord.ui.screens

import com.music.bitchord.data.model.ShelfItem
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LibrarySearchTest {
    private fun item(title: String, subtitle: String = "") =
        ShelfItem(title = title, subtitle = subtitle, thumbnailUrl = null, videoId = null, browseId = title)

    @Test fun blankQueryMatchesEverything() {
        assertTrue(item("Gym").matchesLibraryQuery("   "))
    }

    @Test fun everyWordMustMatchSomewhere() {
        val album = item("Discovery", "Daft Punk")
        assertTrue(album.matchesLibraryQuery("DISCOVERY punk"))
        assertFalse(album.matchesLibraryQuery("discovery justice"))
    }
}
