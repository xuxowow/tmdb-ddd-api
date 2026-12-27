package xuxow.ddd.practice.tmdbdddapi.watchlist.presentation

import xuxow.ddd.practice.tmdbdddapi.watchlist.domain.Watchlist

data class WatchlistResponse(val movies: List<MovieItem>) {
    data class MovieItem(val movieId: Long, val watched: Boolean)

    companion object {
        fun from(watchlist: Watchlist) = WatchlistResponse(
            movies = watchlist.items().map { MovieItem(it.movieId.value, it.watched) }
        )
    }
}