package valenzuela.victoria.practica4_valenzuelavictoria.navigation

sealed class Routes(val route: String){
    object Login: Routes("login_screen")
    object Listado: Routes("pokedex_screen")
    object Detalle: Routes("detalle_screen/{pokemonId}"){
        fun createRoute(pokemonId: Int) = "detalle_screen/$pokemonId"
    }
}