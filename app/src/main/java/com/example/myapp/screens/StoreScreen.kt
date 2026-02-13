package com.example.myapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapp.viewmodel.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoreScreen(
    navController: NavController,
    userVM: UserViewModel
) {

    val productVM: ProductViewModel = viewModel()
    val cartVM: CartViewModel = viewModel()

    val cartCount = cartVM.cartItems.value.sumOf { it.quantity }

    var showCart by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("🛍 Store") },
                actions = {
                    IconButton(onClick = { showCart = true }) {
                        Box {
                            Icon(
                                Icons.Default.ShoppingCart,
                                contentDescription = null,
                                modifier = Modifier.size(28.dp)
                            )
                            if (cartCount > 0) {
                                Badge(
                                    modifier = Modifier.align(Alignment.TopEnd)
                                ) {
                                    Text(cartCount.toString())
                                }
                            }
                        }
                    }
                }
            )
        }
    ) { padding ->

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = padding
        ) {
            items(productVM.products.value) { product ->
                Card(
                    modifier = Modifier
                        .padding(8.dp)
                        .fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(8.dp)
                    ) {

                        AsyncImage(
                            model = product.image,
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(120.dp)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(product.title, maxLines = 2)

                        Spacer(modifier = Modifier.height(4.dp))

                        Text("${product.price}$")

                        Spacer(modifier = Modifier.height(8.dp))

                        Button(
                            onClick = { cartVM.add(product) },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Add to cart")
                        }
                    }
                }
            }
        }
    }

    // Bottom Sheet Cart
    if (showCart) {
        ModalBottomSheet(
            onDismissRequest = { showCart = false }
        ) {
            Column(modifier = Modifier.padding(16.dp)) {

                Text(
                    "🛒 Panier",
                    style = MaterialTheme.typography.headlineSmall
                )

                Spacer(modifier = Modifier.height(12.dp))

                cartVM.cartItems.value.forEach { item ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(item.product.title, modifier = Modifier.weight(1f))
                        Text("${item.product.price}$ x ${item.quantity}")
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    "Total: ${cartVM.getTotalPrice()}$",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = { showCart = false },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Confirm")
                }
            }
        }
    }
}
