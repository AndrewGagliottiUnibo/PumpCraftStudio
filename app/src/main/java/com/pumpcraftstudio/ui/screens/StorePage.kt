package com.pumpcraftstudio.ui.screens

import android.content.res.Configuration
import androidx.annotation.StringRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.pumpcraftstudio.R
import com.pumpcraftstudio.ui.structure.BorderSizes
import com.pumpcraftstudio.ui.structure.Margin
import com.pumpcraftstudio.ui.structure.Spacing
import com.pumpcraftstudio.ui.theme.PumpCraftStudioTheme
import com.pumpcraftstudio.ui.theme.StoreTheme
import com.pumpcraftstudio.ui.theme.PreferenceState
import java.text.NumberFormat

//Dimensioni icona usata di fianco al saldo numerico dell'account
private val CoinSize = 26.dp

//Misure delle card dei temi
private val PreviewHeight = 96.dp
private val PreviewDotSize = 30.dp

//Valori e dimensioni del pulsante delle card di acquisto
private val CardButtonHeight = 48.dp
private val PriceCoinSize = 16.dp

//Valore di aggruppamento delle card dei temi e degli avatar
private const val CHUNK_SIZE = 2

//Creo una enum locale per gestire le due tab Temi e Avatar
private enum class ShopTab(@StringRes val label: Int) {
    THEMES(R.string.shop_tab_themes),
    AVATAR(R.string.shop_tab_avatars)
}

//Pagina del negozio
@Composable
fun StorePage(
    onBack: () -> Unit,
    //Collegamento di navigazione che apre la schermata degli obiettivi
    onGoalsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // TODO - gestire saldo con Room
    val credits = 1000

    //Scheda del negozio aperta
    var selectedTab by rememberSaveable { mutableStateOf(ShopTab.THEMES) }

    //Tema selezionato
    //TODO Datastore per la preferenza del tema in uso
    var selectedTheme by rememberSaveable { mutableStateOf(StoreTheme.BASE_LIGHT) }

    //Temi posseduti
    //TODO salvataggio dati in Room per gli acquisti
    val ownedThemes = setOf(StoreTheme.BASE_LIGHT, StoreTheme.BASE_DARK)

    //Colonna della pagina
    Column(modifier = modifier.fillMaxSize()) {

        //TopBar di navigazione
        TopAppBar(
            title = { Text(text = stringResource(R.string.shop_title)) },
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
            verticalArrangement = Arrangement.spacedBy(Spacing.lg)
        ) {

            //Card riportante il saldo dell'account
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = MaterialTheme.colorScheme.tertiaryContainer,
                        shape = MaterialTheme.shapes.large
                    )
                    .padding(Spacing.xl),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                //In sequenza ci sono: Etichetta, moneta e numero uno di fianco all'altro
                Column(verticalArrangement = Arrangement.spacedBy(Spacing.xs)) {
                    //Etichetta di saldo
                    Text(
                        text = stringResource(R.string.shop_balance),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )

                    //Saldo e icona crediti
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
                    ) {
                        //Icona dei PumpCrediti
                        Icon(
                            painter = painterResource(R.drawable.ic_coin),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.size(CoinSize)
                        )

                        //Saldo effettivo rimanente con formattazione a seconda della lingua
                        //TODO - Lettura saldo da Room
                        Text(
                            text = NumberFormat.getIntegerInstance().format(credits),
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                    }
                }
                //Indicazione su come guadagnare crediti
                TextButton(
                    onClick = onGoalsClick,
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                ) {
                    Text(text = stringResource(R.string.shop_how_to_earn))
                }
            }

            //Scheda temi e Scheda avatar: contenuto dinamico della pagina
            PrimaryTabRow(
                selectedTabIndex = selectedTab.ordinal,
                //Questo modificatore mi permette di allargare la sottolineatura della tabella
                //evidenziata nella sua interezza
                indicator = {
                    TabRowDefaults.PrimaryIndicator(
                        //Modifico il comportamento della indicazione della scheda
                        modifier = Modifier.tabIndicatorOffset(
                            selectedTab.ordinal,
                            //false = larga quanto tutto il container della scheda
                            matchContentSize = false
                        ),
                        //La larghezza viene decisa sopra, quindi non bisogna dare nessuna misura
                        width = Dp.Unspecified
                    )
                }
            ) {
                ShopTab.entries.forEach { tab ->
                    Tab(
                        selected = selectedTab == tab,
                        onClick = { selectedTab = tab },
                        text = { Text(text = stringResource(tab.label)) },
                        unselectedContentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            //La scheda aperta ha il suo rispettivo contenuto
            when (selectedTab) {

                //Se sto visualizzando i temi
                ShopTab.THEMES ->
                    Column(verticalArrangement = Arrangement.spacedBy(Spacing.md)) {

                        //Leggo i temi a coppie e li gestisco a coppie incolonnandoli nella pagina
                        StoreTheme.entries.chunked(CHUNK_SIZE).forEach { rowThemes ->

                            Row(horizontalArrangement = Arrangement.spacedBy(Spacing.md)) {

                                //Per ogni tema nella riga...
                                rowThemes.forEach { theme ->

                                    //...controllo se è in uso, sbloccato o bloccato
                                    val state = when {
                                        theme == selectedTheme -> PreferenceState.IN_USE
                                        theme in ownedThemes -> PreferenceState.UNLOCKED
                                        else -> PreferenceState.LOCKED
                                    }

                                    //mi salvo preventivamente il valore vero o falso del tema in uso
                                    //in un'altra variabile per gestirne l'aspetto grafico
                                    val isUsed = state == PreferenceState.IN_USE

                                    //La card di ogni tema: in uso evidenziata, altrimenti no
                                    Column(
                                        modifier = Modifier
                                            .weight(1f)
                                            .border(
                                                width = if (isUsed) {
                                                    BorderSizes.selected
                                                } else {
                                                    BorderSizes.normal
                                                },
                                                color = if (isUsed) {
                                                    MaterialTheme.colorScheme.primary
                                                } else {
                                                    MaterialTheme.colorScheme.outlineVariant
                                                },
                                                shape = MaterialTheme.shapes.large
                                            )
                                            .padding(Spacing.md),
                                        verticalArrangement = Arrangement.spacedBy(Spacing.sm)
                                    ) {

                                        //Anteprima dei colori effettivi del tema
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(PreviewHeight)
                                                .background(
                                                    color = theme.previewBackground,
                                                    shape = MaterialTheme.shapes.medium
                                                ),
                                            horizontalArrangement = Arrangement.Center,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {

                                            //Inserimento dei 3 pallini di anteprima, con i colori
                                            listOf(
                                                theme.previewSurface,
                                                theme.previewContainer,
                                                theme.previewPrimary
                                            ).forEach { color ->

                                                //Per ognuno dei colori creo un pallino dimostrativo
                                                Box(
                                                    Modifier
                                                        .size(PreviewDotSize)
                                                        .background(color, CircleShape)
                                                        .border(
                                                            width = BorderSizes.selected,
                                                            color = theme.previewSurface,
                                                            shape = CircleShape
                                                        )
                                                )
                                            }
                                        }

                                        //Nome del tema
                                        Text(
                                            text = stringResource(theme.themeName),
                                            style = MaterialTheme.typography.titleSmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )

                                        //Tipo variante del tema
                                        Text(
                                            text = stringResource(theme.variant),
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant

                                        )

                                        //Anche il pulsante di acquisto cambia seconda dello stato
                                        //del tema
                                        when (state) {

                                            //Se il tema è in uso, si fornisce una info
                                            PreferenceState.IN_USE -> Button(
                                                onClick = { },
                                                enabled = false,
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .height(CardButtonHeight),
                                                //Il pulsante così acquista i colori del tema in uso
                                                colors = ButtonDefaults.buttonColors(
                                                    disabledContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                                                    disabledContentColor = MaterialTheme.colorScheme.onSecondaryContainer
                                                )
                                            ) {
                                                Text(
                                                    text = stringResource(R.string.theme_in_use),
                                                    style = MaterialTheme.typography.labelMedium
                                                )
                                            }

                                            //Se il tema è già stato acquistato ma non è in uso
                                            PreferenceState.UNLOCKED -> Button(
                                                onClick = { selectedTheme = theme },
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .height(CardButtonHeight),
                                                contentPadding = PaddingValues(horizontal = Spacing.sm),
                                                border = BorderStroke(
                                                    BorderSizes.normal,
                                                    MaterialTheme.colorScheme.outlineVariant
                                                ),
                                                colors = ButtonDefaults.outlinedButtonColors(
                                                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            ) {
                                                Text(
                                                    text = stringResource(R.string.shop_apply),
                                                    style = MaterialTheme.typography.labelMedium
                                                )
                                            }

                                            //Se il tema deve essere ancora acquistato
                                            PreferenceState.LOCKED -> Button(
                                                // TODO - gestire acquisto in room
                                                onClick = { },
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .height(CardButtonHeight),
                                                colors = ButtonDefaults.buttonColors(
                                                    containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                                                    contentColor = MaterialTheme.colorScheme.onTertiaryContainer
                                                )
                                            ) {
                                                //Icona del costo
                                                Icon(
                                                    painter = painterResource(R.drawable.ic_coin),
                                                    contentDescription = null,
                                                    modifier = Modifier.size(PriceCoinSize)
                                                )

                                                //Spazio orizzontale tra icona crediti e costo
                                                Spacer(Modifier.width(Spacing.xs))

                                                //Costo monetario del tema
                                                Text(
                                                    text = NumberFormat.getIntegerInstance()
                                                        .format(theme.price),
                                                    style = MaterialTheme.typography.labelMedium
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
//--------------------------------------------------------------------------------------------------

                //Se sto visualizzando gli avatar
                ShopTab.AVATAR -> {
                    //TODO

                }
            }
        }
    }
}

@Preview(name = "Light", showSystemUi = true)
@Preview(name = "Dark", showSystemUi = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun StoreScreenPreview() {
    PumpCraftStudioTheme {
        Surface {
            StorePage(onBack = { }, onGoalsClick = { })
        }
    }
}