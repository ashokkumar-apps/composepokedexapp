package com.learning.composepokedexapp.presentation.features.pokemonlist.viewmodel

import android.graphics.Bitmap
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.Drawable
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.palette.graphics.Palette
import com.learning.composepokedexapp.ComposePokedexApplication
import com.learning.composepokedexapp.domain.PokemonUseCase
import com.learning.composepokedexapp.presentation.features.pokemonlist.model.PokemonListUIModel
import com.learning.composepokedexapp.utils.Result
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PokemonListViewModel(
    private val pokemonUseCase: PokemonUseCase) : ViewModel() {

        // StateFlow
        private val _pokemonListUiStateFlow = MutableStateFlow<Result<PokemonListUIModel>>(Result.Loading())
        val pokemonListUiStateFlow :StateFlow<Result<PokemonListUIModel>> = _pokemonListUiStateFlow

        init {
            fetchPokeDexData()
        }

        fun fetchPokeDexData() {
            viewModelScope.launch {
                _pokemonListUiStateFlow.value = Result.Loading()
                _pokemonListUiStateFlow.value = pokemonUseCase.fetchPokemonList(20, 20)
            }
        }




        // This method returns the dominant color from an image
        fun calculateDominantColor(drawable: Drawable, onFinish: (Color) -> Unit) {
            // since Palette API takes BitMap
            val bitmap =  (drawable as BitmapDrawable).bitmap.copy(Bitmap.Config.ARGB_8888, true)

            Palette.from(bitmap).generate() { palette ->
                palette?.dominantSwatch?.rgb?.let { colorValue ->
                    onFinish(Color(colorValue))
                }
            }
        }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as ComposePokedexApplication)
                val pokemonUseCase = application.appModule.pokemonUseCase
                PokemonListViewModel(pokemonUseCase)
            }
        }
    }
}