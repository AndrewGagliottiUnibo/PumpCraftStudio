package com.pumpcraftstudio.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.pumpcraftstudio.R
import com.pumpcraftstudio.ui.components.AHeader
import com.pumpcraftstudio.ui.structure.Margin
import com.pumpcraftstudio.ui.structure.Spacing
import com.pumpcraftstudio.ui.theme.PumpCraftStudioTheme

//Chi effettua l'accesso con google dovrà fornire solamente data di nascita e peso, perché tutti
//gli altri dati vengono recuperati dal profilo Google
@Composable
fun CompleteProfilePage(
    gEmail: String,
    gFirstName: String,
    gLastName: String,
    modifier: Modifier = Modifier
){
    //Nome e cognome vengono forniti dall'account Google
    val firstName = rememberTextFieldState(initialText = gFirstName)
    val lastName = rememberTextFieldState(initialText = gLastName)
    val weight = rememberTextFieldState()
    val selectedDate by rememberSaveable { mutableStateOf<Long?>(null) }

    //Setto la struttura della pagina
    Column(
        verticalArrangement = Arrangement.spacedBy(Spacing.uxl),
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(
                start = Spacing.uxl,
                end = Spacing.xxl,
                top = Margin.top,
                bottom = Spacing.uxl
            )
    ) {
        //Intestazione usata senza il divisore
        AHeader(
            title = stringResource(R.string.complete_profile_title),
            subtitle = stringResource(R.string.complete_profile_subtitle),
            modifier = Modifier.fillMaxWidth()
        )

        //Mostro poi una piccola card che riporta quale account Google l'utente ha usato per
        //effettuare l'accesso
        // TODO


    }
}

@Preview(name = "Light", showSystemUi = true)
@Preview(name = "Dark", showSystemUi = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun RegistrationScreenPreview() {
    PumpCraftStudioTheme {
        Surface {
            CompleteProfilePage("mario.rossi@gmail.com", "Rossi", "Mario")
        }
    }
}