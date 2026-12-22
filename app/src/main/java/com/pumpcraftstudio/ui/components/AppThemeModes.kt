package com.pumpcraftstudio.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.pumpcraftstudio.ui.structure.BorderSizes
import com.pumpcraftstudio.ui.structure.Spacing
import com.pumpcraftstudio.ui.theme.LightOutlineVariant
import com.pumpcraftstudio.ui.theme.LightPrimary
import com.pumpcraftstudio.ui.theme.LightSurface

//Misure comuni della card delle modalità
private val optionPadding = 10.dp
private val previewHeight = 64.dp
private val previewLineTop = 10.dp
private val previeLineGap = 5.dp
private val previewLineHeight = 7.dp
private val previewLineRadius = 4.dp

//Larghezza delle righe dell'anteprima delle modalità dei temi
private val previewLineWidth = listOf(29.dp, 36.dp, 18.dp)

//Scelta della modalità del sistema
@Composable
fun AModeOption(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    isLeftDark: Boolean = false,
    isRightDark: Boolean = false
) {
    //Card di scelta della modalità di tema, con stile che varia a seconda che questa sia attiva
    Column(
        modifier = modifier
            .clip(MaterialTheme.shapes.large)
            .background(MaterialTheme.colorScheme.surfaceContainerLow)
            .border(
                //Se una card è selezionata, allora risulterà in rilievo...
                width = if (isSelected) {
                    BorderSizes.selected
                } else {
                    BorderSizes.normal
                },
                //...e colorata diversamente, più accesa grazie al colore principale dell'app
                color = if (isSelected) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.outlineVariant
                },
                shape = MaterialTheme.shapes.large
            )
            //La card è selezionabile in tutta la sua grandezza
            .selectable(
                selected = isSelected,
                onClick = onClick,
                role = Role.RadioButton
            )
            .padding(optionPadding),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(Spacing.sm)
    ) {

        //Anteprima del tema mostrata come sequenza di righe stilizzate
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(previewHeight)
                .clip(MaterialTheme.shapes.medium)
                .border(
                    width = BorderSizes.normal,
                    color = MaterialTheme.colorScheme.outlineVariant,
                    shape = MaterialTheme.shapes.medium
                )
        ) {
            //Metà del testo a sinistra


            //Metà del testo a destra

        }

        //Nome della rispettiva modalità
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

//Funzione composable che gestisce e crea una metà della anteprima del testo e dei colori presenti
//nella card di scelta della modalità
@Composable
private fun HalfPreview(
    isDark: Boolean,
    startPadding: Dp,
    endPadding: Dp,
    modifier: Modifier = Modifier
) {
    val surface = ,

        //Sezione dimostrativa dei colori del tema
        Column(
            modifier = modifier
                .fillMaxHeight()
                .background(surface)
                .padding(
                    start = startPadding,
                    end = endPadding,
                    top = previewLineTop
                ),
            verticalArrangement = Arrangement.spacedBy(previeLineGap)
        ) {
            //Dimostrazioni dei colori - TODO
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