package com.example.pracitce002.screens

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.ui.draw.drawBehind
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults.cardColors
import androidx.compose.material3.CardDefaults.cardElevation
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pracitce002.R
import com.example.pracitce002.ui.theme.components.CartItem
import com.example.pracitce002.ui.theme.components.MyCardCom

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MyCartScreen() {
    val cartItemsState = remember { mutableStateOf(sampleCartItems) }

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
                Text("Go to Checkout", fontSize = 22.sp)
            }
        },
        floatingActionButtonPosition = FabPosition.Center,
        bottomBar = {
            BottomAppBar(
                containerColor = Color.White,
                contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(
                        RoundedCornerShape(
                            topStart = 20.dp,
                            topEnd = 20.dp,
                        )
                    ),
                tonalElevation = 26.dp

            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 0.dp),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        IconButton(
                            onClick = {},
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.store_1),
                                contentDescription = "Shop",
                                modifier = Modifier.size(30.dp),
                                tint = Color(0xFF53B176)
                            )
                        }

                        Text("Shop", color = Color(0xFF53B176))
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        IconButton(onClick = { }) {
                            Icon(
                                painter = painterResource(id = R.drawable.group_3),
                                contentDescription = "Explore",
                                modifier = Modifier.size(30.dp),
                            )

                        }
                        Text("Explore")
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        IconButton(onClick = {}) {
                            Icon(
                                painter = painterResource(id = R.drawable.cart),
                                contentDescription = "Cart",
                                modifier = Modifier.size(30.dp),
                            )

                        }
                        Text("Cart")
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        IconButton(onClick = {}) {
                            Icon(
                                painter = painterResource(id = R.drawable.favorite),
                                contentDescription = "Cart",
                                modifier = Modifier.size(30.dp),
                            )

                        }
                        Text("Favorite")
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        IconButton(onClick = {}) {
                            Icon(
                                painter = painterResource(id = R.drawable.acc),
                                contentDescription = "Cart",
                                modifier = Modifier.size(30.dp),
                            )

                        }
                        Text("Account")
                    }
                }
            }
        }
    ) {
        Column(
            modifier = Modifier
                .padding(it)
                .fillMaxWidth(),
//                .verticalScroll(screenScrollState),
            horizontalAlignment = Alignment.CenterHorizontally,
//            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 15.dp, bottom = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text("My Cart", fontWeight = FontWeight.W600, fontSize = 20.sp)
            }

            HorizontalDivider(
                modifier = Modifier
                    .fillMaxWidth(),
                thickness = 1.dp,
                color = Color(0xFFE2E2E2)
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(
                    items = cartItemsState.value,
                    key = { item -> item.id }
                ) { cartItem ->
                    MyCardCom(
                        item = cartItem,
                        onRemoveClick = { Log.d("MyCartScreen", "Remove ${cartItem.title}") },
                        onIncreaseQuantity = { Log.d("MyCartScreen", "Increase ${cartItem.title}") },
                        onDecreaseQuantity = { Log.d("MyCartScreen", "Decrease ${cartItem.title}") }
                    )
                }
            }

        }

    }
}


val sampleCartItems = listOf(
    CartItem(
        "1",
        R.drawable.vegetable,
        "Fresh Apple",
        "Organic Apple",
        "$1.20",
        "Sweet and juicy",
        1
    ),
    CartItem("2", R.drawable.banana, "Ripe Banana", "Organic Banana", "$0.59", "Rich in potassium", 2),
    CartItem("3", R.drawable.chilli, "Spicy Chilli", "Red Chilli", "$2.99", "Adds heat to dishes", 1),
    CartItem("4", R.drawable.khayey, "khayey", "khayey", "$1.20", "Sweet and juicy"),
    CartItem("5", R.drawable.coke, "Coca-Cola", "Coca-Cola", "$1.20", "Sweet and juicy")
)

