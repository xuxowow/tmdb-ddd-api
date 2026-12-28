package xuxow.ddd.practice.tmdbdddapi.review.application

import org.junit.jupiter.api.Assertions.*
import xuxow.ddd.practice.tmdbdddapi.review.domain.MovieId
import xuxow.ddd.practice.tmdbdddapi.review.domain.Rating
import xuxow.ddd.practice.tmdbdddapi.review.domain.Review
import xuxow.ddd.practice.tmdbdddapi.review.domain.ReviewException
import xuxow.ddd.practice.tmdbdddapi.review.domain.UserId
import xuxow.ddd.practice.tmdbdddapi.review.infrastructure.InMemoryReviewRepository
import kotlin.test.Test
import kotlin.test.assertFailsWith

class ReviewServiceTest {

    private val repository = InMemoryReviewRepository()

    private fun service(watched:Boolean) = ReviewService(
        repository,
        object : WatchedMovieChecker {
            override fun isWatched(userId: UserId, movieId: MovieId) = watched
        }
    )

    @Test
    fun `review of unwatched movie is rejected`() {
        assertFailsWith<ReviewException> {
            service(watched = false).writeReview(UserId(1), MovieId(11), Rating(5), "good")
        }
    }

    @Test
    fun `review of watched movie is accepted`() {
        service(true).writeReview(UserId(1), MovieId(11), Rating(5), "good")
        assertEquals("good", repository.find(UserId(1), MovieId(11))?.comment, )
    }

}