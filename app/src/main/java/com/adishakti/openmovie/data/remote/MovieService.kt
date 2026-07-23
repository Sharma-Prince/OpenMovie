package com.adishakti.openmovie.data.remote

import com.adishakti.openmovie.API_KEY
import com.adishakti.openmovie.domain.model.MovieDetailResponse
import com.adishakti.openmovie.domain.model.MoviesResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface MovieService{

    @GET("/")
    suspend fun getMovies(
        @Query("s") searchQuery: String,
        @Query("page") page: Int = 1,
        @Query("apikey") apiKey: String = API_KEY
    ): Response<MoviesResponse>

    @GET("/")
    suspend fun getMovieDetails(
        @Query("i") imdbId: String,
        @Query("apikey") apiKey: String = API_KEY
    ): Response<MovieDetailResponse>
}