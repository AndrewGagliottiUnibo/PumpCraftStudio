package com.pumpcraftstudio.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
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
import com.pumpcraftstudio.ui.components.AFilledButton
import com.pumpcraftstudio.ui.components.ALinkedTextButton
import com.pumpcraftstudio.ui.components.AOutlinedButton
import com.pumpcraftstudio.ui.components.ATextButton
import com.pumpcraftstudio.ui.components.AppPasswordField
import com.pumpcraftstudio.ui.components.AppTextField
import com.pumpcraftstudio.ui.structure.Margin
import com.pumpcraftstudio.ui.structure.Spacing
import com.pumpcraftstudio.ui.theme.PumpCraftStudioTheme

@Composable
fun LoginPage(modifier: Modifier = Modifier) {

    //Variabili usate per il login
    val email = rememberTextFieldState()
    val password = rememberTextFieldState()

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
    ) {
        //Massimi spazi di tutta la pagina per centrare il contenuto: se il contenuto non ci sta
        //si attiva la barra di scorrimento
        Column(
            modifier = modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .heightIn(min = maxHeight)
                .padding(
                    start = Spacing.xxl,
                    end = Spacing.xxl,
                    top = Margin.top,
                    bottom = Spacing.uxl
                ),
            verticalArrangement = Arrangement.spacedBy(Spacing.uxl)
        ) {

            //Dentro la pagina ho tutte le varie sezioni e parti della pagina
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(Spacing.lg)
            ) {
                //Box del logo dell'app, per ricreare l'effetto icona sospesa
                Box(
                    modifier = Modifier
                        .size(88.dp)
                        .background(
                            color = MaterialTheme.colorScheme.primary,
                            shape = MaterialTheme.shapes.extraLarge
                        ),
                    contentAlignment = Alignment.Center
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
                    text = stringResource(R.string.login_title),
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Text(
                    text = stringResource(R.string.login_subtitle),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }

            //Blocco dei campi di testo
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(Spacing.md)
            ) {
                //Etichetta Email
                //Rimando la creazione del campo E-mail alla funzione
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

                //Etichetta Password
                //Rimando alla funzione la creazione del campo della password, solo per migliorare
                //la leggibilità e incapsulare altrove la logica
                AppPasswordField(
                    state = password,
                    label = stringResource(R.string.password_label),
                    placeholder = stringResource(R.string.password_placeholder)
                )

                //Se la password viene dimenticata si rimanda al reset password
                ATextButton(
                    text = stringResource(R.string.login_forgot_password),
                    onClick = { /* TODO Reset Password */ },
                    modifier = Modifier.align(Alignment.End)
                )

                //Login button per gli account in locale
                AFilledButton(
                    text = stringResource(R.string.login_button),
                    onClick = { /* TODO Accesso con account locale */ },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            //Separatore per stile grafico
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(Spacing.md)
            ) {
                HorizontalDivider(
                    modifier = Modifier.weight(1f),
                    color = MaterialTheme.colorScheme.outlineVariant
                )

                Text(
                    text = stringResource(R.string.login_divider),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                HorizontalDivider(
                    modifier = Modifier.weight(1f),
                    color = MaterialTheme.colorScheme.outlineVariant
                )
            }

            //Login button per gli account google
            AOutlinedButton(
                text = stringResource(R.string.login_google),
                onClick = { /* TODO Accesso con Google */ },
                modifier = Modifier.fillMaxWidth(),
                icon = R.drawable.ic_google,
                isColored = true
            )

            //Spingo più in basso la sezione successiva
            Spacer(Modifier.weight(1f))

            //Link alla registrazione
            ALinkedTextButton(
                text = stringResource(R.string.login_no_account),
                link = stringResource(R.string.login_register),
                linkClick = {/* TODO registrazione in locale */ },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Preview(name = "Light", showSystemUi = true)
@Preview(name = "Dark", showSystemUi = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun LoginScreenPreview() {
    PumpCraftStudioTheme {
        Surface {
            LoginPage()
        }
    }
}
