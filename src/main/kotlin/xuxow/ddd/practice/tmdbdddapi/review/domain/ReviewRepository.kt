package xuxow.ddd.practice.tmdbdddapi.review.domain

interface ReviewRepository {
    fun find(userId: UserId, movieId: MovieId): Review?
    fun save( review: Review)
}