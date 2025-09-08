package com.example.pracitce002.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FabPosition
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pracitce002.R

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AccountScreen() {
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
                .fillMaxSize(),
//                .padding(20.dp),
            horizontalAlignment = Alignment.Start,
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(25.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .width(70.dp)
                        .height(70.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.profile),
                        contentDescription = "profile",
                        contentScale = ContentScale.Fit
                    )
                }

                Column(
                    modifier = Modifier
                        .padding(start = 25.dp)
                ) {
                    Row(
//                        verticalAlignment = Alignment.CenterVertically
                    ){
                        Text("Seam Chiminh",
                            fontWeight = FontWeight.W600,
                            fontSize = 20.sp,
                            modifier = Modifier.padding(bottom = 4.dp, end = 15.dp)
                        )

                        Icon(
                            painter = painterResource(id = R.drawable.note),
                            contentDescription = "edit",
                            tint = Color(0xFF53B176)
                        )
                    }
                    Text(
                        "Seamchiminh@gmail.com",
                        fontWeight = FontWeight.W400,
                        fontSize = 16.sp,
                        color = Color(0xFF7C7C7C)
                    )
                }
            }

            HorizontalDivider(
                modifier = Modifier
                    .fillMaxWidth(),
                thickness = 1.dp,
                color = Color(0xFFE2E2E2)
            )

            Row(
                modifier = Modifier
                    .padding(25.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                ){
                    Icon(
                        painter = painterResource(id = R.drawable.orders_icon),
                        contentDescription = "order",
                        modifier = Modifier.padding(end = 25.dp)
                    )

                    Text("Order", fontWeight = FontWeight.W600, fontSize = 18.sp)
                }

                Icon(
                    painter = painterResource(id = R.drawable.back_arrow__1_),
                    contentDescription = "arrow back"
                )

            }

            HorizontalDivider(
                modifier = Modifier
                    .fillMaxWidth(),
                thickness = 1.dp,
                color = Color(0xFFE2E2E2)
            )

            Row(
                modifier = Modifier
                    .padding(25.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                ){
                    Icon(
                        painter = painterResource(id = R.drawable.my_details_icon),
                        contentDescription = "Details",
                        modifier = Modifier.padding(end = 25.dp),
                    )

                    Text("My Details", fontWeight = FontWeight.W600, fontSize = 18.sp)
                }

                Icon(
                    painter = painterResource(id = R.drawable.back_arrow__1_),
                    contentDescription = "arrow back"
                )

            }

            HorizontalDivider(
                modifier = Modifier
                    .fillMaxWidth(),
                thickness = 1.dp,
                color = Color(0xFFE2E2E2)
            )


            Row(
                modifier = Modifier
                    .padding(25.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                ){
                    Icon(
                        painter = painterResource(id = R.drawable.delicery_address),
                        contentDescription = "Delivery",
                        modifier = Modifier.padding(end = 25.dp)
                    )

                    Text("Delivery Address", fontWeight = FontWeight.W600, fontSize = 18.sp)
                }

                Icon(
                    painter = painterResource(id = R.drawable.back_arrow__1_),
                    contentDescription = "arrow back"
                )

            }

            HorizontalDivider(
                modifier = Modifier
                    .fillMaxWidth(),
                thickness = 1.dp,
                color = Color(0xFFE2E2E2)
            )


            Row(
                modifier = Modifier
                    .padding(25.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                ){
                    Icon(
                        painter = painterResource(id = R.drawable.vector_icon),
                        contentDescription = "Payment Methods",
                        modifier = Modifier.padding(end = 25.dp)
                    )

                    Text("Payment Methods", fontWeight = FontWeight.W600, fontSize = 18.sp)
                }

                Icon(
                    painter = painterResource(id = R.drawable.back_arrow__1_),
                    contentDescription = "arrow back"
                )

            }

            HorizontalDivider(
                modifier = Modifier
                    .fillMaxWidth(),
                thickness = 1.dp,
                color = Color(0xFFE2E2E2)
            )

            Row(
                modifier = Modifier
                    .padding(25.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                ){
                    Icon(
                        painter = painterResource(id = R.drawable.promo_cord_icon),
                        contentDescription = "Promo Cord",
                        modifier = Modifier.padding(end = 25.dp)
                    )

                    Text("Promo Cord", fontWeight = FontWeight.W600, fontSize = 18.sp)
                }

                Icon(
                    painter = painterResource(id = R.drawable.back_arrow__1_),
                    contentDescription = "arrow back"
                )

            }

            HorizontalDivider(
                modifier = Modifier
                    .fillMaxWidth(),
                thickness = 1.dp,
                color = Color(0xFFE2E2E2)
            )

            Row(
                modifier = Modifier
                    .padding(25.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                ){
                    Icon(
                        painter = painterResource(id = R.drawable.bell_icon),
                        contentDescription = "Notifecations ",
                        modifier = Modifier.padding(end = 25.dp)
                    )

                    Text("Notifecations ", fontWeight = FontWeight.W600, fontSize = 18.sp)
                }

                Icon(
                    painter = painterResource(id = R.drawable.back_arrow__1_),
                    contentDescription = "arrow back"
                )

            }

            HorizontalDivider(
                modifier = Modifier
                    .fillMaxWidth(),
                thickness = 1.dp,
                color = Color(0xFFE2E2E2)
            )

            Row(
                modifier = Modifier
                    .padding(25.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                ){
                    Icon(
                        painter = painterResource(id = R.drawable.help_icon),
                        contentDescription = "Help",
                        modifier = Modifier.padding(end = 25.dp)
                    )

                    Text("Help", fontWeight = FontWeight.W600, fontSize = 18.sp)
                }

                Icon(
                    painter = painterResource(id = R.drawable.back_arrow__1_),
                    contentDescription = "arrow back"
                )

            }

            HorizontalDivider(
                modifier = Modifier
                    .fillMaxWidth(),
                thickness = 1.dp,
                color = Color(0xFFE2E2E2)
            )

            Row(
                modifier = Modifier
                    .padding(25.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                ){
                    Icon(
                        painter = painterResource(id = R.drawable.about_icon),
                        contentDescription = "About",
                        modifier = Modifier.padding(end = 25.dp)
                    )

                    Text("About", fontWeight = FontWeight.W600, fontSize = 18.sp)
                }

                Icon(
                    painter = painterResource(id = R.drawable.back_arrow__1_),
                    contentDescription = "arrow back"
                )

            }

            HorizontalDivider(
                modifier = Modifier
                    .fillMaxWidth(),
                thickness = 1.dp,
                color = Color(0xFFE2E2E2)
            )

        }
    }
}
