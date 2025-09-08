package com.example.pracitce002.ui.theme.components
import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.pracitce002.navigation.Screen


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun NavBottom(navController: NavController) {

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    var currentRoute = navBackStackEntry?.destination?.route

    val navTabs= listOf(
        remember { mutableStateOf(Screen.Home.route) },
        remember { mutableStateOf(Screen.Explore.route) },
        remember { mutableStateOf(Screen.Cart.route) },
        remember { mutableStateOf(Screen.Favorite.route) },
        remember { mutableStateOf(Screen.Account.route) },
    )

}


































//val bottomBarItems = listOf(
//    BottomNavigation(
//        label = "Shop",
//        icon = Icons.Rounded.StoreMallDirectory
//    ),
//    BottomNavigation(
//        label = "Explore",
//        icon = Icons.Rounded.Search
//    ),
//    BottomNavigation(
//        label = "Cart",
//        icon = Icons.Rounded.ShoppingCart
//    ),
//    BottomNavigation(
//        label = "Favorite",
//        icon = Icons.Rounded.FavoriteBorder
//    ),
//    BottomNavigation(
//        label = "Account",
//        icon = Icons.Rounded.PersonOutline
//    )
