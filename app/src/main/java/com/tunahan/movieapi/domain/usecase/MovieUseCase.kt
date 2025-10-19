package com.tunahan.movieapi.domain.usecase

import com.tunahan.movieapi.data.remote.dto.toMovie
import com.tunahan.movieapi.domain.model.Movie
import com.tunahan.movieapi.domain.repository.MovieRepository
import com.tunahan.movieapi.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class MovieUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    operator fun invoke(query: String): Flow<Resource<List<Movie>>> = flow {
        try {
            emit(Resource.Loading())
            val movies = repository.getMovie(query = query)
            if (movies.success) {
                emit(Resource.Success(data = movies.toMovie()))
            } else {
                emit(Resource.Error(message = "No movie found"))
            }
        } catch (e: Exception) {
            emit(Resource.Error(message = e.message.toString()))
        }
    }
}