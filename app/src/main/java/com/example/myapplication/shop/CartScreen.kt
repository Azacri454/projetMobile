package com.example.myapplication.shop

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.myapplication.model.CartState
import com.example.myapplication.model.Product
import com.example.myapplication.ui.theme.Pink80

@Composable
fun CartScreen(navController: NavController) {

    // Use the shared CartState
    val items = CartState.cartItems

    val subtotal = CartState.getTotalPrice()
    val shipping = if (subtotal > 0) 50 else 0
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

        // Même si le panier est vide, on affiche la structure du panier
        LazyColumn(Modifier.weight(1f)) {
            if (items.isEmpty()) {
                item {
                     Text("Your cart is empty.", style = MaterialTheme.typography.bodyLarge)
                }
            } else {
                items(items.size) { i ->
                    CartRow(items[i]) {
                         CartState.removeFromCart(items[i])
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
            Text("${subtotal}dh")
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Shipping:")
            Text("${shipping}dh")
        }
        Spacer(Modifier.height(8.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Total:", style = MaterialTheme.typography.titleMedium)
            Text("${total}dh", style = MaterialTheme.typography.titleMedium)
        }

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = { 
                if (items.isNotEmpty()) {
                    CartState.clearCart()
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
fun CartRow(product: Product, onDelete: () -> Unit) {
    Row(
        Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        product.image?.let {
            Image(
                painter = painterResource(id = it),
                contentDescription = product.title,
                modifier = Modifier.size(60.dp)
            )
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(product.title, style = MaterialTheme.typography.bodyLarge)
            Text("${product.price}dh", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.secondary)
        }
        
        IconButton(onClick = onDelete) {
            Text("X", color = MaterialTheme.colorScheme.error)
        }
    }
}
