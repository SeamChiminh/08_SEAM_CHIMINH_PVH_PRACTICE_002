package com.example.pracitce002.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.saveable.autoSaver
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pracitce002.R

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ProductDetailScreen() {
    val screenScrollState = rememberScrollState()
    Scaffold(
    ) {
        Column(
            modifier = Modifier
                .padding(it)
                .fillMaxSize()
//                .padding(15.dp)
                .verticalScroll(screenScrollState),
            horizontalAlignment = Alignment.CenterHorizontally,
//            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(350.dp)
                    .clip(RoundedCornerShape(bottomEnd = 25.dp, bottomStart = 25.dp))
                    .background(Color(0xFFF2F3F2)),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(
                        onClick = {}) {
                        Icon(
                            painter = painterResource(id = R.drawable.back_arrow),
                            contentDescription = "back"
                        )
                    }

                    IconButton(
                        onClick = {}) {
                        Icon(
                            painter = painterResource(id = R.drawable.icon_share),
                            contentDescription = "share icon"
                        )
                    }
                }
                Image(
                    painter = painterResource(id = R.drawable.coke),
                    contentDescription = "Fresh Apple",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(50.dp),
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text("Title", fontWeight = FontWeight.W400, fontSize = 24.sp)
                    IconButton(
                        onClick = {}) {
                        Icon(
                            imageVector = Icons.Default.FavoriteBorder,
                            contentDescription = "favorite"
                        )
                    }
                }

                Column(
                    modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.Start
                ) {
                    Text(
                        "1kg, Price",
                        fontWeight = FontWeight.W600,
                        fontSize = 16.sp,
                        color = Color(0XFF7C7C7C)
                    )
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 15.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row {
                        IconButton(
                            onClick = {}

                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.icon_sub),
                                contentDescription = "sub"
                            )
                        }

                        Box(
                            modifier = Modifier
                                .height(50.dp)
                                .width(50.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .border(2.dp, Color(0xFFE2E2E2), RoundedCornerShape(20.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("1", fontSize = 18.sp, fontWeight = FontWeight.W600)
                        }

                        IconButton(
                            onClick = {}) {
                            Icon(
                                painter = painterResource(id = R.drawable.icon_plus),
                                contentDescription = "plus",
                                tint = Color(0xFF53B176)
                            )
                        }
                    }

                    Text("$4.99", fontSize = 24.sp, fontWeight = FontWeight.W600)
                }

                HorizontalDivider(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 5.dp),
                    thickness = 1.dp,
                    color = Color(0xFFE2E2E2)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Product Detail", fontSize = 18.sp, fontWeight = FontWeight.W600)
                    IconButton(
                        onClick = {}
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.arrow_down),
                            contentDescription = "arrow down"
                        )
                    }
                }

                Column {
                    Text("Apples are nutritious. Apples may be good for weight loss. apples may be good for your heart. As part of a healtful and varied diet.",
                            color = Color(0xFF7C7C7C), fontSize = 13.sp
                        )
                }

                HorizontalDivider(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 15.dp),
                    thickness = 1.dp,
                    color = Color(0xFFE2E2E2)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Nutritions", fontSize = 18.sp, fontWeight = FontWeight.W600)

                    Box(
                        modifier = Modifier
                            .width(50.dp)
                            .height(30.dp)
                            .background(Color(0xFFEBEBEB), RoundedCornerShape(8.dp)),
                        contentAlignment = Alignment.Center
                    ){
                        Text("100gr")
                    }
                }

                HorizontalDivider(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 15.dp),
                    thickness = 1.dp,
                    color = Color(0xFFE2E2E2)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Review", fontSize = 18.sp, fontWeight = FontWeight.W600)

                    Row(
                        verticalAlignment = Alignment.CenterVertically
//                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ){
                        repeat(5) {
                            Icon(
                                Icons.Filled.Star,
                                contentDescription = "star",
                                tint = Color(0xFFFF9800)
                            )
                        }
                    }
                }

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
                        .padding(vertical = 25.dp),
                    shape = MaterialTheme.shapes.extraLarge

                ) {
                    Text("Add To Basket", fontSize = 22.sp)
                }
            }
        }


    }
}