package xuxow.ddd.practice.tmdbdddapi.review.domain

import org.junit.jupiter.api.Assertions.*
import kotlin.test.Test
import kotlin.test.assertFailsWith

class RatingTest {
    @Test
    fun `rating from 1 to 5 is allowed1`() {
        assertEquals(1, Rating(1).value)
        assertEquals(5, Rating(5).value)
    }

    @Test
    fun `rating out of range is rejected`() {
        assertFailsWith<IllegalArgumentException> {Rating(0)}
        assertFailsWith<IllegalArgumentException> {Rating(6)}
    }
}