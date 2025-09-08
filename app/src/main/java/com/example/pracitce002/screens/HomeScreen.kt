package com.example.pracitce002.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.R
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.sp
import com.example.pracitce002.R
import com.example.pracitce002.ui.theme.components.Groceries
import com.example.pracitce002.ui.theme.components.ProductCard

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
@Preview(showBackground = true, showSystemUi = true)
fun HomeScreen() {

    val screenScrollState = rememberScrollState()
    val horizontalRowScrollState = rememberScrollState()
    val scrollState = rememberScrollState()
    val scrollState1 = rememberScrollState()
    val scrollState2 = rememberScrollState()
    val scrollState3 = rememberScrollState()

    Scaffold(
        containerColor = Color.White,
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

                    Column (
                        horizontalAlignment = Alignment.CenterHorizontally
                    ){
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

                    Column (
                        horizontalAlignment = Alignment.CenterHorizontally
                    ){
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
                .fillMaxSize()
                .verticalScroll(screenScrollState)
                .padding(horizontal = 15.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.padding(
                    bottom = 5.dp
                )
            ) {
                Image(
                    painter = painterResource(id = R.drawable.group),
                    contentDescription = "Landing Image",
                    modifier = Modifier
                        .size(30.dp)

                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.padding(
                    bottom = 15.dp
                )
            ) {
                Icon(
                    imageVector = Icons.Filled.LocationOn,
                    contentDescription = "Location",
                    modifier = Modifier.padding()
                )

                Text("Dhaka, Banassre")
            }

            var input by remember { mutableStateOf("") }
            TextField(
                value = input,
                onValueChange = { input = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 15.dp),
                placeholder = { Text("Search store") },
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent
                ),
                shape = RoundedCornerShape(
                    topStart = 16.dp,
                    topEnd = 16.dp,
                    bottomEnd = 16.dp,
                    bottomStart = 16.dp
                ),
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = "Search"
                    )
                }
            )

            Box(
                Modifier
                    .fillMaxWidth()
                    .padding(bottom = 15.dp)
//                    .height(130.dp)
//                    .background(Color.Magenta)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.banner),
                    contentDescription = "Background Banner",
                    modifier = Modifier.fillMaxWidth(),
                    contentScale = ContentScale.Crop
                )
            }

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 15.dp, top = 15.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Exclusive Offer", fontSize = 20.sp)
                Text("See All", color = Color(0xFF53B176))
            }

            Row(
                modifier = Modifier
                    .horizontalScroll(horizontalRowScrollState),
                horizontalArrangement = Arrangement.spacedBy(16.dp)

            ) {
                ProductCard(
                    imageRes = R.drawable.apple,
                    contentDescription = "Fresh Apple",
                    title = "Organic Apple",
                    price = "$1.99",
                    des = "7pcs, Priceg"
                )

                ProductCard(
                    imageRes = R.drawable.banana,
                    contentDescription = "Organic Banana",
                    title = "Organic Banana",
                    price = "$1.99",
                    des = "1pcs, Priceg"
                )
                ProductCard(
                    imageRes = R.drawable.chilli,
                    contentDescription = "Fresh Apple",
                    title = "Organic chilli",
                    price = "$1.99",
                    des = "7pcs, Priceg"
                )

            }

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 15.dp, top = 15.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Best selling", fontSize = 20.sp)
                Text("See All", color = Color(0xFF53B176))
            }

            Row(
                modifier = Modifier
                    .horizontalScroll(scrollState2),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                ProductCard(
                    imageRes = R.drawable.chilli,
                    contentDescription = "Fresh chilli",
                    title = "Organic chilli",
                    price = "$1.99",
                    des = "7pcs, Priceg"
                )

                ProductCard(
                    imageRes = R.drawable.khayey,
                    contentDescription = "Fresh khayey",
                    title = "Organic Apple",
                    price = "$1.99",
                    des = "7pcs, Priceg"
                )
                ProductCard(
                    imageRes = R.drawable.banana,
                    contentDescription = "Fresh Banana",
                    title = "Organic Banana",
                    price = "$1.99",
                    des = "7pcs, Priceg"
                )

            }

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(scrollState)
                    .padding(bottom = 15.dp, top = 15.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Groceries", fontSize = 20.sp)
                Text("See All", color = Color(0xFF53B176))
            }

            Row(
                modifier = Modifier
                    .horizontalScroll(scrollState1)
                    .padding(bottom = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Groceries(
                    imageRes = R.drawable.pulses,
                    contentDescription = "Pulses",
                    title = "Pulses"
                )

                Groceries(
                    imageRes = R.drawable.rice,
                    contentDescription = "Rice",
                    title = "Rice"
                )
            }

            Row(
                modifier = Modifier
                    .horizontalScroll(scrollState3),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                ProductCard(
                    imageRes = R.drawable.stake,
                    contentDescription = "Beef Bone",
                    title = "Beef Bone",
                    price = "$4.99",
                    des = "1kg, Priceg"
                )

                ProductCard(
                    imageRes = R.drawable.chicken,
                    contentDescription = "Broiler Chicken",
                    title = "Broiler Chicken",
                    price = "$5.99",
                    des = "7pcs, Priceg"
                )
                ProductCard(
                    imageRes = R.drawable.apple,
                    contentDescription = "Fresh Apple",
                    title = "Organic Apple",
                    price = "$1.99",
                    des = "7pcs, Priceg"
                )

            }

        }


    }
}