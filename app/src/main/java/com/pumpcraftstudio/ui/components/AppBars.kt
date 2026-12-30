package com.pumpcraftstudio.ui.components

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.pumpcraftstudio.R
import com.pumpcraftstudio.ui.structure.Margin

//Creazione di una top bar comune: composta da titolo pagina e freccia di navigazione
@Composable
fun ATopBar(
    pageTitle: String,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
){
    //Top bar in cui ci sono titolo e tasto per tornare indietro
    TopAppBar(
        title = { Text(text = pageTitle) },
        modifier = modifier,
        navigationIcon = {
            IconButton(onClick = onBack) {
                Icon(
                    painter = painterResource(R.drawable.ic_arrow_left),
                    contentDescription = stringResource(R.string.back)
                )
            }
        },
        //Lo spazio per la barra di stato del telefono lo gestisce la scaffold della MainActivity,
        //qui mi limito a dare poco più spazio sopra
        windowInsets = WindowInsets(top = Margin.topBar)
    )
}