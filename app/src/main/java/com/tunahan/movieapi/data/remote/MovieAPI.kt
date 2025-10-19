package com.tunahan.movieapi.data.remote

import com.tunahan.movieapi.data.remote.dto.MovieDto
import com.tunahan.movieapi.util.Constants.API_TOKEN
import com.tunahan.movieapi.util.Constants.CONTENT_TYPE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface MovieAPI {
    @GET("imdb/imdbSearchByName")
    suspend fun getMovie(
        @Header("content-type") contentType: String = CONTENT_TYPE,
        @Header("authorization") key: String = API_TOKEN,
        @Query("query") query: String
    ): MovieDto
}