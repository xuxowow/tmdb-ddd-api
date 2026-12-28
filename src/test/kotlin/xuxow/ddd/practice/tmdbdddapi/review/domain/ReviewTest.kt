package xuxow.ddd.practice.tmdbdddapi.review.domain

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import kotlin.test.assertFailsWith

class ReviewTest {

    private fun review(comment: String) = Review(UserId(1), MovieId(11), Rating(5), comment)

    @Test
    fun `blank comment is rejected`() {
        assertFailsWith<IllegalArgumentException> {review(" ")}
    }

    @Test
    fun `can 500`() {
        assertEquals("a".repeat(500), review("a".repeat(500)).comment)
    }

    @Test
    fun `can not 501`() {
        assertFailsWith<IllegalArgumentException> { review("a".repeat(501))}
    }

}