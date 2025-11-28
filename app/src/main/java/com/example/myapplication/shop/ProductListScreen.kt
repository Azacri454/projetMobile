package com.example.myapplication.shop

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.myapplication.model.Product
import com.example.myapplication.model.ProductDataSource

@Composable
fun ProductListScreen(navController: NavController) {

    // Use the centralized data source
    val products = ProductDataSource.products

    Column(Modifier.padding(16.dp)) {
        Text("Products", style = MaterialTheme.typography.titleLarge)

        Spacer(Modifier.height(16.dp))

        LazyColumn {
            items(products.size) { i ->
                ProductRow(product = products[i]) {
                    // Navigate to detail screen with the product ID
                    navController.navigate("detail/${products[i].id}")
                }
                Spacer(Modifier.height(8.dp))
            }
        }
    }
}

@Composable
fun ProductRow(product: Product, onClick: () -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        product.image?.let {
            Image(
                painter = painterResource(id = it),
                contentDescription = product.title,
                modifier = Modifier.size(70.dp)
            )
        }

        Spacer(Modifier.width(12.dp))

        Column {
            product.tag?.let { Text(it, color = MaterialTheme.colorScheme.primary) }
            Text(product.title, style = MaterialTheme.typography.titleMedium)
            Text("${product.price}dh", color = MaterialTheme.colorScheme.secondary)
        }
    }
}
