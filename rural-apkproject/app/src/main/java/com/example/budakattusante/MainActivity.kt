package com.example.budakattusante

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.budakattusante.ui.theme.BudakattuSanteTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        CoilInitializer.initCoil(this)
        setContent {
            BudakattuSanteTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val productViewModel: ProductViewModel = viewModel()

    NavHost(navController = navController, startDestination = "productList") {
        composable("productList") {
            ProductListScreen(
                viewModel = productViewModel,
                onProductClick = { productId ->
                    navController.navigate("productDetails/$productId")
                },
                onCartClick = {
                    navController.navigate("cart")
                },
                onReportsClick = {
                    navController.navigate("reports")
                }
            )
        }
        composable(
            route = "productDetails/{productId}",
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getInt("productId") ?: 0
            ProductDetailsScreen(
                productId = productId,
                viewModel = productViewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable("cart") {
            CartScreen(
                viewModel = productViewModel,
                onCheckoutClick = {
                    navController.navigate("checkout") {
                        popUpTo("productList")
                    }
                },
                onBackClick = { navController.popBackStack() }
            )
        }
        composable("checkout") {
            CheckoutScreen(
                viewModel = productViewModel,
                onHomeClick = {
                    navController.navigate("productList") {
                        popUpTo("productList") { inclusive = true }
                    }
                }
            )
        }
        composable("reports") {
            ReportsScreen(
                viewModel = productViewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
