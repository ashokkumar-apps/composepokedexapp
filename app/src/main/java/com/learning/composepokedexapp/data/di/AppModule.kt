package com.learning.composepokedexapp.data.di

import com.learning.composepokedexapp.data.remote.PokeApi
import com.learning.composepokedexapp.domain.PokemonUseCase
import com.learning.composepokedexapp.repository.PokemonRepository
import com.learning.composepokedexapp.utils.Constants.BASE_URL
//import dagger.Module
//import dagger.Provides
//import dagger.hilt.InstallIn
//import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
//import javax.inject.Singleton

interface DefaultAppModule{
    val pokemonUseCase: PokemonUseCase
    val pokemonRepository : PokemonRepository
}

//@Module
//@InstallIn(SingletonComponent::class) //  Validity till the App exists
class AppModule : DefaultAppModule {

    private val retrofit = Retrofit.Builder()
            .addConverterFactory(GsonConverterFactory.create())
            .baseUrl(BASE_URL)
            .build()

    private val pokeApi : PokeApi by lazy {
        retrofit.create(PokeApi::class.java)
    }

    override val pokemonRepository : PokemonRepository by lazy {
        PokemonRepository(api = pokeApi)
    }

    override val pokemonUseCase: PokemonUseCase by lazy {
        PokemonUseCase(pokemonRepository = pokemonRepository)
    }



//    // Letting Hilt know that these are the dependencies needed
//
//    @Singleton
//    @Provides
//    fun providePokemonUseCase(
//        pokemonRepository: PokemonRepository
//    ) = PokemonUseCase(pokemonRepository)
//
//    @Singleton
//    @Provides
//    fun providePokemonRepository(
//        api: PokeApi
//    ) = PokemonRepository(api)
//
//    @Singleton
//    @Provides
//    fun providePokeApi() : PokeApi {
//        return Retrofit.Builder()
//            .addConverterFactory(GsonConverterFactory.create())
//            .baseUrl(BASE_URL)
//            .build()
//            .create(PokeApi::class.java)
//    }
}