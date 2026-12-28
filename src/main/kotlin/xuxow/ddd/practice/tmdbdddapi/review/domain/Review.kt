package xuxow.ddd.practice.tmdbdddapi.review.domain

const val REVIEW_COMMENT_MAX_LENGTH = 500

class Review(
    val userId: UserId,
    val movieId: MovieId,
    val rating: Rating,
    val comment: String
) {

    init {
        require(comment.isNotBlank()) {"comment must not be blank"}
        require(comment.length <= REVIEW_COMMENT_MAX_LENGTH) { "comment must be at most $REVIEW_COMMENT_MAX_LENGTH characters"}
    }


}