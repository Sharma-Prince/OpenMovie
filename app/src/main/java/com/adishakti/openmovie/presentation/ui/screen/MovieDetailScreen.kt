package com.adishakti.openmovie.presentation.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.adishakti.openmovie.presentation.viewmodel.MovieDetailUiState
import com.adishakti.openmovie.presentation.viewmodel.MovieViewmodel


@Composable
fun MovieDetailScreen(movieId : String,viewmodel : MovieViewmodel) {
    val uiState by viewmodel.moviesDetails.collectAsState()

    LaunchedEffect(movieId) {
        viewmodel.getMoviesDetail(movieId)
    }
    when (val state = uiState) {
        is MovieDetailUiState.Error -> {

        }

        MovieDetailUiState.Loading -> {

        }

        is MovieDetailUiState.Success -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = state.movieList.title,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "${state.movieList.year} • ${state.movieList.genre}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                HorizontalDivider()


                Text(
                    text = "Plot",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = state.movieList.plot,
                    style = MaterialTheme.typography.bodyMedium,
                    lineHeight = 22.sp
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "IMDb Rating: ",
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "⭐ ${state.movieList.imdbRating}"
                    )
                }
            }
        }

    }
}