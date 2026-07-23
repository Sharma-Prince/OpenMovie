package com.adishakti.openmovie.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.adishakti.openmovie.domain.model.Movie
import com.adishakti.openmovie.domain.model.MovieDetailResponse
import com.adishakti.openmovie.domain.repo.MovieRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class MovieViewmodel @Inject constructor(private val movieRepo: MovieRepo) : ViewModel() {

    private val _movies = MutableStateFlow<MovieUiState>(MovieUiState.Loading)
    val movies: StateFlow<MovieUiState> = _movies.asStateFlow()

    private val _moviesDetails = MutableStateFlow<MovieDetailUiState>(MovieDetailUiState.Loading)
    val moviesDetails: StateFlow<MovieDetailUiState> = _moviesDetails.asStateFlow()

    private val currentPage = 1


    fun getMovies(query: String) {
        viewModelScope.launch {
            val result = movieRepo.searchMovies(query = query, page = currentPage)
            result.onSuccess { movieList ->
                _movies.value = MovieUiState.Success(movieList)
            }
            result.onFailure { e ->
                _movies.value = MovieUiState.Error(e.message ?: "An unknown error occurred")
            }
        }
    }

    fun getMoviesDetail(movieId : String){
        viewModelScope.launch {
            val result = movieRepo.getMovieDetails(movieId)
            result.onSuccess { movieList ->
                _moviesDetails.value = MovieDetailUiState.Success(movieList)
            }
            result.onFailure { e ->
                _moviesDetails.value = MovieDetailUiState.Error(e.message ?: "An unknown error occurred")
            }
        }
    }
}

sealed interface MovieUiState {
    data object Loading : MovieUiState
    data class Error(val msg: String) : MovieUiState
    data class Success(val movieList: List<Movie>) : MovieUiState
}

sealed interface MovieDetailUiState {
    data object Loading : MovieDetailUiState
    data class Error(val msg: String) : MovieDetailUiState
    data class Success(val movieList: MovieDetailResponse) : MovieDetailUiState
}