package xuxow.ddd.practice.tmdbdddapi.catalog.presentation

import xuxow.ddd.practice.tmdbdddapi.catalog.domain.Movie
import java.time.LocalDate

data class MovieResponse(val id: Long, val title: String, val overview: String, val releaseDate: LocalDate?) {
    companion object {
        fun from(movie: Movie) = MovieResponse(movie.id.value, movie.title, movie.overview, movie.releaseDate)
    }

}