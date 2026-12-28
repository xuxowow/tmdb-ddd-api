package xuxow.ddd.practice.tmdbdddapi.watchlist.application

import xuxow.ddd.practice.tmdbdddapi.watchlist.domain.MovieId

interface MovieTitleProvider {
    fun findTitle(movieId: MovieId): String?
}