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
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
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
import com.pumpcraftstudio.ui.components.AppDateField
import com.pumpcraftstudio.ui.components.AppPasswordField
import com.pumpcraftstudio.ui.components.AppTextField
import com.pumpcraftstudio.ui.structure.Margin
import com.pumpcraftstudio.ui.structure.Spacing
import com.pumpcraftstudio.ui.theme.PumpCraftStudioTheme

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

    //Variabile per la data di nascita
    var selectedDate by rememberSaveable { mutableStateOf<Long?>(null) }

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

                //Qui non si usa rememberTextFieldState() perché non si aggiornerebbe
                //correttamente il campo e inoltre in questo modo non devo gestire gli
                //errori di picking nella data.
                AppDateField(
                    selectedDate = selectedDate,
                    onDate = { selectedDate = it },
                    label = stringResource(R.string.birth_date_label),
                    placeholder = stringResource(R.string.birth_date_placeholder),
                    modifier = Modifier.weight(1f),
                )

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

        //Sezione finale in cui si conferma la registrazione e si visiona l'informativa privacy
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(Spacing.md),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            //Il bottone per la registrazione in locale
            AFilledButton(
                text = stringResource(R.string.registration_button),
                onClick = {/* TODO registrazione in locale tramite Firebase */ },
                modifier = Modifier.fillMaxWidth()
            )

            //Se l'utente ha sbagliato a cliccare, diamo la possibilità di tornare al login
            ALinkedTextButton(
                text = stringResource(R.string.have_account),
                link = stringResource(R.string.to_login),
                linkClick = {/* TODO ritorna al login */ },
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