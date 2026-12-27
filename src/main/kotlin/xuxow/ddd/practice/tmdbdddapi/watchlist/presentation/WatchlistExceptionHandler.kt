package xuxow.ddd.practice.tmdbdddapi.watchlist.presentation

import org.springframework.http.HttpStatus
import org.springframework.http.ProblemDetail
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import xuxow.ddd.practice.tmdbdddapi.watchlist.domain.WatchlistException

@RestControllerAdvice
class WatchlistExceptionHandler {
    @ExceptionHandler
    fun handle(e: WatchlistException): ProblemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.message ?: "watchlist rule violated")
}