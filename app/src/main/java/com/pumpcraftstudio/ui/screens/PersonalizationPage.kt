package com.pumpcraftstudio.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import com.pumpcraftstudio.R
import com.pumpcraftstudio.data.DistanceUnit
import com.pumpcraftstudio.data.ThemeMode
import com.pumpcraftstudio.data.WeightUnit
import com.pumpcraftstudio.ui.components.AModeOption
import com.pumpcraftstudio.ui.components.ASectionTitle
import com.pumpcraftstudio.ui.components.ASliderSelector
import com.pumpcraftstudio.ui.components.ATextButton
import com.pumpcraftstudio.ui.components.AThemeOption
import com.pumpcraftstudio.ui.structure.Margin
import com.pumpcraftstudio.ui.structure.Spacing
import com.pumpcraftstudio.ui.theme.AppTheme
import com.pumpcraftstudio.ui.theme.PumpCraftStudioTheme
import com.pumpcraftstudio.ui.theme.PreferenceState

//Costante nella gestione delle card dei temi
private const val CHUNK_SIZE = 3

//Schermata di personalizzazione, in cui l'utente interagisce con temi, suoni e unità di misura
@Composable
fun PersonalizationPage(
    onBack: () -> Unit,
    onShopClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    //Variabile che rappresenta la scelta della modalità del tema - temporanea perché poi
    //il salvataggio vero e proprio avverrà nel DataStore
    var selectedMode by rememberSaveable { mutableStateOf(ThemeMode.SYSTEM) }

    //Tema selezionato
    //TODO - preferenza in DataStore
    var selectedTheme by rememberSaveable { mutableStateOf(AppTheme.BASE) }

    //Temi acquistati - per adesso solo in test
    //TODO - gestione temi
    val ownedThemes = setOf(AppTheme.BASE)

    //Unità di misura e avvisi sonori
    var weightUnit by rememberSaveable { mutableStateOf(WeightUnit.KG) }
    var distanceUnit by rememberSaveable { mutableStateOf(DistanceUnit.KM) }
    var isSoundsEnabled by rememberSaveable { mutableStateOf(true) }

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
                    //Gruppo di oggetti selezionabili, aiuta anche l'accessibilità
                    modifier = Modifier.selectableGroup(),
                    horizontalArrangement = Arrangement.spacedBy(Spacing.md)
                ) {
                    //Modalità tema chiaro
                    AModeOption(
                        label = stringResource(R.string.mode_light),
                        isSelected = selectedMode == ThemeMode.LIGHT,
                        onClick = { selectedMode = ThemeMode.LIGHT },
                        modifier = Modifier.weight(1f)
                    )

                    //Modalità tema scuro
                    AModeOption(
                        label = stringResource(R.string.mode_dark),
                        isSelected = selectedMode == ThemeMode.DARK,
                        onClick = { selectedMode = ThemeMode.DARK },
                        modifier = Modifier.weight(1f),
                        isLeftDark = true,
                        isRightDark = true
                    )

                    //Modalità tema sistema, segue la scelta a livello di sistema
                    AModeOption(
                        label = stringResource(R.string.mode_system),
                        isSelected = selectedMode == ThemeMode.SYSTEM,
                        onClick = { selectedMode = ThemeMode.SYSTEM },
                        modifier = Modifier.weight(1f),
                        isRightDark = true
                    )
                }
            }

            //Sezione dedicata alla scelta del tema
            Column(verticalArrangement = Arrangement.spacedBy(Spacing.md)) {

                //Titolo della sezione Temi, link testuale al negozio
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    //Titolo sezione temi
                    ASectionTitle(title = stringResource(R.string.personalization_theme))

                    //Link al negozio
                    ATextButton(
                        text = stringResource(R.string.personalization_unlock_shop),
                        onClick = onShopClick
                    )
                }

                //Griglia dei temi
                Column(
                    modifier = Modifier.selectableGroup(),
                    verticalArrangement = Arrangement.spacedBy(Spacing.sm)
                ) {
                    //Per ogni entry dei temi esistenti...
                    AppTheme.entries.chunked(CHUNK_SIZE).forEach { rowThemes ->
                        Row(
                            //Dico a Compose di fare le card alte quanto la loro card più alta
                            modifier = Modifier.height(IntrinsicSize.Min),
                            horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
                        ) {
                            rowThemes.forEach { theme ->

                                //Per ogni tema esistente, controllo se è in uso o se è sbloccato
                                //poi in base a questo se ne decide lo stile della card
                                val state = when {
                                    theme == selectedTheme -> PreferenceState.IN_USE
                                    theme in ownedThemes -> PreferenceState.UNLOCKED
                                    else -> PreferenceState.LOCKED
                                }

                                //...ne disegno la card
                                AThemeOption(
                                    name = stringResource(theme.themeName),
                                    containerColor = theme.previewContainer,
                                    primaryColor = theme.previewPrimary,
                                    state = state,
                                    onClick = { selectedTheme = theme },
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                )
                            }

                            //Creo spazi vuoti per evitare che la card o le card finali che avanzano
                            //e che lasciano una riga incompleta, si stretchino in modo incorretto
                            repeat(CHUNK_SIZE - rowThemes.size) {
                                Spacer(Modifier.weight(1f))
                            }
                        }
                    }
                }

                //Note informative aggiuntive e generali sui temi
                Text(
                    text = stringResource(R.string.personalization_theme_note),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            //Sezione di scelta delle unità di misura e degli avvisi sonori
            Column(verticalArrangement = Arrangement.spacedBy(Spacing.md)) {

                //Titolo della sezione
                ASectionTitle(title = stringResource(R.string.personalization_units))

                //Selettore dell'unità di peso preferita
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            shape = MaterialTheme.shapes.large
                        )
                        .padding(
                            start = Spacing.lg,
                            end = Spacing.sm,
                            top = Spacing.sm,
                            bottom = Spacing.sm,
                        ),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(R.string.unit_weight),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    ASliderSelector(
                        options = listOf(
                            stringResource(R.string.unit_kg),
                            stringResource(R.string.unit_lb)
                        ),

                        //La logica della scelta si basa sull'index della list di scelte in input
                        selectedIndex = weightUnit.ordinal,
                        onSelected = { index -> weightUnit = WeightUnit.entries[index] }
                    )
                }

                //Selettore dell'unità di distanza preferita
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            shape = MaterialTheme.shapes.large
                        )
                        .padding(
                            start = Spacing.lg,
                            end = Spacing.sm,
                            top = Spacing.sm,
                            bottom = Spacing.sm,
                        ),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(R.string.unit_distance),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    ASliderSelector(
                        options = listOf(
                            stringResource(R.string.unit_km),
                            stringResource(R.string.unit_mi)
                        ),
                        //La logica della scelta si basa sull'index della list di scelte in input
                        selectedIndex = distanceUnit.ordinal,
                        onSelected = { index -> distanceUnit = DistanceUnit.entries[index] }
                    )
                }
            }

            //Selettore degli avvisi sonori: cambia la logica che diventa Sì/No
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(MaterialTheme.shapes.large)
                    .background(color = MaterialTheme.colorScheme.surfaceContainerLow)
                    //La logica del cambio di preferenza si gestisce poi in Datastore
                    // TODO
                    .toggleable(
                        value = isSoundsEnabled,
                        onValueChange = { isSoundsEnabled = it },
                        //Uso uno switch button che meglio si presta alla logica del sì/no
                        role = Role.Switch
                    )
                    .padding(Spacing.lg),
                horizontalArrangement = Arrangement.spacedBy(Spacing.md),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(Spacing.xs)
                ) {
                    //Cosa cambi con il selettore
                    Text(
                        text = stringResource(R.string.personalization_sounds),
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    //A cosa servono i suoni
                    Text(
                        text = stringResource(R.string.personalization_sounds_hint),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                //Il tocco altera visivamente lo stato da on/off
                Switch(
                    checked = isSoundsEnabled,
                    onCheckedChange = null
                )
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
            PersonalizationPage(onBack = {}, onShopClick = {})
        }
    }
}