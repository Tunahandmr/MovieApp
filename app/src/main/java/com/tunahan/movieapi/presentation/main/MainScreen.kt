package com.tunahan.movieapi.presentation.main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tunahan.movieapi.domain.model.Movie
import com.tunahan.movieapi.presentation.main.components.MainItem
import com.tunahan.movieapi.presentation.ui.theme.MovieApiTheme

@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    mainViewModel: MainViewModel = hiltViewModel()
) {
    val state = mainViewModel.state.collectAsStateWithLifecycle().value
    MainContent(
        state = state,
        onSearch = { searchParam -> mainViewModel.loadMovies(searchParam) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainContent(
    modifier: Modifier = Modifier,
    state: MainState,
    onSearch: (String) -> Unit = {}
) {
    var query by remember { mutableStateOf("") }
    var active by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        onSearch("inception")
    }

    Column(modifier = modifier.fillMaxSize()) {
        SearchBar(
            query = query,
            onQueryChange = { query = it },
            onSearch = {
//                onSearch(query) // arama fonksiyonunu çağır
                active = false
            },
            active = active,
            onActiveChange = { active = it },
            placeholder = { Text("Film ismi aratın") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(text = query)
        }

        when {
            state.isLoading == true -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            state.error.isNotEmpty() -> {
                Box(modifier = Modifier.fillMaxSize()) {
                    Text(
                        text = state.error,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }

            state.movies.isNotEmpty() -> {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(state.movies) { movie ->
                        MainItem(
                            imageUrl = movie.poster,
                            title = movie.title,
                            type = movie.type,
                            year = movie.year
                        )
                    }
                }
            }
        }
    }
}


@Preview
@Composable
private fun MainScreenPreview() {
    MovieApiTheme {
        MainContent(
            state = MainState(
                isLoading = false,
                error = "",
                movies = listOf(
                    Movie(
                        poster = "poster",
                        title = "title",
                        type = "type",
                        year = "year"
                    ),
                    Movie(
                        poster = "poster2",
                        title = "title2",
                        type = "type2",
                        year = "year2"
                    )
                )
            ),
            onSearch = {}
        )
    }
}