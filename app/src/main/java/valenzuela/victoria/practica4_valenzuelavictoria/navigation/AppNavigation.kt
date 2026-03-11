package valenzuela.victoria.practica4_valenzuelavictoria.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import valenzuela.victoria.practica4_valenzuelavictoria.ui.screens.DetalleScreen
import valenzuela.victoria.practica4_valenzuelavictoria.ui.screens.LoginScreen

@Composable
fun AppNavigation(){
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Routes.Login.route){
        composable(Routes.Login.route){
            LoginScreen(navController)
        }
        composable(
            route = Routes.Detalle.route,
            arguments = listOf(navArgument("pokemonId") {type = NavType.IntType})
        ) {backStackEntry ->
            val pokemonId = backStackEntry.arguments?.getInt("pokemonId") ?: 0
            DetalleScreen(navController, pokemonId)
        }
    }
}