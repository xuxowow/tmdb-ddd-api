package xuxow.ddd.practice.tmdbdddapi.catalog.domain

interface MovieCatalog {
    fun findById(id: MovieId): Movie?
}