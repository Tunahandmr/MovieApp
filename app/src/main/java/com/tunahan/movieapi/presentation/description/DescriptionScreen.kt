package com.tunahan.movieapi.presentation.description

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.tunahan.movieapi.R

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun DescriptionScreen(
    modifier: Modifier = Modifier,
    movieName: String,
    movieYear: String,
    movieType: String,
    moviePoster: String,
    popBackStack: () -> Unit
) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Dizi Detayları") },
                navigationIcon = {
                    IconButton(onClick = { popBackStack.invoke() }) {
                        Icon(
                            painter = painterResource(R.drawable.arrow_back),
                            contentDescription = null
                        )
                    }
                }
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            AsyncImage(
                modifier = Modifier
                    .fillMaxWidth(),
                model = moviePoster,
                contentDescription = null
            )

            Text(
                text = movieName,
                fontSize = 30.sp,
                fontWeight = FontWeight.W700
            )

            Text(
                text = movieType,
                fontSize = 25.sp,
                fontWeight = FontWeight.W600
            )

            Text(
                text = movieYear,
                fontSize = 10.sp,
                fontWeight = FontWeight.W500
            )
        }
    }

}