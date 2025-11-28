package com.example.myapplication.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.myapplication.shop.CartScreen
import com.example.myapplication.shop.FavoriteScreen
import com.example.myapplication.shop.ProductDetailScreen
import com.example.myapplication.shop.ProductListScreen
import com.example.myapplication.ui.theme.screens.CheckoutScreen
import com.example.myapplication.ui.theme.screens.Login
import com.example.myapplication.ui.theme.screens.ProfileScreen
import com.example.myapplication.ui.theme.screens.Signup
import com.example.myapplication.ui.theme.screens.Welcome

@Composable
fun AppNav() {
    val navController = rememberNavController()

    // Listen to nav stack changes to decide if we show the bottom bar
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val currentRoute = currentDestination?.route

    // We only show the Bottom Navigation Bar on main screens
    val showBottomBar = currentRoute in listOf("products", "cart", "profile")

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    val items = listOf(
                        BottomNavItem("Home", "products", Icons.Filled.Home),
                        BottomNavItem("Cart", "cart", Icons.Filled.ShoppingCart),
                        BottomNavItem("Profile", "profile", Icons.Filled.Person)
                    )

                    items.forEach { item ->
                        val selected = currentDestination?.hierarchy?.any { it.route == item.route } == true
                        
                        NavigationBarItem(
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label) },
                            selected = selected,
                            // Suppression de la logique onClick complexe qui pouvait empêcher le bouton de réagir
                            // si on cliquait sur le même onglet ou si l'état de navigation n'était pas parfait.
                            // Utilisation d'une navigation simple et directe pour chaque onglet.
                            onClick = {
                                navController.navigate(item.route) {
                                    // Pop jusqu'au début du graphe pour éviter d'empiler les écrans
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    // Éviter de recréer l'écran s'il est déjà affiché
                                    launchSingleTop = true
                                    // Restaurer l'état (scroll, etc.)
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "welcome",
            modifier = Modifier.padding(innerPadding)
        ) {

            // --- Welcome ---
            composable("welcome") {
                Welcome(navController)
            }

            // --- Login ---
            composable("login") {
                Login(navController)
            }

            // --- Signup ---
            composable("signup") {
                Signup(navController)
            }

            // --- Product List (Home) ---
            composable("products") {
                ProductListScreen(navController)
            }

            // --- Product Detail ---
            composable(
                "detail/{id}",
                arguments = listOf(navArgument("id") { type = NavType.IntType })
            ) {
                val id = it.arguments?.getInt("id") ?: 0
                ProductDetailScreen(navController, id)
            }

            // --- Cart ---
            composable("cart") {
                CartScreen(navController)
            }
            
            // --- Favorites ---
            composable("favorites") {
                FavoriteScreen(navController)
            }
            
            // --- Profile ---
            composable("profile") {
                ProfileScreen(navController)
            }

            // --- Checkout ---
            composable("checkout") {
                CheckoutScreen(navController)
            }
        }
    }
}

data class BottomNavItem(
    val label: String,
    val route: String,
    val icon: ImageVector
)
