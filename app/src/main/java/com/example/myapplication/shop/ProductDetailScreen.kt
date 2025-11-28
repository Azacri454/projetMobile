package com.example.myapplication.shop

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.myapplication.model.CartState
import com.example.myapplication.model.ProductDataSource
import com.example.myapplication.ui.theme.Pink80
import com.example.myapplication.R

@Composable
fun ProductDetailScreen(navController: NavController, id: Int) {

    // Retrieve product from data source
    val product = ProductDataSource.getProductById(id)

    if (product == null) {
        Column(Modifier.padding(16.dp)) {
            Text("Product not found")
            Button(
                onClick = { navController.popBackStack() },
                colors = ButtonDefaults.buttonColors(containerColor = Pink80)
            ) {
                Text("Back", color = Color.White)
            }
        }
        return
    }

    Column(
        Modifier
            .padding(16.dp)
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {

        Button(
            onClick = { navController.popBackStack() },
            colors = ButtonDefaults.buttonColors(containerColor = Pink80)
        ) {
            Text("← Back", color = Color.White)
        }

        Spacer(Modifier.height(16.dp))

        product.image?.let {
            Image(
                painter = painterResource(id = it),
                contentDescription = product.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
            )
        }

        Spacer(Modifier.height(16.dp))
        Text(product.title, style = MaterialTheme.typography.titleLarge)
        
        product.tag?.let {
            Text(it, color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelLarge)
        }
        
        Spacer(Modifier.height(8.dp))
        Text("${product.price} dh", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.secondary)
        
        Spacer(Modifier.height(8.dp))
        Text(product.description ?: "No description available.", style = MaterialTheme.typography.bodyMedium)

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = { 
                CartState.addToCart(product)
                navController.navigate("cart") 
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Pink80)
        ) {
            Text("Add to Cart", color = Color.White)
        }

        Spacer(Modifier.height(24.dp))

        // Footer clickable
        Text(
            text = "Mentions légales & Conditions",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.outline,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .clickable { 
                    // Ajouter une navigation ou une action ici
                }
                .padding(16.dp)
        )
    }
}
