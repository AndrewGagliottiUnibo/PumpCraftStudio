package com.pumpcraftstudio.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedSecureTextField
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.pumpcraftstudio.ui.structure.Spacing
import com.pumpcraftstudio.R

//Composable rappresentante il campo di testo classico che è contenuto nella applicazione, composto
//da una etichetta sopra e un campo di testo sotto
@Composable
fun AppTextField(
    state: TextFieldState,
    label: String,
    placeholder: String,
    modifier: Modifier = Modifier,
    @DrawableRes icon: Int? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    //I seguenti due campi opzionali mi aiutano a rendere più leggibile il file di date o eventuali
    //campi futuri in cui è previsto un picking
    readOnly: Boolean = false,
    trailing: (@Composable () -> Unit)? = null
) {
    //Definisco le proprietà dei campi
    LabeledField(label = label, modifier = modifier) {
        OutlinedTextField(
            state = state,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text( placeholder ) },
            //Controllo se l'icona è nulla per precauzione
            leadingIcon =
                if (icon != null) { { FieldIcon(icon) } }
            else { null },
            //Alcuni valori come i seguenti due sono molto spesso a null, quindi non creano problemi
            trailingIcon = trailing,
            readOnly = readOnly,
            lineLimits = TextFieldLineLimits.SingleLine,
            //modifichiamo come appare la tastiera per garantire un input migliore
            keyboardOptions = keyboardOptions,
            textStyle = MaterialTheme.typography.bodyLarge,
            shape = MaterialTheme.shapes.medium,
            colors = appTextFieldColors()
        )
    }
}

//Composable rappresentante il campo di testo password che è contenuto nella applicazione, composto
//da una etichetta sopra e un campo di testo sotto
@Composable
fun AppPasswordField(
    state: TextFieldState,
    label: String,
    placeholder: String,
    modifier: Modifier = Modifier,
    imeAction: ImeAction = ImeAction.Done
) {
    //La variabile che gestisce la visibilità della password ora è nella funzione, questo perché il
    //suo scopo è limitato solo alla visibilità della password
    var isPasswordVisible by rememberSaveable { mutableStateOf(false) }

    //Campo di testo per la password
    LabeledField(label = label, modifier = modifier) {
        OutlinedSecureTextField(
            state = state,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(placeholder) },
            leadingIcon = { FieldIcon(R.drawable.ic_lock) },
            //Icona occhio alla fine del campo della password
            trailingIcon = {
                IconButton(onClick = { isPasswordVisible = !isPasswordVisible }) {
                    Icon(
                        painter = painterResource(
                            if (!isPasswordVisible) {
                                R.drawable.ic_visibility
                            } else {
                                R.drawable.ic_visibility_off
                            }
                        ),
                        contentDescription =
                            if (!isPasswordVisible) {
                                stringResource(R.string.password_show)
                            } else {
                                stringResource(R.string.password_hide)
                            },
                        modifier = Modifier.size(20.dp)
                    )
                }
            },
            //Qui é il cambio di rotta rispetto alla visual transformation
            textObfuscationMode =
                if (!isPasswordVisible) {
                    TextObfuscationMode.RevealLastTyped
                } else {
                    TextObfuscationMode.Visible
                },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                //modifico il tasto a destra, così si chiude la tastiera
                imeAction = imeAction
            ),
            //modifico come apparirà il testo a schermo mentre l'utente scrive
            textStyle = MaterialTheme.typography.bodyLarge,
            shape = MaterialTheme.shapes.medium,
            //adatto il container in base a come si comporta l'utente
            colors = appTextFieldColors()
        )
    }
}

//Questo composable gestisce le etichette dei campi e il campo sottostante perché alcune etichette e
//campi si somigliano, quindi creo uno stampino da poter riusare a piacimento
@Composable
private fun LabeledField(
    label: String,
    modifier: Modifier = Modifier,
    //interfaccia passata come parametro per poter gestire il campo corretto che deve essere
    //disegnato, in input accetta un tipo di field e lo ridisegna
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

//Questo composable gestisce la grandezza delle icone
@Composable
private fun FieldIcon(@DrawableRes icon: Int) {
    Icon(
        painter = painterResource(icon),
        contentDescription = null,
        modifier = Modifier.size(20.dp)
    )
}

//Questo composable incapsula le caratteristiche dei colori dei textfield:
//modifico come apparirà il testo a schermo mentre l'utente scrive
@Composable
private fun appTextFieldColors(): TextFieldColors = OutlinedTextFieldDefaults.colors(
    //adatto il container in base a come si comporta l'utente
    unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
    focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
    unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
    focusedBorderColor = MaterialTheme.colorScheme.primary
)