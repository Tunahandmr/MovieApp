package com.tunahan.movieapi.domain.repository

import com.tunahan.movieapi.data.remote.dto.MovieDto

interface MovieRepository {
    suspend fun getMovie(query: String) : MovieDto
}