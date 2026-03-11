package valenzuela.victoria.practica4_valenzuelavictoria.data

import valenzuela.victoria.practica4_valenzuelavictoria.model.Pokemon

class PokemonRepository {
    fun getPokemons(): List<Pokemon>{
        return listOf(
            Pokemon(7, "Squirtle", "Agua", "Squirtle es un pequeño Pokémon cuadrúpedo de color azul."),
            Pokemon(131, "Lapras", "Agua/Hielo", "Lapras es un Pokémon de agua/hielo de color azul"),
            Pokemon(134, "Vaporeon", "Agua", "Vaporeon es un Pokémon de agua parecido a Squirtle"),
            Pokemon(393, "Piplup", "Agua", "Piplup es un pequeño Pokémon de agua."),
        )
    }

    fun getPokemonById(id: Int): Pokemon? {
        return getPokemons().find { it.id == id }
    }
}