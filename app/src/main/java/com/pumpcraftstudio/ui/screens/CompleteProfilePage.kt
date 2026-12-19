package com.pumpcraftstudio.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withLink
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pumpcraftstudio.R
import com.pumpcraftstudio.ui.components.AFilledButton
import com.pumpcraftstudio.ui.components.AHeader
import com.pumpcraftstudio.ui.components.ALinkedTextButton
import com.pumpcraftstudio.ui.components.ASectionTitle
import com.pumpcraftstudio.ui.components.ATextButton
import com.pumpcraftstudio.ui.components.ADateField
import com.pumpcraftstudio.ui.components.ATextField
import com.pumpcraftstudio.ui.structure.Margin
import com.pumpcraftstudio.ui.structure.Spacing
import com.pumpcraftstudio.ui.theme.PumpCraftStudioTheme

//Chi effettua l'accesso con google dovrà fornire solamente data di nascita e peso, perché tutti
//gli altri dati vengono recuperati dal profilo Google
@Composable
fun CompleteProfilePage(
    gMail: String,
    gFirstName: String,
    gLastName: String,
    modifier: Modifier = Modifier
){
    //Nome e cognome vengono forniti dall'account Google
    val firstName = rememberTextFieldState(initialText = gFirstName)
    val lastName = rememberTextFieldState(initialText = gLastName)
    val weight = rememberTextFieldState()
    var selectedDate by rememberSaveable { mutableStateOf<Long?>(null) }

    //Setto la struttura della pagina
    Column(
        verticalArrangement = Arrangement.spacedBy(Spacing.uxl),
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(
                start = Spacing.xxl,
                end = Spacing.xxl,
                top = Margin.top,
                bottom = Spacing.uxl
            )
    ) {
        //Intestazione usata senza il divisore
        AHeader(
            title = stringResource(R.string.complete_profile_title),
            subtitle = stringResource(R.string.complete_profile_subtitle),
            modifier = Modifier.fillMaxWidth(),
            hasDivider = true
        )

        //Mostro poi una piccola card che riporta quale account Google l'utente ha usato per
        //effettuare l'accesso
        Row(
            modifier = Modifier
                .fillMaxWidth()
                //Commentato, se si vuole avere una card più stretta
                //.padding(Spacing.lg)
                .background(
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    shape = MaterialTheme.shapes.medium
                )
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outlineVariant,
                    shape = MaterialTheme.shapes.medium
                )
                //TO REMEMBER: in base a dove scrivi l'istruzione, essa assume una priorità diversa
                //nella costruzione del composable
                .padding(Spacing.lg),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(Spacing.md)
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_google),
                contentDescription = null,
                //Così rimane staccata rispetto al design dell'app
                tint = Color.Unspecified,
                modifier = Modifier.size(20.dp)
            )

            //Questa card contiene al suo interno due testi: la conferma di accesso con account
            //Google e la conferma di quale account è stato scelto
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(Spacing.xs)
            ) {
                Text(
                    text = stringResource(R.string.complete_profile_google),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = gMail,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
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


        //Sezione dedicata ai dati personali
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(Spacing.md)
        ) {
            ASectionTitle(title = stringResource(R.string.registration_section_personal_data))

            //Adatto i campi già precedentemente fatti perché venga un interfaccia più compatta
            //incasellando in modo più stretto i campi dei dati
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.md)
            ) {
                //Nome e cognome sono da inserire qui
                ATextField(
                    state = firstName,
                    label = stringResource(R.string.first_name_label),
                    placeholder = stringResource(R.string.first_name_placeholder),
                    modifier = Modifier.weight(1f),
                    //Il nome viene da Google, quindi non deve essere modificato
                    readOnly = gFirstName.isNotBlank()
                )

                ATextField(
                    state = lastName,
                    label = stringResource(R.string.last_name_label),
                    placeholder = stringResource(R.string.last_name_placeholder),
                    modifier = Modifier.weight(1f),
                    //Il cognome viene da Google, quindi non deve essere modificato. Può capitare
                    //però che questo valore non esista, quindi il testo torna a essere modificabile
                    readOnly = gLastName.isNotBlank()
                )
            }

            //Altra riga per il peso e la data di nascita
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.md)
            ) {

                ADateField(
                    selectedDate = selectedDate,
                    onDate = { selectedDate = it },
                    label = stringResource(R.string.birth_date_label),
                    placeholder = stringResource(R.string.birth_date_placeholder),
                    modifier = Modifier.weight(1f),
                )

                //Campo dedicato alla scelta del peso
                ATextField(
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
                text = stringResource(R.string.complete_profile_button),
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
            CompleteProfilePage("mario.rossi@gmail.com", "Mario", "")
        }
    }
}