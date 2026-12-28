package xuxow.ddd.practice.tmdbdddapi.watchlist.infrastructure

import org.springframework.stereotype.Component
import xuxow.ddd.practice.tmdbdddapi.catalog.domain.MovieId as CatalogMovieId
import xuxow.ddd.practice.tmdbdddapi.catalog.domain.MovieCatalog
import xuxow.ddd.practice.tmdbdddapi.watchlist.application.MovieTitleProvider
import xuxow.ddd.practice.tmdbdddapi.watchlist.domain.MovieId

@Component
class CatalogMovieTitleProvider(private val movieCatalog: MovieCatalog): MovieTitleProvider {
    override fun findTitle(movieId: MovieId): String? = movieCatalog.findById(CatalogMovieId(movieId.value))?.title
}