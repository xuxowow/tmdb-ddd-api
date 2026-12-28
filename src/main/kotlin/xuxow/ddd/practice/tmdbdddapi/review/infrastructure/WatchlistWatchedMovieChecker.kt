package xuxow.ddd.practice.tmdbdddapi.review.infrastructure

import org.springframework.stereotype.Component
import xuxow.ddd.practice.tmdbdddapi.review.application.WatchedMovieChecker
import xuxow.ddd.practice.tmdbdddapi.review.domain.MovieId
import xuxow.ddd.practice.tmdbdddapi.review.domain.UserId
import xuxow.ddd.practice.tmdbdddapi.watchlist.application.WatchlistService
import xuxow.ddd.practice.tmdbdddapi.watchlist.domain.MovieId as WatchlistMovieId
import xuxow.ddd.practice.tmdbdddapi.watchlist.domain.UserId as WatchlistUserId

@Component
class WatchlistWatchedMovieChecker(private val watchlistService: WatchlistService) : WatchedMovieChecker {
    override fun isWatched(userId: UserId, movieId: MovieId): Boolean =
        watchlistService.getWatchlist(WatchlistUserId(userId.value))
            .isWatched(WatchlistMovieId(movieId.value))
}