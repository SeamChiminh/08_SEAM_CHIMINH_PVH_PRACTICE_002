package com.example.pracitce002.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FabPosition
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pracitce002.R
import com.example.pracitce002.ui.theme.components.FavoriteItemCard
import com.example.pracitce002.ui.theme.components.FavoriteItemData

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
@Preview(showBackground = true, showSystemUi = true)
fun FavoriteScreen() {
    val favoriteItemsState = remember { mutableStateOf(sampleFavoriteItems) }
    Scaffold(
        floatingActionButton = {
            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0XFF53B175),
                ),
                contentPadding = PaddingValues(
                    top = 28.dp,
                    bottom = 28.dp,
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 25.dp),
                shape = MaterialTheme.shapes.extraLarge

            ) {
                Text("Add All To Cart", fontSize = 22.sp)
            }
        },
        floatingActionButtonPosition = FabPosition.Center
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize(),
            contentPadding = PaddingValues(vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 15.dp, bottom = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text("Favorite", fontWeight = FontWeight.W600, fontSize = 20.sp)
                }
            }

            item {
                HorizontalDivider(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp),
                    thickness = 1.dp,
                    color = Color(0xFFE2E2E2)
                )
            }

            items(
                items = favoriteItemsState.value,
                key = { item -> item.id }
            ) { favoriteItemData ->

                FavoriteItemCard(
                    itemData = favoriteItemData,
                )

            }
        }

    }
}


val sampleFavoriteItems = listOf(
    FavoriteItemData("fav1", R.drawable.chilli, "Chilli Pepper", "Spicy Chilli", "1kg, Red", "$4.99"),
    FavoriteItemData("fav2", R.drawable.banana, "Banana Fruit", "Organic Banana", "Bunch, Yellow", "$1.89"),
    FavoriteItemData("fav3", R.drawable.apple, "Apple Fruit", "Crisp Apple", "500g, Green", "$3.50"),
    FavoriteItemData("fav4", R.drawable.coke, "Cola Drink", "Classic Coke", "330ml Can", "$1.50"),
    FavoriteItemData("fav5", R.drawable.coca, "Orange Fruit", "Sweet Orange", "1kg, Orange", "$2.99"),
    FavoriteItemData("fav6", R.drawable.pepsi, "Pepsi Drink", "Refreshing Pepsi", "330ml Can", "$1.50"),
    FavoriteItemData("fav6", R.drawable.spite, "Sprite Drink", "Refreshing Sprite", "330ml Can", "$1.50"),
)