package xuxow.ddd.practice.tmdbdddapi.catalog.domain

import java.time.LocalDate

class Movie(val id: MovieId, val title: String, val overview: String, val releaseDate: LocalDate?)