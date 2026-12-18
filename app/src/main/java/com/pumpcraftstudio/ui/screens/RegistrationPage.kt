package com.pumpcraftstudio.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withLink
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pumpcraftstudio.R
import com.pumpcraftstudio.ui.components.AFilledButton
import com.pumpcraftstudio.ui.components.ALinkedTextButton
import com.pumpcraftstudio.ui.components.ATextButton
import com.pumpcraftstudio.ui.components.AppPasswordField
import com.pumpcraftstudio.ui.components.AppTextField
import com.pumpcraftstudio.ui.structure.Margin
import com.pumpcraftstudio.ui.structure.Spacing
import com.pumpcraftstudio.ui.theme.PumpCraftStudioTheme
import java.time.Instant
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter

@Composable
fun RegistrationPage(modifier: Modifier = Modifier) {

    //Variabili usate per la registrazione
    val email = rememberTextFieldState()
    val password = rememberTextFieldState()
    val confirmPassword = rememberTextFieldState()

    //Variabili da usare invece per salvare i dati personali dell'utente
    val firstName = rememberTextFieldState()
    val lastName = rememberTextFieldState()
    val weight = rememberTextFieldState()
    //Data di nascita
    var selectedDate by rememberSaveable { mutableStateOf<Long?>(null) }
    var showDatePicker by rememberSaveable { mutableStateOf(false) }

    //Elementi della pagina sempre disposti incolonnati
    Column(
        verticalArrangement = Arrangement.spacedBy(Spacing.uxl),
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            //Aggiungo la possibilità di scrollare la pagina
            .verticalScroll(rememberScrollState())
            .padding(
                start = Spacing.xxl,
                end = Spacing.xxl,
                top = Margin.top,
                bottom = Spacing.uxl
            ),
    ) {
        //Design simile al login, quindi intestazione che contiene logo, e informazioni
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(Spacing.lg)
        ) {
            //Box del logo dell'app, per ricreare l'effetto icona sospesa
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(88.dp)
                    .background(
                        color = MaterialTheme.colorScheme.primary,
                        shape = MaterialTheme.shapes.extraLarge
                    )
            ) {
                //Logo dell'app, per il momento a icona, valutare poi una immagine
                Icon(
                    painter = painterResource(R.drawable.ic_logo),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.size(52.dp)
                )
            }

            //Seguono i testi principali
            Text(
                text = stringResource(R.string.registration_title),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = stringResource(R.string.registration_subtitle),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            //Divider per stile grafico, da valutare se spostare in una Row personale
            //per miglior spaziamento
            HorizontalDivider(
                color = MaterialTheme.colorScheme.outlineVariant
            )
        }

        //Sezione foto profilo e didascalia, gestione aggiunta foto da galleria o scattata
        //sul momento
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            //Icona di aggiunta foto profilo
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(96.dp)
                    .background(
                        color = MaterialTheme.colorScheme.surfaceContainerHighest,
                        shape = CircleShape
                    )
            ) {
                //L'icona andrà poi a sostituirsi facoltativamente alla immagine
                Icon(
                    painter = painterResource(R.drawable.ic_user),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(40.dp)
                )
            }

            //Bottone per aggiunta foto
            ATextButton(
                text = stringResource(R.string.registration_add_photo),
                onClick = { /* TODO photo pick da galleria oppure scattata al momento */ },
                icon = R.drawable.ic_camera
            )

            //Da valutare, non è che mi piaccia tanto perché alla fine quando un utente clicca
            //sul pulsante, ha direttamente la scelta davanti agli occhi
//            Text(
//                text = stringResource(R.string.registration_photo_caption),
//                style = MaterialTheme.typography.bodyLarge,
//                color = MaterialTheme.colorScheme.onSurfaceVariant,
//                textAlign = TextAlign.Center
//            )
        }

        //Inserimento email e password, conferma password e controllo su caratteri da inserire:
        //almeno 8 caratteri, valutare poi eventuali controlli aggiuntivi
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(Spacing.md)
        ) {
            Text(
                text = stringResource(R.string.registration_section_account),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )

            //Da qui, i campi che devono essere compilati: email, password, conferma password
            AppTextField(
                state = email,
                label = stringResource(R.string.email_label),
                placeholder = stringResource(R.string.email_placeholder),
                icon = R.drawable.ic_mail,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    //modifico il tasto a destra, così si passa direttamente alla password
                    imeAction = ImeAction.Next
                )
            )

            AppPasswordField(
                state = password,
                label = stringResource(R.string.password_label),
                placeholder = stringResource(R.string.registration_password_placeholder)
            )

            AppPasswordField(
                state = confirmPassword,
                label = stringResource(R.string.confirm_password_label),
                placeholder = stringResource(R.string.confirm_password_placeholder)
            )
        }

        //Sezione dedicata ai dati personali
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(Spacing.md)
        ) {
            Text(
                text = stringResource(R.string.registration_section_personal_data),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            //Adatto i campi già precedentemente fatti perché venga un interfaccia più compatta
            //incasellando in modo più stretto i campi dei dati
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.md)
            ) {
                //Nome e cognome sono da inserire qui
                AppTextField(
                    state = firstName,
                    label = stringResource(R.string.first_name_label),
                    placeholder = stringResource(R.string.first_name_placeholder),
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Words,
                        //modifico il tasto a destra, così si passa direttamente al cognome
                        imeAction = ImeAction.Next
                    )
                )

                AppTextField(
                    state = lastName,
                    label = stringResource(R.string.last_name_label),
                    placeholder = stringResource(R.string.last_name_placeholder),
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Words,
                        //modifico il tasto a destra, così si chiude il campo e l'utente vede
                        //cosa altro deve inserire, blocco la continuità apposta
                        imeAction = ImeAction.Done
                    )
                )
            }

            //Altra riga per il peso e la data di nascita
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.md)
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(Spacing.xs)
                ) {
                    Text(
                        text = stringResource(R.string.birth_date_label),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    //Siccome il campo di testo pretende che ci sia inserito qualcosa al suo interno
                    //o si inserisce un Long, la data scelta, oppure un null o testo vuoto per una
                    //data che non è stata ancora scelta
                    val text = selectedDate?.let {
                        Instant.ofEpochMilli(it)
                            .atZone(ZoneOffset.UTC)
                            .toLocalDate()
                            .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                        //La chiamata avviene in modo safe
                    } ?: ""

                    OutlinedTextField(
                        //Il contenitore di testo contiene il placeholder ma poi si deve rigenerare
                        //con la data inserita una volta che l'utente ha scelto il valore corretto
                        //Gestisco il campo di testo diversamente perché non è l'utente a doverlo
                        //scrivere ma il sistema stesso una volta scelta la data e quindi la
                        //funzione rememberTextFieldState() non aggiornerebbe correttamente il campo
                        //nel caso di un errore nel picking della data. Sostanzialmente ricorda
                        //il valore ma lo cambia se cambia la chiave text (selectedDate).
                        //Avviene la conversione da numero Long in testo
                        state = remember(text) { TextFieldState(text) },
                        modifier = Modifier.fillMaxWidth(),
                        readOnly = true,
                        placeholder = { Text(stringResource(R.string.birth_date_placeholder)) },
                        trailingIcon = {
                            IconButton(onClick = { showDatePicker = true }) {
                                Icon(
                                    painter = painterResource(R.drawable.ic_calendar),
                                    contentDescription = stringResource(R.string.date_picker_open),
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        },
                        //Altre regole di stile che dovranno essere eliminate, DRY
                        lineLimits = TextFieldLineLimits.SingleLine,
                        textStyle = MaterialTheme.typography.bodyLarge,
                        shape = MaterialTheme.shapes.medium,
                        colors = OutlinedTextFieldDefaults.colors(
                            //Gestione dei colori per come interagisce l'utente
                            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                            focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                            focusedBorderColor = MaterialTheme.colorScheme.primary
                        )
                    )
                }

                //Campo dedicato alla scelta del peso
                AppTextField(
                    state = weight,
                    label = stringResource(R.string.weight_label),
                    placeholder = stringResource(R.string.weight_placeholder),
                    modifier = Modifier.weight(1f),
                    icon = R.drawable.ic_scale,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal,
                        //modifico il tasto a destra, così si chiude la tastiera
                        imeAction = ImeAction.Done
                    )
                )
            }
        }

        //Qui inserisco il disegno del date picker, fuori dalle column dei campi ma sempre nella
        //pagina, questo perché voglio che vada in primo piano e copra tutto il resto della pagina
        //o quasi
        if (showDatePicker) {
            val datePickerState = rememberDatePickerState(
                initialSelectedDateMillis = selectedDate,
                selectableDates = object : SelectableDates {
                    override fun isSelectableDate(utcTimeMillis: Long): Boolean =
                        utcTimeMillis <= System.currentTimeMillis()
                }
            )

            //Dalla guida di compose: Un selettore della data modale mostra una finestra di dialogo
            //che fluttua sullo schermo.
            //Adotto questa scelta per evitare di dover controllare che l'input sia corretto, in
            //questo modo la data scelta sarà sempre corretta e android esclude in automatico le
            //date future
            DatePickerDialog(
                onDismissRequest = { showDatePicker = false },
                confirmButton = {
                    TextButton(onClick = {
                        selectedDate = datePickerState.selectedDateMillis
                        showDatePicker = false
                    }) {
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

        //Sezione finale in cui si conferma la registrazione e si visiona l'informativa privacy
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(Spacing.md),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            //Il bottone per la registrazione in locale
            AFilledButton(
                text = stringResource(R.string.registration_button),
                onClick = {/* TODO registrazione in locale tramite Firebase */},
                modifier = Modifier.fillMaxWidth()
            )

            //Se l'utente ha sbagliato a cliccare, diamo la possibilità di tornare al login
            ALinkedTextButton(
                text = stringResource(R.string.have_account),
                link = stringResource(R.string.to_login),
                linkClick = {/* TODO ritorna al login */},
                modifier = Modifier.fillMaxWidth()
            )

            //Definisco uno stile solo dei link solo perché si tratta di una informativa a parte e
            //di testo che non ha a che fare con l'app, ma si tratta di informazioni legali
            val linkStyles = TextLinkStyles(
                style = SpanStyle(
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold
                )
            )

            Text(
                text = buildAnnotatedString {
                    append(stringResource(R.string.registration_terms_start))
                    withLink(
                        LinkAnnotation.Clickable(tag = "terms", styles = linkStyles) {
                            /* TODO apertura termini di servizio */
                        }
                    ) {
                        append(stringResource(R.string.registration_terms_link))
                    }
                    append(stringResource(R.string.registration_terms_middle))
                    withLink(
                        LinkAnnotation.Clickable(tag = "privacy", styles = linkStyles) {
                            /* TODO apertura privacy */
                        }
                    ) {
                        append(stringResource(R.string.registration_privacy_link))
                    }
                },
                //Stile del testo ma non dei link testuali
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Preview(name = "Light", showSystemUi = true)
@Preview(name = "Dark", showSystemUi = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun RegistrationScreenPreview() {
    PumpCraftStudioTheme {
        Surface {
            RegistrationPage()
        }
    }
}