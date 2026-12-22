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
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedSecureTextField
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import com.pumpcraftstudio.R
import com.pumpcraftstudio.ui.structure.IconSizes
import com.pumpcraftstudio.ui.structure.Spacing
import java.time.Instant
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter

//Composable rappresentante il campo di testo classico che è contenuto nella applicazione, composto
//da una etichetta sopra e un campo di testo sotto
@Composable
fun ATextField(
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
            placeholder = { Text(placeholder) },
            //Controllo se l'icona è nulla per precauzione
            leadingIcon =
                if (icon != null) {
                    { FieldIcon(icon) }
                } else {
                    null
                },
            //Alcuni valori come i seguenti due sono molto spesso a null, quindi non creano problemi
            trailingIcon = trailing,
            readOnly = readOnly,
            lineLimits = TextFieldLineLimits.SingleLine,
            //modifichiamo come appare la tastiera per garantire un input migliore
            keyboardOptions = keyboardOptions,
            textStyle = MaterialTheme.typography.bodyLarge,
            shape = MaterialTheme.shapes.medium,
            colors = appTextFieldColors(),
        )
    }
}

//Composable rappresentante il campo di testo password che è contenuto nella applicazione, composto
//da una etichetta sopra e un campo di testo sotto
@Composable
fun APasswordField(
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
                        modifier = Modifier.size(IconSizes.small)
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

//Funziona che permette la scelta di una data da un calendario, nel formato gg/mm/aaaa. Principio
//dello state Hoisting: il composable non deve avere stati dei suoi elementi, principio SST
@Composable
fun ADateField(
    selectedDate: Long?,
    onDate: (Long?) -> Unit,
    label: String,
    placeholder: String,
    modifier: Modifier = Modifier
) {
    //Variabile per controllare se la finestra di scelta della data è aperta o chiusa
    var showDatePicker by rememberSaveable { mutableStateOf(false) }

    //Siccome il campo di testo pretende che ci sia inserito qualcosa al suo interno
    //o si inserisce un Long, la data scelta, oppure un null o testo vuoto per una
    //data che non è stata ancora scelta
    val text = selectedDate?.let {
        Instant.ofEpochMilli(it)
            .atZone(ZoneOffset.UTC)
            .toLocalDate()
            //Avviene la conversione da numero Long in testo
            .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
        //La chiamata avviene in modo safe
    } ?: ""

    //Qui non si usa rememberTextFieldState() perché non si aggiornerebbe
    //correttamente il campo e inoltre in questo modo non devo gestire gli
    //errori di picking nella data.
    ATextField(
        state = remember(text) { TextFieldState(text) },
        label = label,
        placeholder = placeholder,
        modifier = modifier,
        readOnly = true,
        trailing = {
            IconButton(onClick = { showDatePicker = true }) {
                Icon(
                    painter = painterResource(R.drawable.ic_calendar),
                    contentDescription = stringResource(R.string.date_picker_open),
                    modifier = Modifier.size(IconSizes.small)
                )
            }
        }
    )

    //Qui inserisco il disegno del date picker, fuori dalle column dei campi ma sempre nella
    //pagina, questo perché voglio che vada in primo piano e copra tutto il resto della pagina
    //o quasi
    if (showDatePicker) {
        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = selectedDate,
            selectableDates = DateChecker
        )

        //Adotto questa scelta per evitare di dover controllare che l'input sia corretto, in
        //questo modo la data scelta sarà sempre corretta e android esclude in automatico le
        //date future
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        //Modo pulito di salvare la data
                        onDate(datePickerState.selectedDateMillis)
                        showDatePicker = false
                    },
                    //Un piccolo controllo che l'utente non faccia cavolate
                    enabled = datePickerState.selectedDateMillis != null
                ) {
                    Text(stringResource(R.string.date_picker_confirm))
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text(stringResource(R.string.date_picker_cancel))
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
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
        modifier = Modifier.size(IconSizes.small)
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

//Isolo questo oggetto evitando così di sprecare risorse nel creare oggetti per ogni volta che viene
//scelta una data
private object DateChecker : SelectableDates {
    override fun isSelectableDate(utcTimeMillis: Long): Boolean =
        utcTimeMillis <= System.currentTimeMillis()
}