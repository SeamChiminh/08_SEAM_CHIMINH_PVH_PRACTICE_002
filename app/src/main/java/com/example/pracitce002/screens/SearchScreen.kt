package com.example.pracitce002.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pracitce002.R
import com.example.pracitce002.ui.theme.components.BeverageCard

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SearchScreen(){
    val screenScrollState = rememberScrollState()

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
    ){
        Column(
            modifier = Modifier
                .padding(it)
                .fillMaxSize()
                .padding(15.dp)
                .verticalScroll(screenScrollState),
            horizontalAlignment = Alignment.CenterHorizontally,
//            verticalArrangement = Arrangement.SpaceBetween
        ){
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp),
//                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                var input by remember { mutableStateOf("") }
                TextField(
                    value = input,
                    onValueChange = { input = it },
                    modifier = Modifier
//                        .fillMaxWidth()
                        .width(317.dp)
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
                    },
                    trailingIcon = {
                        Icon(
                            imageVector = Icons.Filled.Clear,
                            contentDescription = "Search"
                        )
                    }

                )
                IconButton(
                    onClick = {}
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.filter),
//                        imageVector = Icons.Filled.FilterList,
                        contentDescription = "back"
                    )
                }
            }

            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 15.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ){
                    BeverageCard(
                        imageRes = R.drawable.coke,
                        contentDescription = "Fresh Apple",
                        title = "Organic Apple",
                        price = "$1.2",
                        des = "sdfsdf"
                    )

                    BeverageCard(
                        imageRes = R.drawable.coke,
                        contentDescription = "Fresh Apple",
                        title = "Organic Apple",
                        price = "$1.2",
                        des = "sdfsdf"
                    )
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 15.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ){
                    BeverageCard(
                        imageRes = R.drawable.coke,
                        contentDescription = "Fresh Apple",
                        title = "Organic Apple",
                        price = "$1.2",
                        des = "sdfsdf"
                    )

                    BeverageCard(
                        imageRes = R.drawable.coke,
                        contentDescription = "Fresh Apple",
                        title = "Organic Apple",
                        price = "$1.2",
                        des = "sdfsdf"
                    )
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 15.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ){
                    BeverageCard(
                        imageRes = R.drawable.coke,
                        contentDescription = "Fresh Apple",
                        title = "Organic Apple",
                        price = "$1.2",
                        des = "sdfsdf"
                    )

                    BeverageCard(
                        imageRes = R.drawable.coke,
                        contentDescription = "Fresh Apple",
                        title = "Organic Apple",
                        price = "$1.2",
                        des = "sdfsdf"
                    )
                }
            }
        }
    }
}