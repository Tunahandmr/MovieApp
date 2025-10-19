package com.tunahan.movieapi.presentation.main.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage

@Composable
fun MainItem(
    modifier: Modifier = Modifier,
    imageUrl: String,
    title: String,
    type: String,
    year: String
) {
    Row(modifier = modifier.fillMaxWidth()) {
        AsyncImage(
            modifier = Modifier.size(
                80.dp
            ),
            model = imageUrl,
            contentDescription = null
        )

        Column {
            Text(
                text = title,
                fontSize = 20.sp
            )
            Text(
                text = type,
                fontSize = 16.sp,
                fontStyle = FontStyle.Italic
            )
        }
        Text(
            text = year,
            fontSize = 20.sp,
            fontStyle = FontStyle.Normal,
            fontWeight = FontWeight.Bold
        )
    }
}