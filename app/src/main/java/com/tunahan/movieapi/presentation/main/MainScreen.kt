package com.tunahan.movieapi.presentation.main

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tunahan.movieapi.domain.model.Movie
import com.tunahan.movieapi.presentation.main.components.MainItem
import com.tunahan.movieapi.presentation.ui.theme.MovieApiTheme

@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    navigationMainToDescription: (String, String, String, String) -> Unit,
    mainViewModel: MainViewModel = hiltViewModel()
) {
    val state = mainViewModel.state.collectAsStateWithLifecycle().value
    MainContent(
        modifier = modifier,
        state = state,
        navigationMainToDescription = {m1, m2, m3, m4 -> navigationMainToDescription(m1, m2, m3, m4)} ,
        onSearch = { searchParam -> mainViewModel.loadMovies(searchParam) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainContent(
    modifier: Modifier = Modifier,
    state: MainState,
    navigationMainToDescription: (String, String, String, String) -> Unit,
    onSearch: (String) -> Unit = {}
) {
    var query by remember { mutableStateOf(TextFieldState()) }
    var active by remember { mutableStateOf(false) }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SearchBar(
            modifier = Modifier.clickable {
                active = true
            },
            inputField = {
                SearchBarDefaults.InputField(
                    query = query.text.toString(),
                    onQueryChange = {
                        query.edit { replace(0, length, it) }
                        onSearch(it)
                    },
                    onSearch = {
                        onSearch(query.text.toString())
                        active = false
                    },
                    expanded = active,
                    onExpandedChange = { active = it },
                    placeholder = { Text("Film ismi aratın") }
                )
            },
            expanded = active,
            onExpandedChange = { active = it },
        ) {
            if (state.movies.isNotEmpty())
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(state.movies) { movie ->
                        MainItem(
                            modifier = Modifier.clickable {
                                navigationMainToDescription.invoke(
                                    movie.title,
                                    movie.year,
                                    movie.type,
                                    movie.poster
                                )
                            },
                            imageUrl = movie.poster,
                            title = movie.title,
                            type = movie.type,
                            year = movie.year
                        )
                    }
                }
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
                            modifier = Modifier.clickable {
                                navigationMainToDescription.invoke(
                                    movie.title,
                                    movie.year,
                                    movie.type,
                                    movie.poster
                                )
                            },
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
            navigationMainToDescription = { _, _, _, _ -> },
            onSearch = {}
        )
    }
}