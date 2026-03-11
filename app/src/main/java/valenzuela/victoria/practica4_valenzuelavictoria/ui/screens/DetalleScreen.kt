package valenzuela.victoria.practica4_valenzuelavictoria.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import valenzuela.victoria.practica4_valenzuelavictoria.data.PokemonRepository

@Composable
fun DetalleScreen(navController: NavController, pokemonId: Int) {
    val repository = PokemonRepository()
    val pokemon = repository.getPokemonById(pokemonId)
    val blueBackground = Color(0xFFE3F2FD)
    val darkBlue = Color(0xFF1565C0)
    val textBlue = Color(0xFF0D47A1)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(blueBackground)
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (pokemon != null) {
            Text(
                text = pokemon.nombre,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = textBlue
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = pokemon.descripcion,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.DarkGray
            )
            Spacer(modifier = Modifier.height(48.dp))
        }

        Button(
            onClick = { navController.popBackStack() },
            colors = ButtonDefaults.buttonColors(containerColor = darkBlue)
        ) {
            Text("Regresar al listado", color = Color.White)
        }
    }
}