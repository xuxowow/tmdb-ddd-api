package xuxow.ddd.practice.tmdbdddapi.watchlist.presentation

import xuxow.ddd.practice.tmdbdddapi.watchlist.domain.MovieId
import xuxow.ddd.practice.tmdbdddapi.watchlist.domain.Watchlist

data class WatchlistResponse(val movies: List<MovieItem>) {
    data class MovieItem(val movieId: Long, val watched: Boolean, val title: String?)

    companion object {
        fun from(watchlist: Watchlist, titles: Map<MovieId, String?>) = WatchlistResponse(
            movies = watchlist.items().map { MovieItem(it.movieId.value, it.watched, titles[it.movieId]) }
        )
    }
}