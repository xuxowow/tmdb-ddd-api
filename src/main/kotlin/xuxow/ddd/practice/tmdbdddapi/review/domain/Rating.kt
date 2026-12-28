package xuxow.ddd.practice.tmdbdddapi.review.domain

@JvmInline
value class Rating(val value: Int) {
    init {
        require(value in 1..5) { "rating must be between 1 and 5: $value" }
    }
}