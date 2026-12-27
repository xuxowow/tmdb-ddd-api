package xuxow.ddd.practice.tmdbdddapi.watchlist.infrastructure

import org.springframework.stereotype.Repository
import xuxow.ddd.practice.tmdbdddapi.watchlist.domain.UserId
import xuxow.ddd.practice.tmdbdddapi.watchlist.domain.Watchlist
import xuxow.ddd.practice.tmdbdddapi.watchlist.domain.WatchlistRepository
import java.util.concurrent.ConcurrentHashMap

@Repository
class InMemoryWatchlistRepository: WatchlistRepository {
    private val store = ConcurrentHashMap<UserId, Watchlist>()

    override fun findByUserId(userId: UserId): Watchlist? = store[userId]

    override fun save(watchlist: Watchlist) {
        store[watchlist.userId] = watchlist
    }

}