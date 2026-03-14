package com.android.whatsapp.presentation.callscreen

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.whatsapp.R

@Composable
fun FavouriteSection() {

    val sampleFavourites = listOf(
        FavouriteContact(R.drawable.mrbeast, "Mr Beast"),
        FavouriteContact(R.drawable.tripti_dimri, "Tripti Dimri"),
        FavouriteContact(R.drawable.hrithik_roshan, "Hrithik Roshan"),
        FavouriteContact(R.drawable.ajay_devgn, "Ajay Devgn"),
        FavouriteContact(R.drawable.salman_khan, "Salman Khan")
    )

    Column(
        modifier = Modifier.padding(start = 16.dp, bottom = 8.dp)
    ) {

        Text(
            text = "Favorites",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
        ) {

            sampleFavourites.forEach {
                FavouriteScreen(it)
            }

        }
    }
}