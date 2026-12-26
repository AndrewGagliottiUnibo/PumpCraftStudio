package com.pumpcraftstudio.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pumpcraftstudio.R
import com.pumpcraftstudio.ui.components.AFilledButton
import com.pumpcraftstudio.ui.components.ATextButton
import com.pumpcraftstudio.ui.structure.Spacing
import com.pumpcraftstudio.ui.theme.PumpCraftStudioTheme
import kotlinx.coroutines.launch

//Misure della pagina tutorial
private val IllustrationSize = 260.dp
private val DotSize = 8.dp
private val ActiveDotWidth = 24.dp

//Pagina del tutorial dell'app in cui si mostrano le funzioni e le caratteristiche principali
@Composable
fun PreviewPage(
    onFinish: () -> Unit,
    modifier: Modifier = Modifier
) {
    //Variabili dei testi del tutorial
    val titles = listOf(
        R.string.tutorial_1_title,
        R.string.tutorial_2_title,
        R.string.tutorial_3_title
    )
    val texts = listOf(
        R.string.tutorial_1_text,
        R.string.tutorial_2_text,
        R.string.tutorial_3_text
    )

    //Variabili per le immagini del tutorial, android poi le carica autonomamente a seconda del tema
    val images = listOf(
        R.drawable.tutorial_1,
        R.drawable.tutorial_2,
        R.drawable.tutorial_3
    )

    //Implementando HorizontalPager per lo scorrimento del tutorial, devo tenere traccia dello stato
    //di avanzamento di quest'ultimo
    val pagerState = rememberPagerState(pageCount = { titles.size })
    //Gestione animazione per l'avanzamento
    val scope = rememberCoroutineScope()
    val isLast = pagerState.currentPage == titles.size - 1

    //Colonna della pagina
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

        //Sezione centrale che scorre mostrando il tutorial della app
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.weight(1f)
            //page è la variabile del parametro lambda che rappresenta la pagina corrente
        ) { page ->

            //Contenuto del pager con le sue regole
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(Spacing.xxl, Alignment.CenterVertically)
            ) {
                //Immagini di illustrazione del tutorial: la descrizione della immagine è nulla
                //perché sono immagini decorative e la spiegazione comunque è già presente
                //testualmente
                Image(
                    painter = painterResource(images[page]),
                    contentDescription = null,
                    modifier = Modifier.size(IllustrationSize)
                )

                //Testi del tutorial che spiegano come funziona la app
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(Spacing.md)
                ) {
                    //Numero pagina
                    Text(
                        text = stringResource(R.string.tutorial_step, page + 1, titles.size),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    //Titolo del tutorial
                    Text(
                        text = stringResource(titles[page]),
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center
                    )
                    //Testo del tutorial
                    Text(
                        text = stringResource(texts[page]),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        //Indicatore della pagina di tutorial: schema puntini con quello della pagina in evidenza
        //più colorato e grande
        Row(
            horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            repeat(titles.size) { index ->
                val isActive = index == pagerState.currentPage

                //Sezione dei puntini: spaghetti code ma funziona, quindi ok
                Box(
                    modifier = Modifier
                        .size(
                            width =
                                if (isActive) {
                                    ActiveDotWidth
                                } else {
                                    DotSize
                                },
                            height = DotSize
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

        //Bottone avanzamento del tutorial
        AFilledButton(
            //Testo del bottone dinamico in base alla pagina del tutorial
            text = stringResource(
                if (isLast) {
                    R.string.tutorial_start
                } else {
                    R.string.tutorial_next
                }
            ),
            //Comportamento dinamico in base alla pagina del tutorial
            onClick = {
                if (isLast) {
                    onFinish()
                } else {
                    //Uso una coroutine perché le funzioni di animazione sono di tipo suspend e
                    //possono bloccare l'app, android non ti permette di usarle dentro un onClick()
                    scope.launch {
                        pagerState.animateScrollToPage(pagerState.currentPage + 1)
                    }
                }
            },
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