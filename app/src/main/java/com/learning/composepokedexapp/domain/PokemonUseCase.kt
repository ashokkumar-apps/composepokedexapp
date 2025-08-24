package com.learning.composepokedexapp.domain

import com.learning.composepokedexapp.presentation.features.pokemonlist.model.PokemonListItemUIModel
import com.learning.composepokedexapp.presentation.features.pokemonlist.model.PokemonListUIModel
import com.learning.composepokedexapp.repository.PokemonRepository
import com.learning.composepokedexapp.utils.Result
import kotlinx.coroutines.delay
import java.util.Locale

class PokemonUseCase (private val pokemonRepository: PokemonRepository) {

    suspend fun fetchPokemonList(limit : Int, offset: Int) : Result<PokemonListUIModel> {
        val result = pokemonRepository.getPokemonList(limit, offset)
        when (result) {
            is Result.Success -> {
                delay(3000)
                val pokeDexEntries = result.data?.results?.mapIndexed { index, entry ->
                    val number = if (entry.url.endsWith("/")) {
                        entry.url.dropLast(1).takeLastWhile { it.isDigit() }
                    } else {
                        entry.url.takeLastWhile { it.isDigit() }
                    }
                    val url =
                        "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/${number}.png"
                    PokemonListItemUIModel(entry.name.capitalize(Locale.ROOT), url, number.toInt())
                }
                val pokemonList = PokemonListUIModel(pokeDexEntries!!)
                return Result.Success(pokemonList)
            }

            is Result.Error -> {
                return Result.Error(data = null, message = result.message!!)
            }

            is Result.Loading -> {
                return Result.Loading()
            }
        }
    }
}