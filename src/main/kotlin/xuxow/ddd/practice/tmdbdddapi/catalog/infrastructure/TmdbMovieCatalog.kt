package xuxow.ddd.practice.tmdbdddapi.catalog.infrastructure

import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Component
import org.springframework.web.client.HttpClientErrorException
import org.springframework.web.client.RestClient
import org.springframework.web.client.body
import xuxow.ddd.practice.tmdbdddapi.catalog.domain.Movie
import xuxow.ddd.practice.tmdbdddapi.catalog.domain.MovieCatalog
import xuxow.ddd.practice.tmdbdddapi.catalog.domain.MovieId

@Component
class TmdbMovieCatalog(
    builder: RestClient.Builder,
    @Value("\${tmdb.base-url}") baseUrl : String,
    @Value("\${tmdb.token}") token: String

): MovieCatalog {
    private val client = builder
        .baseUrl(baseUrl)
        .defaultHeaders { it.setBearerAuth(token) }
        .build()

    override fun findById(id: MovieId): Movie? =
        try {
            client.get()
                .uri("/movie/{id}?language=ko-KR", id.value)
                .retrieve()
                .body<TmdbMovieResponse>()
                ?.toMovie()
        } catch (e: HttpClientErrorException.NotFound) {
            null
        }
}