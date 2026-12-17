package com.pumpcraftstudio.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.pumpcraftstudio.ui.structure.Spacing



//Questo composable gestisce le etichette dei campi e il campo sottostante perché alcune etichette e
//campi si somigliano, quindi creo uno stampino da poter riusare a piacimento
@Composable
private fun LabeledField(
    label: String,
    modifier: Modifier = Modifier,
    //interfaccia passata come parametro per poter gestire il campo corretto che deve essere
    //disegnato
    field: @Composable () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(Spacing.xs),
        modifier = modifier
    ) {
        //Scrivo l'etichetta
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        //La funzione disegna ciò che viene passato e gestito come argomento
        field()
    }
}
