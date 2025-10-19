package com.tunahan.movieapi.data.repository

import com.tunahan.movieapi.data.remote.MovieAPI
import com.tunahan.movieapi.data.remote.dto.MovieDto
import com.tunahan.movieapi.domain.repository.MovieRepository
import javax.inject.Inject

class MovieRepositoryImpl @Inject constructor(
    private val movieApi: MovieAPI
) : MovieRepository {
    override suspend fun getMovie(query: String): MovieDto = movieApi.getMovie(query = query)
}