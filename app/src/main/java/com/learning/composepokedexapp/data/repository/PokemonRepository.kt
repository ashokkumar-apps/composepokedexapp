package com.learning.composepokedexapp.repository

import com.learning.composepokedexapp.data.remote.PokeApi
import com.learning.composepokedexapp.data.remote.responses.Pokemon
import com.learning.composepokedexapp.data.remote.responses.PokemonList
import com.learning.composepokedexapp.data.repository.IPokemonRepository
import com.learning.composepokedexapp.utils.Result
import dagger.hilt.android.scopes.ActivityScoped
import javax.inject.Inject

@ActivityScoped // It will live as long as the activity lives
class PokemonRepository @Inject constructor (
    private val api: PokeApi
) : IPokemonRepository {

    override suspend fun getPokemonList(limit: Int, offset: Int): Result<PokemonList> {
        val response =
            try {
                api.getPokemonList(limit, offset)
            } catch(e: Exception) {
                return Result.Error(message = "Error occurred in getPokemonList" + e.message)
            }
        return Result.Success(response)
    }

    override suspend fun getPokemonInfo(name: String): Result<Pokemon> {
        val response =
            try{
                api.getPokemonInfo(name)
            } catch(e: Exception) {
                return Result.Error(message = "Error occurred in getPokemonInfo" + e.message  )
            }
        return Result.Success(response)
    }

}