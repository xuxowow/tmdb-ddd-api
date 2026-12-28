package xuxow.ddd.practice.tmdbdddapi.catalog.presentation

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException
import xuxow.ddd.practice.tmdbdddapi.catalog.domain.MovieCatalog
import xuxow.ddd.practice.tmdbdddapi.catalog.domain.MovieId

@RestController
@RequestMapping("/movies")
class CatalogController(private val movieCatalog: MovieCatalog) {

    @GetMapping("/{movieId}")
    @ResponseStatus(HttpStatus.OK)
    fun getCatalog(@PathVariable movieId: Long): MovieResponse  {
        val movie = movieCatalog.findById(MovieId(movieId)) ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)

        return MovieResponse.from(movie)

    }

}