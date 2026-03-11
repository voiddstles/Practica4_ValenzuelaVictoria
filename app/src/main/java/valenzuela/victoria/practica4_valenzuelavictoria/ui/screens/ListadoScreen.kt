package valenzuela.victoria.practica4_valenzuelavictoria.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import valenzuela.victoria.practica4_valenzuelavictoria.data.PokemonRepository
import valenzuela.victoria.practica4_valenzuelavictoria.model.Pokemon
import valenzuela.victoria.practica4_valenzuelavictoria.navigation.Routes

@Composable
fun ListadoScreen(navController: NavController) {
    val repository = PokemonRepository()
    val pokemons = repository.getPokemons()
    val blueBackground = Color(0xFFE3F2FD)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(blueBackground),
        contentPadding = PaddingValues(16.dp)
    ) {
        items(pokemons) { pokemon ->
            PokemonItem(pokemon) {
                navController.navigate(Routes.Detalle.createRoute(pokemon.id))
            }
        }
    }
}

@Composable
fun PokemonItem(pokemon: Pokemon, onClick: () -> Unit) {
    val cardBlue = Color(0xFF90CAF9)
    val textBlue = Color(0xFF0D47A1)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = cardBlue),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "#${pokemon.id} - ${pokemon.nombre}",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = textBlue
            )
            Text(
                text = "Tipo: ${pokemon.tipo}",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.DarkGray
            )
        }
    }
}