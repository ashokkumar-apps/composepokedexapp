package com.learning.composepokedexapp.presentation.features.pokemonlist.viewmodel

import android.graphics.Bitmap
import android.graphics.drawable.BitmapDrawable
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.palette.graphics.Palette
import coil3.Image
import com.learning.composepokedexapp.domain.PokemonUseCase
import com.learning.composepokedexapp.presentation.features.pokemonlist.model.PokemonListUIModel
import com.learning.composepokedexapp.utils.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PokemonListViewModel @Inject constructor(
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
        fun calculateDominantColor(drawable: Image, onFinish: (Color) -> Unit) {
            // since Palette API takes BitMap
            val bitmap =  (drawable as BitmapDrawable).bitmap.copy(Bitmap.Config.ARGB_8888, true)

            Palette.from(bitmap).generate() { palette ->
                palette?.dominantSwatch?.rgb?.let { colorValue ->
                    onFinish(Color(colorValue))
                }
            }
        }
}