package com.tunahan.movieapi.di

import com.tunahan.movieapi.data.remote.MovieAPI
import com.tunahan.movieapi.data.repository.MovieRepositoryImpl
import com.tunahan.movieapi.domain.repository.MovieRepository
import com.tunahan.movieapi.util.Constants.BASE_URL
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object MovieModule {
    @Provides
    @Singleton
    fun provideMovieApi(): MovieAPI {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(MovieAPI::class.java)
    }

    @Provides
    @Singleton
    fun provideMovieRepository(movieAPI: MovieAPI) : MovieRepository {
        return MovieRepositoryImpl(movieApi = movieAPI)
    }
}