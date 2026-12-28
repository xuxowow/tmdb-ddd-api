package xuxow.ddd.practice.tmdbdddapi.watchlist.application

import org.junit.jupiter.api.Test
import xuxow.ddd.practice.tmdbdddapi.watchlist.domain.MovieId
import xuxow.ddd.practice.tmdbdddapi.watchlist.domain.UserId
import xuxow.ddd.practice.tmdbdddapi.watchlist.infrastructure.InMemoryWatchlistRepository
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class WatchlistServiceTest {
    private val repository = InMemoryWatchlistRepository()
    private val movieTitleProvider = object: MovieTitleProvider {
        override fun findTitle(movieId: MovieId): String? = "title ${movieId.value}"
    }
    private val service = WatchlistService(repository, movieTitleProvider)

    @Test
    fun `added movie is saved`() {
        service.addMovie(UserId(1), MovieId(100))

        val watchlist = repository.findByUserId(UserId(1))
        assertNotNull(watchlist)
        assertTrue(watchlist.contains(MovieId(100)))

    }

    @Test
    fun `watched movie is saved`() {
        service.addMovie(UserId(1), MovieId(100))
        service.markAsWatched(UserId(1), MovieId(100))

        val watchlist = repository.findByUserId(UserId(1))
        assertNotNull(watchlist)
        assertTrue(watchlist.isWatched(MovieId(100)))
    }

    @Test
    fun `separate with different UserId`() {
        service.addMovie(UserId(1), MovieId(100))

        val watchlist = repository.findByUserId(UserId(2))
        assertNull(watchlist)
    }

}