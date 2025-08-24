package com.learning.composepokedexapp.data.di

import com.learning.composepokedexapp.data.remote.PokeApi
import com.learning.composepokedexapp.domain.PokemonUseCase
import com.learning.composepokedexapp.repository.PokemonRepository
import com.learning.composepokedexapp.utils.Constants.BASE_URL
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class) //  Validity till the App exists
class AppModule {

    // Letting Hilt know that these are the dependencies needed

    @Singleton
    @Provides
    fun providePokemonUseCase(
        pokemonRepository: PokemonRepository
    ) = PokemonUseCase(pokemonRepository)

    @Singleton
    @Provides
    fun providePokemonRepository(
        api: PokeApi
    ) = PokemonRepository(api)

    @Singleton
    @Provides
    fun providePokeApi() : PokeApi {
        return Retrofit.Builder()
            .addConverterFactory(GsonConverterFactory.create())
            .baseUrl(BASE_URL)
            .build()
            .create(PokeApi::class.java)
    }
}