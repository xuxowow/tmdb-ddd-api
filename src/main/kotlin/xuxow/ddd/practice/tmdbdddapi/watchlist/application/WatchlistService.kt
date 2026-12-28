package xuxow.ddd.practice.tmdbdddapi.watchlist.application

import org.springframework.stereotype.Service
import xuxow.ddd.practice.tmdbdddapi.watchlist.domain.MovieId
import xuxow.ddd.practice.tmdbdddapi.watchlist.domain.UserId
import xuxow.ddd.practice.tmdbdddapi.watchlist.domain.Watchlist
import xuxow.ddd.practice.tmdbdddapi.watchlist.domain.WatchlistRepository

@Service
class WatchlistService(private val repository: WatchlistRepository, private val movieTitleProvider: MovieTitleProvider) {
    fun addMovie(userId: UserId, movieId: MovieId) {
        val watchlist = repository.findByUserId(userId) ?: Watchlist(userId)

        watchlist.add(movieId)

        repository.save(watchlist)
    }

    fun markAsWatched(userId:UserId, movieId: MovieId) {
        val watchlist = repository.findByUserId(userId) ?: Watchlist(userId)

        watchlist.markAsWatched(movieId)

        repository.save(watchlist)

    }

    fun getWatchlist(userId: UserId): Watchlist = repository.findByUserId(userId) ?: Watchlist(userId)

    fun getTitle(watchlist: Watchlist): Map<MovieId, String?> = watchlist.items().associate { it.movieId to movieTitleProvider.findTitle(it.movieId) }
}