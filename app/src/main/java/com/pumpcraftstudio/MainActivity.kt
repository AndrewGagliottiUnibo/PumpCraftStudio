package com.pumpcraftstudio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import com.pumpcraftstudio.data.UserPreferences
import com.pumpcraftstudio.navigation.AppNavHost
import com.pumpcraftstudio.navigation.LoginRoute
import com.pumpcraftstudio.navigation.TutorialRoute
import com.pumpcraftstudio.ui.theme.PumpCraftStudioTheme
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    //La prima schermata dell'app è inizialmente nulla perché non si sa ancora cosa bisogna caricare
    //sarà poi datastore ha dare l'indicazione e Compose richiama automaticamente la pagina corretta
    //tramite setContent.
    private var startDestination by mutableStateOf<Any?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {

        //Si richiama lo splash screen dalla libreria, prima di onCreate()
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        //Lo Splashscreen rimane attivo fino a quando non si sa quale schermata deve essere
        //caricata, si aspetta quindi il datastore
        splashScreen.setKeepOnScreenCondition { startDestination == null }
        val preferences = UserPreferences(applicationContext)

        //Controllo se nel datastore il tutorial è stato letto
        lifecycleScope.launch {
            val tutorialSeen = preferences.tutorialSeen.first()
            startDestination =
                if (tutorialSeen) {
                    LoginRoute
                } else {
                    TutorialRoute
                }
        }

        setContent {
            PumpCraftStudioTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    //Una volta capita quale schermata deve essere disegnata, il NavHost ne fa
                    //partire il disegno
                    startDestination?.let { start ->
                        AppNavHost(
                            startDestination = start,
                            onTutorialFinished = {
                                lifecycleScope.launch { preferences.setTutorialSeen() }
                            },
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                }
            }
        }
    }
}