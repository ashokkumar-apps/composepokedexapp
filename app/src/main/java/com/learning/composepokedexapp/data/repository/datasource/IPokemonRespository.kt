package com.learning.composepokedexapp.data.repository

import com.learning.composepokedexapp.data.remote.responses.Pokemon
import com.learning.composepokedexapp.data.remote.responses.PokemonList
import com.learning.composepokedexapp.utils.Result

interface IPokemonRepository {

    suspend fun getPokemonList(limit: Int, offset:Int) : Result<PokemonList>

    suspend fun getPokemonInfo(name: String) : Result<Pokemon>
}