package xuxow.ddd.practice.tmdbdddapi.review.application

import xuxow.ddd.practice.tmdbdddapi.review.domain.MovieId
import xuxow.ddd.practice.tmdbdddapi.review.domain.UserId

interface WatchedMovieChecker {
    fun isWatched(userId: UserId, movieId: MovieId): Boolean
}