package xuxow.ddd.practice.tmdbdddapi.review.presentation

data class WriteReviewRequest(
    val rating: Int,
    val comment: String
)