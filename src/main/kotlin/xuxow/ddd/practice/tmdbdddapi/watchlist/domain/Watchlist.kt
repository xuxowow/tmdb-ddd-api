package xuxow.ddd.practice.tmdbdddapi.watchlist.domain

const val WATCHLIST_MAX_SIZE = 20


class Watchlist(val userId: UserId) {
    private val items = mutableListOf<WatchlistItem>()

    fun add(movieId: MovieId) {
        if( items.any { it.movieId == movieId} ) {
            throw WatchlistException("already added movie: ${movieId.value}")
        }

        if(items.size >= WATCHLIST_MAX_SIZE) {
            throw WatchlistException("watchlist can contain at most $WATCHLIST_MAX_SIZE movies")
        }

        items.add(WatchlistItem(movieId))
    }

    fun contains(movieId: MovieId): Boolean {
        return items.any { it.movieId == movieId}
    }

    fun markAsWatched(movieId: MovieId) {
        val item = items.find { it.movieId == movieId }
            ?: throw WatchlistException("movie is not in watchlist : ${movieId.value}")
        item.markAsWatched()
    }

    fun isWatched(movieId: MovieId) : Boolean {
        return items.find {it.movieId == movieId}?.watched == true
    }

    fun items(): List<WatchlistItem> = items.toList()
}