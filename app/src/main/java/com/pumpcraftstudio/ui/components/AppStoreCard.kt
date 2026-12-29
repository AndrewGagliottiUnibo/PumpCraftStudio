package com.pumpcraftstudio.ui.components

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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.pumpcraftstudio.R
import com.pumpcraftstudio.ui.screens.CardButtonHeight
import com.pumpcraftstudio.ui.screens.PreviewDotSize
import com.pumpcraftstudio.ui.screens.PreviewHeight
import com.pumpcraftstudio.ui.screens.PriceCoinSize
import com.pumpcraftstudio.ui.structure.BorderSizes
import com.pumpcraftstudio.ui.structure.Margin
import com.pumpcraftstudio.ui.structure.Spacing
import com.pumpcraftstudio.ui.theme.PumpCraftStudioTheme
import com.pumpcraftstudio.ui.theme.StoreTheme
import com.pumpcraftstudio.ui.theme.ThemeState
import java.text.NumberFormat


//Misure delle card dei temi
private val PreviewHeight = 96.dp

//Valori e dimensioni del pulsante delle card di acquisto
private val CardButtonHeight = 48.dp
private val PriceCoinSize = 16.dp


//Card articolo del negozio, composable riutilizzabile sia per i temi che per gli avatar
@Composable
fun AStoreCard(
    name: String,
    backgroundPreview: Color,
    state: ThemeState,
    price: Int,
    onApply: () -> Unit,
    onBuy: () -> Unit,
    modifier: Modifier = Modifier,

    //Parametri per le card degli avatar
    variant: String? = null,

    //Anteprima di cosa si sta acquistando
    preview: @Composable () -> Unit
    ) {

    //La card di ogni tema: in uso evidenziata, altrimenti no
    Column(
        modifier = Modifier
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
            ThemeState.IN_USE -> Button(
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
            ThemeState.UNLOCKED -> Button(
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
            ThemeState.LOCKED -> Button(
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

//Pulsante di acquisto e di interazione con le card

