package com.learning.composepokedexapp.features.pokemonlist

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.learning.composepokedexapp.R
import com.learning.composepokedexapp.presentation.features.pokemonlist.model.PokemonListItemUIModel
import com.learning.composepokedexapp.presentation.features.pokemonlist.model.PokemonListUIModel
import com.learning.composepokedexapp.presentation.features.pokemonlist.viewmodel.PokemonListViewModel
import com.learning.composepokedexapp.ui.theme.RobotoCondensed
import com.learning.composepokedexapp.utils.Result

@Composable
fun PokemonListScreen(
    navController: NavController
) {
    Surface(
        color = MaterialTheme.colorScheme.background,
        modifier = Modifier.fillMaxSize()) {
        Column {
            Spacer(modifier = Modifier.height(50.dp))
            Image(
                painter = painterResource(R.drawable.ic_pok_mon_logo),
                contentDescription = "Pokemon Logo",
                modifier = Modifier.fillMaxWidth().align(Alignment.CenterHorizontally)
            )
            SearchBar(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                "Search your pokemon...", {

            } )

            Spacer(modifier = Modifier.padding(10.dp))
            PokeDexList(
                modifier = Modifier,
                navController = navController
            )
        }

    }
}

@Composable
fun SearchBar(
    modifier: Modifier,
    hint: String = "",
    onSearch: (String) -> Unit = {} ) {

    var text by remember {
        mutableStateOf("")
    }
    var isHintDisplayed by remember {
        mutableStateOf( hint != "")
    }

    Box(modifier = modifier) {
        BasicTextField(
            value = text,
            onValueChange = {
                text = it
                onSearch(it)
            },
            maxLines = 1,
            singleLine = true,
            textStyle = TextStyle(color =  Color.Black),
            modifier = Modifier
                .fillMaxWidth()
                .shadow(5.dp, CircleShape)
                .background(Color.White, CircleShape)
                .padding(horizontal = 20.dp, vertical = 12.dp)
                .align(Alignment.Center)
                .onFocusChanged {
                    isHintDisplayed = !it.isFocused
                }
        )
        if(isHintDisplayed) {
            Text(
                text = hint,
                color = Color.LightGray,
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
            )
        }
    }
}

@Composable
fun PokeDexList(
    modifier: Modifier,
    navController: NavController,
    viewModel: PokemonListViewModel = viewModel(factory = PokemonListViewModel.Factory)
){
    val pokeDexUIState by viewModel.pokemonListUiStateFlow.collectAsState()
    when(pokeDexUIState) {
        is Result.Success -> PokeDexGrid(
            entries = pokeDexUIState.data?.pokemonList!!,
            modifier = modifier,
            navController = navController
        )

        is Result.Error<*> -> {}
        is Result.Loading<PokemonListUIModel> -> { LoadingScreen(modifier)
        }
    }
}

@Composable
fun LoadingScreen(modifier: Modifier) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CircularProgressIndicator(
            color = MaterialTheme.colorScheme.secondary,
            trackColor = MaterialTheme.colorScheme.surfaceVariant,
            modifier = modifier.width(64.dp).fillMaxHeight()

        )
    }

}

@Composable
fun PokeDexEntry(
    entry: PokemonListItemUIModel,
    navController: NavController,
    modifier: Modifier = Modifier,
    viewModel: PokemonListViewModel = viewModel(factory = PokemonListViewModel.Factory)
) {
    val defaultDominantColor = MaterialTheme.colorScheme.surface
    var dominantColor by remember {
        mutableStateOf(defaultDominantColor)
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .shadow(5.dp, RoundedCornerShape(10.dp))
            .clip(RoundedCornerShape(10.dp))
            .aspectRatio(1f)
            .background(
                Brush.verticalGradient(
                    listOf(
                        dominantColor,
                        defaultDominantColor
                    )
                )
            )
            .clickable {
                navController.navigate(
                    "pokemon_detail_screen/${dominantColor.toArgb()}/${entry.pokemonName}"
                )
            }
    ) {
        Column {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(entry.imageUrl)
                    .build(),
                contentDescription = entry.pokemonName,
                modifier = Modifier.size(150.dp).align(Alignment.CenterHorizontally),
                placeholder = painterResource(R.drawable.loading_img),
                onSuccess = {
                    viewModel.calculateDominantColor(it.result.drawable) { color ->
                        dominantColor = color
                    }
                }
            )
            Text(
                text = entry.pokemonName,
                fontFamily = RobotoCondensed,
                fontSize = 20.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

        }
    }
}

@Composable
fun PokeDexGrid(
    entries: List<PokemonListItemUIModel>,
    modifier: Modifier = Modifier,
    navController: NavController,
    contentPadding: PaddingValues = PaddingValues(5.dp)
) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 150.dp),
        modifier = modifier.padding(horizontal = 4.dp),
        contentPadding = contentPadding
    ) {
        items(entries) { entry ->
            PokeDexEntry(
                entry = entry,
                navController = navController,
                modifier = modifier
            )
        }
    }
}