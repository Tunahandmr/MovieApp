package com.tunahan.movieapi.presentation.main

import com.tunahan.movieapi.domain.model.Movie

data class MainState(
    val isLoading: Boolean = true,
    val movies: List<Movie> = emptyList(),
    val error: String = ""
)
