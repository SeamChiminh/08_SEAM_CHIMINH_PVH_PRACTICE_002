package com.example.pracitce002.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pracitce002.R
import com.example.pracitce002.ui.theme.components.BeverageCard

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun BeverageScreen(){
    val screenScrollState = rememberScrollState()

    Scaffold(
        containerColor = Color.White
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
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(
                    onClick = {}
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.back_arrow),
                        contentDescription = "back"
                    )
                }

                Text("Beverages", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                IconButton(
                    onClick = {}
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.filter),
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