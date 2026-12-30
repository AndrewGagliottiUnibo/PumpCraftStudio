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
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.pumpcraftstudio.ui.theme.PumpCraftStudioTheme
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import com.pumpcraftstudio.R
import com.pumpcraftstudio.data.Avatar
import com.pumpcraftstudio.ui.components.ADateField
import com.pumpcraftstudio.ui.components.ASliderSelector
import com.pumpcraftstudio.ui.components.ATextButton
import com.pumpcraftstudio.ui.components.ATextField
import com.pumpcraftstudio.ui.components.ATopBar
import com.pumpcraftstudio.ui.structure.Spacing

//Misure della immagine di profilo
private val ProfileImageSize = 112.dp
private val ProfileIconSize = 52.dp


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
    val weight = 75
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
                if(profileImage == ProfileImage.AVATAR) {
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