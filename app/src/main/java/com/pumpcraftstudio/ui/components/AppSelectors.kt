package com.pumpcraftstudio.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.pumpcraftstudio.ui.structure.Spacing

//Dimensioni del selettore slider
private val SelectorPadding = 3.dp
private val SegmentHeight = 38.dp
private val SegmentMinWidth = 64.dp

//Selettore slider per ottimizzare la creazione di opzioni di scelta che hanno 2 valori disponibili
@Composable
fun ASliderSelector(
    options: List<String>,
    selectedIndex: Int,
    //Evento "dato" che ha in questo caso come parametro la scelta effettuata (State Hoisting)
    onSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    //Riga container delle opzioni da scegliere
    Row(
        modifier = modifier
            .background(
                color = MaterialTheme.colorScheme.surfaceContainerHighest,
                shape = CircleShape
            )
            .padding(SelectorPadding)
            .selectableGroup()
    ) {
        //Per ognuna delle opzioni date in input, ne creo etichetta e radioButton
        options.forEachIndexed { index, option ->
            val isSelected = index == selectedIndex

            //Box che contiene le opzioni
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .height(SegmentHeight)
                    .defaultMinSize(minWidth = SegmentMinWidth)
                    .clip(CircleShape)
                    .background(
                        if (isSelected) {
                            MaterialTheme.colorScheme.surface
                        } else {
                            Color.Transparent
                        }
                    )
                    //Non uso il segmented button di Material 3 perché preferisco un bottone con
                    //design più semplice e direttamente intuitivo e perché alla fine le scelte sono
                    //sempre 2, in questo caso.
                    .selectable(
                        selected = isSelected,
                        onClick = { onSelected(index) },
                        role = Role.RadioButton
                    )
                    .padding(horizontal = Spacing.lg)
            ) {
                //Testo delle opzioni dinamico che cambia a seconda che le opzioni vengano scelte
                Text(
                    text = option,
                    style = MaterialTheme.typography.labelLarge,
                    color = if (isSelected) {
                        MaterialTheme.colorScheme.onSurface
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    }
                )
            }
        }
    }
}