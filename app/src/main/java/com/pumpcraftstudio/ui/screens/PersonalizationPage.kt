package com.pumpcraftstudio.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pumpcraftstudio.R
import com.pumpcraftstudio.ui.components.ASectionTitle
import com.pumpcraftstudio.ui.structure.Margin
import com.pumpcraftstudio.ui.structure.Spacing
import com.pumpcraftstudio.ui.theme.LightOutlineVariant
import com.pumpcraftstudio.ui.theme.LightPrimary
import com.pumpcraftstudio.ui.theme.LightSurface
import com.pumpcraftstudio.ui.theme.PumpCraftStudioTheme

//Schermata di personalizzazione, in cui l'utente interagisce con temi, suoni e unità di misura
@Composable
fun PersonalizationPage(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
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
            //Lo spazio per la barra di stato del telefono lo gestisce la scaffold della MainActity,
            //qui mi limito a dare poco più spazio sopra
            windowInsets = WindowInsets(top = Margin.topBar)
        )

        //Contenuto della pagina vero e proprio
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(
                    start = Spacing.xl,
                    end = Spacing.xl,
                    top = Spacing.sm,
                    bottom = Spacing.uxl
                ),
            verticalArrangement = Arrangement.spacedBy(Spacing.xxl)
        ) {
            //Sezione dedicata alla modalità della app: chiaro, scuro, sistema
            Column(verticalArrangement = Arrangement.spacedBy(Spacing.md)) {
                ASectionTitle(title = stringResource(R.string.personalization_mode_title))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(Spacing.md)
                ) {
                    //Card della modalità di tema
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .background(
                                color = MaterialTheme.colorScheme.surfaceContainerLow,
                                shape = MaterialTheme.shapes.large
                            )
                            .border(
                                width = 1.dp,
                                color = MaterialTheme.colorScheme.outlineVariant,
                                shape = MaterialTheme.shapes.large
                            )
                            .padding(10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(Spacing.sm)
                    ) {
                        //Card illustrativa dei colori della modalità, mostrato come anteprima
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(64.dp)
                                .clip(MaterialTheme.shapes.medium)
                                .border(
                                    width = 1.dp,
                                    color = MaterialTheme.colorScheme.outlineVariant,
                                    shape = MaterialTheme.shapes.medium
                                )
                        ) {

                            //Sezione sinistra dimostrativa dei colori del tema
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight()
                                    .background(LightSurface)
                                    .padding(
                                        start = Spacing.sm,
                                        end = Spacing.xs,
                                        top = 10.dp
                                    ),
                                verticalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                //Altre dimostrazioni dei colori
                                Box(
                                    Modifier
                                        .size(width = 29.dp, height = 7.dp)
                                        .background(
                                            LightPrimary,
                                            RoundedCornerShape(4.dp)
                                        )
                                )
                                Box(
                                    Modifier
                                        .size(width = 36.dp, height = 7.dp)
                                        .background(
                                            LightOutlineVariant,
                                            RoundedCornerShape(4.dp)
                                        )
                                )
                                Box(
                                    Modifier
                                        .size(width = 18.dp, height = 7.dp)
                                        .background(
                                            LightOutlineVariant,
                                            RoundedCornerShape(4.dp)
                                        )
                                )
                            }

                            //Sezione destra dimostrativa dei colori del tema
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight()
                                    .background(LightSurface)
                                    .padding(
                                        start = Spacing.xs,
                                        end = Spacing.sm,
                                        top = 10.dp
                                    ),
                                verticalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                //Altre dimostrazioni dei colori
                                Box(
                                    Modifier
                                        .size(width = 29.dp, height = 7.dp)
                                        .background(LightPrimary, RoundedCornerShape(4.dp))
                                )
                                Box(
                                    Modifier
                                        .size(width = 36.dp, height = 7.dp)
                                        .background(
                                            LightOutlineVariant,
                                            RoundedCornerShape(4.dp)
                                        )
                                )
                                Box(
                                    Modifier
                                        .size(width = 18.dp, height = 7.dp)
                                        .background(
                                            LightOutlineVariant,
                                            RoundedCornerShape(4.dp)
                                        )
                                )
                            }
                        }

                        //Nome della rispettiva modalità
                        Text(
                            text = stringResource(R.string.mode_light),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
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