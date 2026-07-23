package com.adishakti.openmovie.data.repo

import com.adishakti.openmovie.data.remote.MovieService
import com.adishakti.openmovie.domain.model.Movie
import com.adishakti.openmovie.domain.model.MovieDetailResponse
import com.adishakti.openmovie.domain.repo.MovieRepo
import javax.inject.Inject


class MovieRepoImpl @Inject constructor(
    private val apiService: MovieService
) : MovieRepo {
    override suspend fun getMovieDetails(movieId: String): Result<MovieDetailResponse> {
        return try {
            val result = apiService.getMovieDetails(movieId)
            if(result.isSuccessful){
                Result.success(result.body()!!)
            }else{
                Result.failure(Exception("Something Went wrong"))
            }
        }catch (e : Exception){
            Result.failure(e)
        }
    }

    override suspend fun searchMovies(
        query: String,
        page: Int
    ): Result<List<Movie>> {
        return try {
            val result = apiService.getMovies(query,page)
            if(result.isSuccessful){
                Result.success(result.body()?.search?:emptyList())
            }else{
                Result.failure(Exception("Something Went wrong"))
            }
        }catch (e : Exception){
            Result.failure(e)
        }
    }


}