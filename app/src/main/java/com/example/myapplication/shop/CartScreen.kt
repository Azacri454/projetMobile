package com.example.myapplication.shop

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.myapplication.data.CartEntity
import com.example.myapplication.ui.theme.Pink80
import com.example.myapplication.viewmodel.CartViewModel

@Composable
fun CartScreen(
    navController: NavController,
    cartViewModel: CartViewModel = viewModel()
) {
    // On appelle refreshSession au lancement de l'écran pour être sûr d'avoir le bon utilisateur
    LaunchedEffect(Unit) {
        cartViewModel.refreshSession()
    }

    // Observe the cart items from the Room database
    val items by cartViewModel.cartItems.collectAsState(initial = emptyList())

    // Calcul correct prenant en compte la quantité
    val subtotal = items.sumOf { it.price * it.quantity }
    val shipping = if (subtotal > 0.0) 50.0 else 0.0
    val total = subtotal + shipping

    Column(Modifier.padding(16.dp)) {
        Button(
            onClick = { navController.navigate("products") },
            colors = ButtonDefaults.buttonColors(containerColor = Pink80)
        ) {
            Text("← Back", color = Color.White)
        }

        Spacer(Modifier.height(16.dp))
        
        Text("Shopping Cart", style = MaterialTheme.typography.titleLarge)

        Spacer(Modifier.height(16.dp))

        LazyColumn(Modifier.weight(1f)) {
            if (items.isEmpty()) {
                item {
                     Text("Your cart is empty.", style = MaterialTheme.typography.bodyLarge)
                }
            } else {
                items(items) { item ->
                    CartRow(item) {
                         cartViewModel.removeFromCart(item)
                    }
                    Spacer(Modifier.height(12.dp))
                }
            }
        }

        Spacer(Modifier.height(16.dp))
        
        Divider()
        
        Spacer(Modifier.height(16.dp))
        
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Subtotal:")
            Text("${String.format("%.2f", subtotal)}dh")
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Shipping:")
            Text("${String.format("%.2f", shipping)}dh")
        }
        Spacer(Modifier.height(8.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Total:", style = MaterialTheme.typography.titleMedium)
            Text("${String.format("%.2f", total)}dh", style = MaterialTheme.typography.titleMedium)
        }

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = { 
                if (items.isNotEmpty()) {
                    cartViewModel.clearCart()
                    navController.navigate("checkout")
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = items.isNotEmpty(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Pink80,
                disabledContainerColor = Pink80.copy(alpha = 0.5f)
            )
        ) {
            Text("Checkout", color = Color.White)
        }
    }
}

@Composable
fun CartRow(item: CartEntity, onDelete: () -> Unit) {
    Row(
        Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = item.image,
            contentDescription = item.title,
            modifier = Modifier
                .size(60.dp)
                .clip(RoundedCornerShape(8.dp))
        )
        
        Spacer(Modifier.width(12.dp))
        
        Column(Modifier.weight(1f)) {
            Text(item.title, style = MaterialTheme.typography.bodyLarge, maxLines = 1)
            
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("${item.price}dh", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.secondary)
                if (item.quantity > 1) {
                    Spacer(Modifier.width(8.dp))
                    Text("x${item.quantity}", style = MaterialTheme.typography.bodyMedium, color = Pink80)
                }
            }
        }
        
        IconButton(onClick = onDelete) {
            Text("X", color = MaterialTheme.colorScheme.error)
        }
    }
}
