package com.pumpcraftstudio.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.pumpcraftstudio.R
import com.pumpcraftstudio.ui.structure.BorderSizes
import com.pumpcraftstudio.ui.structure.Spacing
import com.pumpcraftstudio.ui.theme.PreferenceState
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
    state: PreferenceState,
    price: Int,
    onApply: () -> Unit,
    onBuy: () -> Unit,
    modifier: Modifier = Modifier,

    //Parametri per gestire le card degli avatar
    variant: String? = null,

    //Anteprima di cosa si sta acquistando
    preview: @Composable () -> Unit
) {

    //mi salvo preventivamente il valore vero o falso dell'articolo in uso
    //in un'altra variabile per gestirne l'aspetto grafico
    val isUsed = state == PreferenceState.IN_USE

    //La card di ogni tema: in uso evidenziata, altrimenti no
    Column(
        modifier = modifier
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

        //Anteprima del contenuto della card: avatar o i 3 pallini
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(PreviewHeight)
                .background(backgroundPreview, MaterialTheme.shapes.medium),
            contentAlignment = Alignment.Center
        ) {
            //Questa anteprima è ciò che viene messo in vendita/in evidenza in una card dello store
            //seguo lo stesso concetto già usato per le altre operazioni di DRY, passo un composable
            //a un composable e quindi la card si crea lasciando spazio a ciò che passa come parametro
            preview()
        }

        //Nome articolo in vendita
        Text(
            text = name,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface
        )

        //Tipo variante dell'articolo - ma solo se esiste
        if (variant != null) {
            Text(
                text = variant,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant

            )
        }

        //Delego la gestione del pulsante di acquisto/di opzione del tema a un altro composable
        AStoreButton(state = state, price = price, onApply = onApply, onBuy = onBuy)
    }
}

//Pulsante di acquisto e di interazione con le card
@Composable
private fun AStoreButton(
    state: PreferenceState,
    price: Int,
    onApply: () -> Unit,
    onBuy: () -> Unit
) {

    //Misure comuni a tutti i pulsanti
    val buttonModifier = Modifier
        .fillMaxWidth()
        .height(CardButtonHeight)

    //A seconda che il tema sia in uso, sbloccato o bloccato, creo un bottone diverso
    when (state) {

        //Se il tema è in uso, si fornisce una info
        PreferenceState.IN_USE -> Button(
            onClick = { },
            enabled = false,
            modifier = buttonModifier,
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
            //TODO - Aggiornamento preferenza in datastore
            onClick = onApply,
            modifier = buttonModifier,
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
            onClick = onBuy,
            modifier = buttonModifier,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                contentColor = MaterialTheme.colorScheme.onTertiaryContainer
            )
        ) {
            //Icona del costo
            Icon(
                painter = painterResource(R.drawable.ic_coin),
                contentDescription = stringResource(R.string.shop_buy_for),
                modifier = Modifier.size(PriceCoinSize)
            )

            //Spazio orizzontale tra icona crediti e costo
            Spacer(Modifier.width(Spacing.xs))

            //Costo monetario del tema
            Text(
                text = NumberFormat.getIntegerInstance()
                    .format(price),
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}