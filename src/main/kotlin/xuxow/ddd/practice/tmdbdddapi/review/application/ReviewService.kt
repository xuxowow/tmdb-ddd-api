package xuxow.ddd.practice.tmdbdddapi.review.application

import org.springframework.stereotype.Service
import xuxow.ddd.practice.tmdbdddapi.review.domain.MovieId
import xuxow.ddd.practice.tmdbdddapi.review.domain.Rating
import xuxow.ddd.practice.tmdbdddapi.review.domain.Review
import xuxow.ddd.practice.tmdbdddapi.review.domain.ReviewException
import xuxow.ddd.practice.tmdbdddapi.review.domain.ReviewRepository
import xuxow.ddd.practice.tmdbdddapi.review.domain.UserId

@Service
class ReviewService(
    private val repository: ReviewRepository,
    private val watchedMovieChecker: WatchedMovieChecker
) {
    fun writeReview(userId: UserId, movieId: MovieId, rating: Rating, comment: String) {
        if( !watchedMovieChecker.isWatched(userId, movieId)) {
            throw ReviewException("movie is not watched: ${movieId.value}")
        }
        repository.save( Review(userId, movieId, rating, comment))
    }
}