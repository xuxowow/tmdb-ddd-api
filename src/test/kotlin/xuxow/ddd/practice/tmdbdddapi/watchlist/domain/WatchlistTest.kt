package xuxow.ddd.practice.tmdbdddapi.watchlist.domain

import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import kotlin.test.assertFailsWith

class WatchlistTest {
    @Test
    fun `can add movie`() {
        val watchlist = Watchlist(UserId(1))

        watchlist.add(MovieId(1))

        assertTrue(watchlist.contains(MovieId(1)))
    }

    @Test
    fun `can not add movie already contains`() {
        val watchlist = Watchlist(UserId(1))

        watchlist.add(MovieId(1))

        assertFailsWith<IllegalStateException> {
            watchlist.add(MovieId(1))
        }
    }

    @Test
    fun `can not exceed watch list max size`() {
        val watchlist = Watchlist(UserId(1))
        repeat(WATCHLIST_MAX_SIZE) { index ->
            watchlist.add(MovieId(index.toLong()))
        }

        assertFailsWith<IllegalStateException> {
            watchlist.add(MovieId(WATCHLIST_MAX_SIZE.toLong() + 1))
        }
    }

    @Test
    fun `can not mark movie as watched when not added`() {
        val watchlist = Watchlist(UserId(1))

        assertFailsWith<IllegalStateException> {
            watchlist.markAsWatched(MovieId(1))
        }
    }

    @Test
    fun `can change movie watched`() {
        val watchlist = Watchlist(UserId(1))
        val movieId = MovieId(1)
        watchlist.add(movieId)
        watchlist.markAsWatched((movieId))

        assertTrue(watchlist.isWatched((movieId)))
    }
}