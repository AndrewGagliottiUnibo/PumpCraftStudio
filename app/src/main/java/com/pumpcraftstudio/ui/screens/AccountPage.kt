package com.pumpcraftstudio.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pumpcraftstudio.R
import com.pumpcraftstudio.data.Avatar
import com.pumpcraftstudio.data.Rewards
import com.pumpcraftstudio.ui.components.ADateField
import com.pumpcraftstudio.ui.components.AFilledButton
import com.pumpcraftstudio.ui.components.AOutlinedButton
import com.pumpcraftstudio.ui.components.APreferenceSwitch
import com.pumpcraftstudio.ui.components.ASliderSelector
import com.pumpcraftstudio.ui.components.ATextButton
import com.pumpcraftstudio.ui.components.ATextField
import com.pumpcraftstudio.ui.components.ATopBar
import com.pumpcraftstudio.ui.structure.Spacing
import com.pumpcraftstudio.ui.theme.PumpCraftStudioTheme

//Misure della immagine di profilo
private val ProfileImageSize = 112.dp
private val ProfileIconSize = 52.dp

//Misure della Row della email
private val EmailBoxHeight = 52.dp

//Misura dell'icona dei crediti
private val RewardCoinSize = 14.dp

//Tipi di immagine di profilo
private enum class ProfileImage { PHOTO, AVATAR }

@Composable
fun AccountPage(
    onBack: () -> Unit,
    onAvatarClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    //TODO - dati prelevati da firebase e room
    //i seguenti sono usati come test
    val firstName = rememberTextFieldState(initialText = "Mario")
    val lastName = rememberTextFieldState(initialText = "Rossi")
    var birthDate by rememberSaveable { mutableStateOf<Long?>(null) }
    val email = "mario.rossi@gmail.com"
    val isGoogleAccount = true
    val weight = 75.0
    val daysSinceLastWeightUpdate = 6

    //TODO - gestione preferenze in datastore
    val avatar = Avatar.PUPPY
    var profileImage by rememberSaveable { mutableStateOf(ProfileImage.AVATAR) }

    //TODO - gestione preferenze in datastore
    var isHealthConnected by rememberSaveable { mutableStateOf(false) }

    var showDeleteDialog by rememberSaveable { mutableStateOf(false) }

    //Contenuto della pagina
    Column(modifier = modifier.fillMaxSize()) {

        //Top bar di navigazione con titolo
        ATopBar(pageTitle = stringResource(R.string.account_title), onBack = onBack)

        //Contenuto scorrevole della pagina
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(
                    start = Spacing.xl,
                    end = Spacing.xl,
                    top = Spacing.lg,
                    bottom = Spacing.uxl
                ),

            verticalArrangement = Arrangement.spacedBy(Spacing.xxl)
        ) {

            //Immagine del profilo dell'utente
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(Spacing.md)
            ) {

                //Il contenitore della immagine di profilo
                Box(
                    modifier = Modifier
                        .size(ProfileImageSize)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    //Una foto profilo o è un avatar...
                    if (profileImage == ProfileImage.AVATAR) {
                        Image(
                            painter = painterResource(avatar.image),
                            contentDescription = stringResource(avatar.avatarName),
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        //...o è una immagine caricata dall'utente
                        //TODO - foto caricata dall'utente
                        Icon(
                            painter = painterResource(R.drawable.ic_user),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.size(ProfileIconSize)
                        )
                    }
                }

                //Selettore preferenza della foto profilo
                ASliderSelector(
                    options = listOf(
                        stringResource(R.string.account_photo),
                        stringResource(R.string.account_avatar)
                    ),
                    selectedIndex = profileImage.ordinal,
                    onSelected = { index -> profileImage = ProfileImage.entries[index] }
                )

                //A seconda del selettore, appare un testo dinamico che aiuta nella scelta
                if (profileImage == ProfileImage.AVATAR) {
                    ATextButton(
                        text = stringResource(R.string.account_choose_avatar),
                        onClick = onAvatarClick
                    )
                } else {
                    ATextButton(
                        text = stringResource(R.string.registration_add_photo),
                        onClick = { /* TODO - foto da galleria */ },
                        icon = R.drawable.ic_camera
                    )
                }
            }

            //Sezione dei dati personali
            Column(verticalArrangement = Arrangement.spacedBy(Spacing.md)) {
                Row(horizontalArrangement = Arrangement.spacedBy(Spacing.md)) {

                    //Campo destinato al nome
                    ATextField(
                        state = firstName,
                        label = stringResource(R.string.first_name_label),
                        placeholder = stringResource(R.string.first_name_placeholder),
                        modifier = Modifier.weight(1f),
                        keyboardOptions = KeyboardOptions(
                            capitalization = KeyboardCapitalization.Words,
                            imeAction = ImeAction.Next
                        )
                    )

                    //Campo destinato al cognome
                    ATextField(
                        state = lastName,
                        label = stringResource(R.string.last_name_label),
                        placeholder = stringResource(R.string.last_name_placeholder),
                        modifier = Modifier.weight(1f),
                        keyboardOptions = KeyboardOptions(
                            capitalization = KeyboardCapitalization.Words,
                            imeAction = ImeAction.Done
                        )
                    )
                }

                //Campo destinato alla data di nascita
                ADateField(
                    selectedDate = birthDate,
                    onDate = { birthDate = it },
                    label = stringResource(R.string.birth_date_label),
                    placeholder = stringResource(R.string.birth_date_placeholder)

                )

                //E-mail
                Column(verticalArrangement = Arrangement.spacedBy(Spacing.xs)) {

                    //Etichetta campo e-mail
                    Text(
                        text = stringResource(R.string.email_label),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    //Contenitore non modificabile della mail
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(EmailBoxHeight)
                            .background(
                                color = MaterialTheme.colorScheme.surfaceContainerHighest,
                                shape = MaterialTheme.shapes.medium
                            )
                            .padding(horizontal = Spacing.lg),
                        horizontalArrangement = Arrangement.spacedBy(Spacing.md),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        //Indirizzo e-mail
                        Text(
                            text = email,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            //Se una email è troppo lunga, viene troncata con dei puntini
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )

                        //Se l'email viene da Google viene indicato come promemoria all'utente
                        if (isGoogleAccount) {
                            Text(
                                text = stringResource(R.string.account_from_google),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                //Bottone per il salvataggio
                AFilledButton(
                    text = stringResource(R.string.account_save),
                    onClick = { /* TODO - update dati in room */ },
                    modifier = Modifier.fillMaxWidth(),
                    //Controllo che i campi di nome e cognome non siano vuoti. La data non bisogna
                    //controllarla per via del tipo di campo
                    isEnabled = firstName.text.isNotBlank() && lastName.text.isNotBlank()
                )
            }

            //Sezione dedicata al peso e all'aggiornamento del peso corporeo personale
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        shape = MaterialTheme.shapes.large
                    )
                    .padding(Spacing.lg),
                horizontalArrangement = Arrangement.spacedBy(Spacing.md),
                verticalAlignment = Alignment.CenterVertically
            ) {
                //Il peso registrato l'ultima volta
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(Spacing.xs)

                ) {
                    //Etichetta del peso
                    Text(
                        text = stringResource(R.string.account_weight),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    //Peso attuale registrato dall'utente
                    //TODO - controllo preferenza da datastore
                    Text(
                        text = stringResource(R.string.account_weight_value, weight),
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Text(
                        text = pluralStringResource(
                            R.plurals.account_weight_days,
                            daysSinceLastWeightUpdate,
                            daysSinceLastWeightUpdate
                        ),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                //Gestione modifica del peso
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(Spacing.sm)
                ) {

                    //Bottone per registrazione peso
                    AFilledButton(
                        text = stringResource(R.string.account_register_weight),
                        onClick = { /* TODO - logica registrazione peso */ }
                    )

                    //Promemoria di guadagno dei crediti se si registra il peso ogni settimana
                    Row(
                        modifier = Modifier
                            .background(
                                color = MaterialTheme.colorScheme.tertiaryContainer,
                                shape = CircleShape
                            )
                            .padding(
                                horizontal = Spacing.md,
                                vertical = Spacing.xs
                            ),
                        horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        //Icona moneta
                        Icon(
                            painter = painterResource(R.drawable.ic_coin),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.size(RewardCoinSize)
                        )

                        //Quanti crediti si guadagnano aggiornando il peso
                        Text(
                            text = stringResource(R.string.account_weight_reward, Rewards.WEIGHT),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                    }
                }
            }

            //Selettore di Health connect
            // TODO - La logica di preferenza si gestisce poi in Datastore e i dati in room
            APreferenceSwitch(
                title = stringResource(R.string.account_health_connect),
                hint = stringResource(R.string.account_health_connect_hint),
                isChecked = isHealthConnected,
                onChange = { isHealthConnected = it }
            )


            //Bottone per l'eliminazione del profilo
            Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {

                //Bottone eliminazione profilo
                AOutlinedButton(
                    text = stringResource(R.string.account_delete),
                    onClick = { showDeleteDialog = true },
                    modifier = Modifier.fillMaxWidth(),
                    icon = R.drawable.ic_delete,
                    isDangerous = true
                )

                //Sotto-etichetta del bottone
                Text(
                    text = stringResource(R.string.account_delete_note),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            //Gestione alert dialog per cancellazione profilo
            if (showDeleteDialog) {
                AlertDialog(
                    onDismissRequest = { showDeleteDialog = false },
                    title = { Text(stringResource(R.string.account_delete_title)) },
                    text = { Text(stringResource(R.string.account_delete_text)) },

                    //Cancello il profilo
                    confirmButton = {
                        TextButton(
                            onClick = {
                                // TODO - cancellazione account e dati in room
                                showDeleteDialog = false
                            },
                            colors = ButtonDefaults.textButtonColors(
                                contentColor = MaterialTheme.colorScheme.error
                            )
                        ) {
                            Text(stringResource(R.string.account_delete))
                        }
                    },

                    //Non cancello il profilo
                    dismissButton = {
                        TextButton(onClick = { showDeleteDialog = false }) {
                            Text(stringResource(R.string.cancel))
                        }
                    }
                )
            }
        }
    }
}


@Preview(name = "Light", showSystemUi = true)
@Preview(name = "Dark", showSystemUi = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun AccountPageScreenPreview() {
    PumpCraftStudioTheme {
        Surface {
            AccountPage(onBack = {}, onAvatarClick = {})
        }
    }
}