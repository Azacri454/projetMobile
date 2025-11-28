package com.example.myapplication.shop

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.myapplication.ui.theme.Pink80
import com.example.myapplication.viewmodel.CartViewModel
import com.example.myapplication.viewmodel.FavoriteViewModel
import com.example.myapplication.viewmodel.ProductViewModel

@Composable
fun ProductDetailScreen(
    navController: NavController,
    id: Int,
    productViewModel: ProductViewModel = viewModel(),
    cartViewModel: CartViewModel = viewModel(),
    favoriteViewModel: FavoriteViewModel = viewModel()
) {

    // On observe la liste des produits pour trouver celui qui correspond à l'ID
    val products by productViewModel.products.collectAsState()
    val product = products.find { it.id == id }

    // On observe si le produit est favori
    val isFavorite by favoriteViewModel.isFavorite(id).collectAsState(initial = false)
    
    // État pour la quantité
    var quantity by remember { mutableStateOf(1) }

    if (product == null) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = Pink80)
        }
        return
    }

    Column(
        Modifier
            .padding(16.dp)
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = { navController.popBackStack() },
                colors = ButtonDefaults.buttonColors(containerColor = Pink80)
            ) {
                Text("← Back", color = Color.White)
            }

            // Bouton Favoris (Cœur)
            IconButton(onClick = {
                if (isFavorite) {
                    favoriteViewModel.removeFavorite(product.id)
                } else {
                    favoriteViewModel.addFavorite(product)
                }
            }) {
                Icon(
                    imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint = if (isFavorite) Color.Red else Color.Gray,
                    modifier = Modifier.size(32.dp)
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        // Image chargée depuis URL
        AsyncImage(
            model = product.image,
            contentDescription = product.title,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .clip(RoundedCornerShape(16.dp))
        )

        Spacer(Modifier.height(16.dp))
        Text(product.title, style = MaterialTheme.typography.titleLarge)
        
        product.category?.let {
            Text(it.uppercase(), color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelLarge)
        }
        
        Spacer(Modifier.height(8.dp))
        Text("${product.price} dh", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.secondary)
        
        Spacer(Modifier.height(8.dp))
        Text(product.description ?: "No description available.", style = MaterialTheme.typography.bodyMedium)

        Spacer(Modifier.height(24.dp))
        
        // --- SELECTEUR DE QUANTITÉ ---
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Quantity:", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.width(16.dp))
            
            IconButton(
                onClick = { if (quantity > 1) quantity-- },
                modifier = Modifier.size(40.dp)
            ) {
                Icon(Icons.Default.Remove, contentDescription = "Decrease")
            }
            
            Text(
                text = quantity.toString(),
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            
            IconButton(
                onClick = { quantity++ },
                modifier = Modifier.size(40.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Increase")
            }
        }
        
        Spacer(Modifier.height(24.dp))

        Button(
            onClick = { 
                cartViewModel.addToCart(product, quantity)
                navController.navigate("cart") 
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Pink80)
        ) {
            Text("Add to Cart ($quantity)", color = Color.White)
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
