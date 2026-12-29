package xuxow.ddd.practice.tmdbdddapi.review.presentation

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import xuxow.ddd.practice.tmdbdddapi.review.application.ReviewService
import xuxow.ddd.practice.tmdbdddapi.review.domain.MovieId
import xuxow.ddd.practice.tmdbdddapi.review.domain.Rating
import xuxow.ddd.practice.tmdbdddapi.review.domain.UserId

@RestController
@RequestMapping("/users/{userId}/reviews")
class ReviewController(
    private val service: ReviewService,
) {
    @PostMapping("/movies/{movieId}")
    @ResponseStatus(HttpStatus.CREATED)
    fun writeReview(
        @PathVariable userId: Long,
        @PathVariable movieId: Long,
        @RequestBody request: WriteReviewRequest,
        ) {
        service.writeReview(UserId(userId), MovieId(movieId), Rating(request.rating), request.comment)
    }

}