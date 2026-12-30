package com.pumpcraftstudio.ui.screens

import android.content.res.Configuration
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.pumpcraftstudio.ui.theme.PumpCraftStudioTheme
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import com.pumpcraftstudio.data.Avatar

private enum class ProfileImage { PHOTO, AVATAR  }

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
    //TODO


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