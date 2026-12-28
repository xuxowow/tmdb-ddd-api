package xuxow.ddd.practice.tmdbdddapi.watchlist.presentation

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import xuxow.ddd.practice.tmdbdddapi.watchlist.application.WatchlistService
import xuxow.ddd.practice.tmdbdddapi.watchlist.domain.MovieId
import xuxow.ddd.practice.tmdbdddapi.watchlist.domain.UserId

@RestController
@RequestMapping("/users/{userId}/watchlist")
class WatchlistController(private val service: WatchlistService) {
    @PostMapping("/movies/{movieId}")
    @ResponseStatus(HttpStatus.CREATED)
    fun addMovie(@PathVariable userId: Long, @PathVariable movieId: Long) {
        service.addMovie(UserId(userId), MovieId(movieId))
    }

    @PostMapping("/movies/{movieId}/watched")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun markAsWatched(@PathVariable userId: Long, @PathVariable movieId: Long) {
        service.markAsWatched(UserId(userId), MovieId(movieId))
    }

    @GetMapping
    fun getWatchlist(@PathVariable userId: Long): WatchlistResponse {
        val watchlist = service.getWatchlist((UserId(userId)))
        val title = service.getTitle((watchlist))

        return WatchlistResponse.from(watchlist, title)
    }

}