package xuxow.ddd.practice.tmdbdddapi.watchlist.domain

interface WatchlistRepository {
    fun findByUserId(userId: UserId): Watchlist?
    fun save(watchlist: Watchlist)
}