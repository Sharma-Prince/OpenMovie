package com.adishakti.openmovie.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navigation
import androidx.navigation.toRoute
import com.adishakti.openmovie.presentation.navigation.HomeRoute
import com.adishakti.openmovie.presentation.navigation.MovieDetailRoute
import com.adishakti.openmovie.presentation.ui.screen.MovieDetailScreen
import com.adishakti.openmovie.presentation.ui.screen.MovieListScreen
import com.adishakti.openmovie.presentation.ui.theme.OpenMovieTheme
import com.adishakti.openmovie.presentation.viewmodel.MovieUiState
import com.adishakti.openmovie.presentation.viewmodel.MovieViewmodel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.serialization.Serializable


/**
 *
 * kunal.sen@swiggy.in
 * kunal261993@gmail.com
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val viewmodel : MovieViewmodel by viewModels()
        enableEdgeToEdge()
        setContent {
            val navHostController = rememberNavController()
            OpenMovieTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navHostController,
                        startDestination = HomeRoute,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable<HomeRoute> {
                            MovieListScreen(viewmodel = viewmodel, navController = navHostController)
                        }
                        composable<MovieDetailRoute>(){ backstack ->
                            val movieId = backstack.toRoute<MovieDetailRoute>()
                            MovieDetailScreen(movieId = movieId.movieId,viewmodel = viewmodel)
                        }
                    }
                }
            }
        }
    }
}


