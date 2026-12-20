package com.pumpcraftstudio.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pumpcraftstudio.R
import com.pumpcraftstudio.ui.components.AFilledButton
import com.pumpcraftstudio.ui.components.ATextButton
import com.pumpcraftstudio.ui.structure.Spacing
import com.pumpcraftstudio.ui.theme.PumpCraftStudioTheme

//Pagina del tutorial dell'app in cui si mostrano le funzioni e le caratteristiche principali
@Composable
fun PreviewPage(
    onFinish: () -> Unit,
    modifier: Modifier = Modifier
) {
    //Conteggio delle pagine: lo segno qui e nel caso in cui in futuro si vogliano cambiare o
    //aggiungere schermate di tutorial
    val current = 0
    val pages = 3

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(
                start = Spacing.xxl,
                end = Spacing.xxl,
                top = Spacing.lg,
                bottom = Spacing.uxl
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(Spacing.xxl)
    ) {
        //Pulsante salta: dx in alto che porta direttamente al login
        ATextButton(
            text = stringResource(R.string.tutorial_skip),
            onClick = onFinish,
            modifier = Modifier.align(Alignment.End)
        )

        //Spazio che spinge il contenuto verso il centro, isolando la card con i tutorial
        Spacer(modifier = Modifier.weight(1f))

        //Per testing
        Box(
            modifier = Modifier
                .size(260.dp)
                .background(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = CircleShape
                )
        )

        //Spazio che distanzia il contenuto dall centro, isolando la card con i tutorial
        Spacer(modifier = Modifier.weight(1f))

        //Indicatore della pagina di tutorial: schema puntini con quello della pagina in evidenza
        //più colorato e grande
        Row(
            horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            repeat(pages) { index ->
                val isActive = index == current

                //Sezione dei puntini: spaghetti code ma funziona, quindi ok
                Box(
                    modifier = Modifier
                        .size(
                            width =
                                if (isActive) {
                                    24.dp
                                } else {
                                    8.dp
                                },
                            height = 8.dp
                        )
                        .background(
                            color =
                                if (isActive) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.outlineVariant
                                },
                            shape = CircleShape
                        )
                )
            }
        }

        AFilledButton(
            text = stringResource(R.string.tutorial_next),
            onClick = { /* TODO Avanzamento pagina */ },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(name = "Light", showSystemUi = true)
@Preview(name = "Dark", showSystemUi = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun PreviewScreenPreview() {
    PumpCraftStudioTheme {
        Surface {
            PreviewPage(onFinish = {})
        }
    }
}