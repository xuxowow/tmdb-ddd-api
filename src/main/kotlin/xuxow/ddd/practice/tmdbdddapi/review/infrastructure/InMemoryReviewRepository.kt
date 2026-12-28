package xuxow.ddd.practice.tmdbdddapi.review.infrastructure

import org.springframework.stereotype.Repository
import xuxow.ddd.practice.tmdbdddapi.review.domain.MovieId
import xuxow.ddd.practice.tmdbdddapi.review.domain.Review
import xuxow.ddd.practice.tmdbdddapi.review.domain.ReviewRepository
import xuxow.ddd.practice.tmdbdddapi.review.domain.UserId
import java.util.concurrent.ConcurrentHashMap


@Repository
class InMemoryReviewRepository: ReviewRepository {
    private val store = ConcurrentHashMap<Pair<UserId, MovieId>, Review>()
    override fun find(userId: UserId, movieId: MovieId): Review? = store[Pair(userId, movieId)]

    override fun save(review: Review) {
        store[Pair(review.userId, review.movieId)] = review
    }
}