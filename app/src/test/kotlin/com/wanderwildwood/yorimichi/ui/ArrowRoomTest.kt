package com.wanderwildwood.yorimichi.ui

import org.junit.Assert.assertEquals
import org.junit.Test

class ArrowRoomTest {

    @Test
    fun `the arrow takes what the words leave`() {
        assertEquals(150, arrowSide(room = 400, words = 250, width = 480, least = 96, most = 180))
    }

    @Test
    fun `the arrow is never too small or too large`() {
        assertEquals(96, arrowSide(room = 300, words = 280, width = 480, least = 96, most = 180))
        assertEquals(180, arrowSide(room = 600, words = 200, width = 480, least = 96, most = 180))
    }

    @Test
    fun `the arrow is never wider than the screen`() {
        assertEquals(80, arrowSide(room = 600, words = 200, width = 80, least = 96, most = 180))
    }
}
