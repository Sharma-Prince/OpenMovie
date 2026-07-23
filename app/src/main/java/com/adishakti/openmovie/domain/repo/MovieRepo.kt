package com.adishakti.openmovie.domain.repo

import com.adishakti.openmovie.domain.model.Movie
import com.adishakti.openmovie.domain.model.MovieDetailResponse

interface MovieRepo{

    suspend fun getMovieDetails(movieId: String): Result<MovieDetailResponse>

    suspend fun searchMovies(query: String,page : Int): Result<List<Movie>>
}