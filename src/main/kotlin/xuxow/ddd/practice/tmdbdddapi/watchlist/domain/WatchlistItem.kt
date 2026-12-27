package xuxow.ddd.practice.tmdbdddapi.watchlist.domain

class WatchlistItem(val movieId: MovieId) {
    var watched: Boolean = false
    private set

    fun markAsWatched() {
        watched = true
    }
}