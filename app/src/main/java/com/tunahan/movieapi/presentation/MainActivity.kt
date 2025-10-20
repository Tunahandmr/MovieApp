package com.tunahan.movieapi.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.tunahan.movieapi.presentation.description.DescriptionScreen
import com.tunahan.movieapi.presentation.main.MainScreen
import com.tunahan.movieapi.presentation.ui.theme.MovieApiTheme
import com.tunahan.movieapi.util.NavRoute
import dagger.hilt.android.AndroidEntryPoint
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MovieApiTheme {
                AppNavigation()
            }
        }
    }

    @Composable
    private fun AppNavigation() {
        val navController = rememberNavController()
        NavHost(navController = navController, startDestination = NavRoute.MAIN.name) {
            composable(route = NavRoute.MAIN.name) {
                MainScreen(
                    navigationMainToDescription = { movieName, movieYear, movieType, moviePoster ->
                        val encodedPosterUrl =
                            URLEncoder.encode(moviePoster, StandardCharsets.UTF_8.toString())
                        navController.navigate("${NavRoute.DESCRIPTION.name}/${movieName}/${movieYear}/${movieType}/${encodedPosterUrl}") ///${movieName}/${movieYear}/${movieType}/${encodedPosterUrl}
                    })
            }
            composable(
                route = "${NavRoute.DESCRIPTION.name}/{movieName}/{movieYear}/{movieType}/{moviePoster}",
                arguments = listOf(
                    navArgument("movieName") { type = NavType.StringType },
                    navArgument("movieYear") { type = NavType.StringType },
                    navArgument("movieType") { type = NavType.StringType },
                    navArgument("moviePoster") { type = NavType.StringType }
                )) {
                val movieName = it.arguments?.getString("movieName") ?: ""
                val movieYear = it.arguments?.getString("movieYear") ?: ""
                val movieType = it.arguments?.getString("movieType") ?: ""
                val moviePoster = it.arguments?.getString("moviePoster") ?: ""

                DescriptionScreen(
                    movieName = movieName,
                    movieYear = movieYear,
                    movieType = movieType,
                    moviePoster = moviePoster,
                    popBackStack = { navController.popBackStack() }
                )
            }
        }
    }
}
