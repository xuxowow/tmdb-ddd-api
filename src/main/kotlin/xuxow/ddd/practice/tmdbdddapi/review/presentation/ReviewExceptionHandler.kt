package xuxow.ddd.practice.tmdbdddapi.review.presentation

import org.springframework.http.HttpStatus
import org.springframework.http.ProblemDetail
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import xuxow.ddd.practice.tmdbdddapi.review.domain.ReviewException

@RestControllerAdvice(assignableTypes = [ReviewController::class])
class ReviewExceptionHandler {
    @ExceptionHandler
    fun handle(e: ReviewException): ProblemDetail =
        ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.message ?: "review rule violated")

    @ExceptionHandler
    fun handle(e: IllegalArgumentException): ProblemDetail =
        ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, e.message ?: "invalid review")
}