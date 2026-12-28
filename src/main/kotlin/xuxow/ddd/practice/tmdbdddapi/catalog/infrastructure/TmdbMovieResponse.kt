package xuxow.ddd.practice.tmdbdddapi.catalog.infrastructure

import com.fasterxml.jackson.annotation.JsonProperty
import xuxow.ddd.practice.tmdbdddapi.catalog.domain.Movie
import xuxow.ddd.practice.tmdbdddapi.catalog.domain.MovieId
import java.time.LocalDate

data class TmdbMovieResponse(
    val id: Long,
    val title: String,
    val overview: String?,
    @JsonProperty("release_date") val releaseDate: String?,
) {
    fun toMovie() = Movie(
        id = MovieId(id),
        title = title,
        overview = overview ?: "",
        releaseDate = releaseDate?.takeIf { it.isNotBlank() }?.let { LocalDate.parse(it) }
    )
}