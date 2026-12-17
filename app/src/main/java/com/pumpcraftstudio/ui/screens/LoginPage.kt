package com.pumpcraftstudio.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedSecureTextField
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pumpcraftstudio.R
import com.pumpcraftstudio.ui.structure.Margin
import com.pumpcraftstudio.ui.structure.Spacing
import com.pumpcraftstudio.ui.theme.PumpCraftStudioTheme

@Composable
fun LoginPage(modifier: Modifier = Modifier) {

    //Variabili usate per il login
    val email = rememberTextFieldState()
    val password = rememberTextFieldState()
    var isPasswordVisible by rememberSaveable { mutableStateOf(false) }

    //Massimi spazi di tutta la pagina per centrare il contenuto
    Column(
        modifier = modifier
            .fillMaxSize()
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
                text = "Bentornato",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = "Effettua l'accesso per accedere all'area personale",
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
            Column(
                verticalArrangement = Arrangement.spacedBy(Spacing.xs)
            ) {
                Text(
                    text = "E-mail",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                //Campo di testo per la email
                OutlinedTextField(
                    state = email,
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text( "nome@esempio.com" ) },
                    leadingIcon = {
                        Icon(
                            painter = painterResource(R.drawable.ic_mail),
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                    },
                    lineLimits = TextFieldLineLimits.SingleLine,
                    //modifichiamo come appare la tastiera per garantire un input migliore
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email,
                        //modifico il tasto a destra, così si passa direttamente alla password
                        imeAction = ImeAction.Next
                    ),
                    //modifico come apparirà il testo a schermo mentre l'utente scrive
                    textStyle = MaterialTheme.typography.bodyLarge,
                    shape = MaterialTheme.shapes.medium,
                    //adatto il container in base a come si comporta l'utente
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                        focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                        focusedBorderColor = MaterialTheme.colorScheme.primary
                    )
                )
            }

            //Etichetta Password
            Column(
                verticalArrangement = Arrangement.spacedBy(Spacing.xs)
            ) {
                Text(
                    text = "Password",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                //Campo di testo per la password
                OutlinedSecureTextField(
                    state = password,
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text( "La tua password" ) },
                    leadingIcon = {
                        Icon(
                            painter = painterResource(R.drawable.ic_lock),
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                    },
                    //Icona occhio alla fine del campo della password
                    trailingIcon = {
                        IconButton(onClick =  { isPasswordVisible = !isPasswordVisible }) {
                            Icon(
                                painter = painterResource(
                                    if (!isPasswordVisible) { R.drawable.ic_visibility }
                                    else { R.drawable.ic_visibility_off }
                                ),
                                contentDescription =
                                    if (!isPasswordVisible) { "Mostra password" }
                                else { "Nascondi password" },
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    },
                    //Qui é il cambio di rotta rispetto alla visual transformation
                    textObfuscationMode =
                        if (!isPasswordVisible) { TextObfuscationMode.RevealLastTyped }
                    else { TextObfuscationMode.Visible },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password,
                        //modifico il tasto a destra, così si chiude la tastiera
                        imeAction = ImeAction.Done
                    ),
                    //modifico come apparirà il testo a schermo mentre l'utente scrive
                    textStyle = MaterialTheme.typography.bodyLarge,
                    shape = MaterialTheme.shapes.medium,
                    //adatto il container in base a come si comporta l'utente
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                        focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                        focusedBorderColor = MaterialTheme.colorScheme.primary
                    )
                )
            }

            //Se la password viene dimenticata si rimanda al reset password
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(onClick = { /* TODO Reset Password */ }) {
                    Text("Password dimenticata?")
                }
            }

            //Login button per gli account in locale
            Button(
                onClick = { /* TODO Accesso con account locale */},
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Text( "Accedi" )
            }

            //Separatore per stile grafico
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy( Spacing.md )
            ) {
                HorizontalDivider(
                    modifier = Modifier.weight(1f),
                    color = MaterialTheme.colorScheme.outlineVariant
                )

                Text(
                    text = "oppure",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                HorizontalDivider(
                    modifier = Modifier.weight(1f),
                    color = MaterialTheme.colorScheme.outlineVariant
                )
            }

            //Login button per gli account google
            Button(
                onClick = { /* TODO Accesso con Google */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                border = BorderStroke(
                    1.dp,
                    MaterialTheme.colorScheme.outlineVariant
                ),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = MaterialTheme.colorScheme.onSurface
                )
            ) {
                //Icona google e testo
                Icon(
                    painter = painterResource( R.drawable.ic_google ),
                    contentDescription = "Logo Google",
                    tint = Color.Unspecified,
                    modifier = Modifier.size(20.dp)
                )
                //Distanzio logo e testo
                Spacer( Modifier.width( Spacing.sm ))
                Text( "Accedi con Google" )
            }

            //Spingo più in basso la sezione successiva
            Spacer( Modifier.weight(1f) )

            //Link alla registrazione
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Non hai un Account?",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                TextButton(onClick = { /* TODO Registrazione in locale */ } ) {
                    Text(
                        text = "Registrati!",
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold)
                    )
                }
            }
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
