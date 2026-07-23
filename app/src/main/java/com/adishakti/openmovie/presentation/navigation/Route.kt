package com.adishakti.openmovie.presentation.navigation

import kotlinx.serialization.Serializable


@Serializable
data object HomeRoute

@Serializable
data class MovieDetailRoute(
    val movieId : String
)
