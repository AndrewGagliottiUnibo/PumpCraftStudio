package com.pumpcraftstudio.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.pumpcraftstudio.R
import com.pumpcraftstudio.ui.theme.PumpCraftStudioTheme

//Schermata di personalizzazione, in cui l'utente interagisce con temi, avatar e unità di misura
@Composable
fun PersonalizationPage(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {

    //Colonna isolata della TopBar
    Column(modifier = modifier.fillMaxSize()) {

        //Top bar in cui ci sono titolo e tasto per tornare indietro
        TopAppBar(
            title = { Text(text = stringResource(R.string.personalization_title)) },
            navigationIcon = {
                IconButton(onClick = onBack) {
                    Icon(
                        painter = painterResource(R.drawable.ic_arrow_left),
                        contentDescription = stringResource(R.string.back)
                    )
                }
            },
            //Lo spazio per la barra di stato del telefono lo gestisce la scaffold della MainActity
            windowInsets = WindowInsets(0)

        )
    }
}

@Preview(name = "Light", showSystemUi = true)
@Preview(name = "Dark", showSystemUi = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun PersonalizationPagePreview() {
    PumpCraftStudioTheme {
        Surface {
            PersonalizationPage(onBack = {})
        }
    }
}