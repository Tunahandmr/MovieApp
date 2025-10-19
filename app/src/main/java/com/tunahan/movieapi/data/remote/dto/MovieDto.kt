package com.tunahan.movieapi.data.remote.dto

import com.tunahan.movieapi.domain.model.Movie

data class MovieDto(
    val result: List<Result>,
    val success: Boolean
)

fun MovieDto.toMovie(): List<Movie> =
    this.result.map {
        Movie(
            poster = it.poster,
            title = it.title,
            type = it.type,
            year = it.year
        )
    }
