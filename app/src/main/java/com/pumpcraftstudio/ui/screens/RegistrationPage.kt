package com.pumpcraftstudio.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pumpcraftstudio.R
import com.pumpcraftstudio.ui.components.ATextButton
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
                modifier = Modifier.weight(1f),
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