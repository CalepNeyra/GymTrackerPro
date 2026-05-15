package com.example.gimnasio.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gimnasio.screens.AgregarRutinaScreen
import com.example.gimnasio.screens.DetalleRutinaScreen
import com.example.gimnasio.screens.ListaRutinasScreen
import com.example.gimnasio.screens.LoginScreen
import com.example.gimnasio.screens.MenuPrincipalScreen
import com.example.gimnasio.screens.PerfilUsuarioScreen
import com.example.gimnasio.screens.RegistroScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") {
            LoginScreen(navController)
        }

        composable("registro") {
            RegistroScreen(navController)
        }

        composable("menu/{usuarioId}") { backStackEntry ->
            val usuarioId = backStackEntry.arguments?.getString("usuarioId")?.toIntOrNull() ?: 0
            MenuPrincipalScreen(navController, usuarioId)
        }

        composable("agregar/{usuarioId}") { backStackEntry ->
            val usuarioId = backStackEntry.arguments?.getString("usuarioId")?.toIntOrNull() ?: 0
            AgregarRutinaScreen(navController, usuarioId)
        }

        composable("lista/{usuarioId}") { backStackEntry ->
            val usuarioId = backStackEntry.arguments?.getString("usuarioId")?.toIntOrNull() ?: 0
            ListaRutinasScreen(navController, usuarioId)
        }

        composable("detalle/{rutinaId}") { backStackEntry ->
            val rutinaId = backStackEntry.arguments?.getString("rutinaId")?.toIntOrNull() ?: 0
            DetalleRutinaScreen(navController, rutinaId)
        }

        composable("perfil/{usuarioId}") { backStackEntry ->
            val usuarioId = backStackEntry.arguments?.getString("usuarioId")?.toIntOrNull() ?: 0
            PerfilUsuarioScreen(navController, usuarioId)
        }
    }
}