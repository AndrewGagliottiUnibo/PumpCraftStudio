package com.pumpcraftstudio.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.pumpcraftstudio.ui.screens.CompleteProfilePage
import com.pumpcraftstudio.ui.screens.LoginPage
import com.pumpcraftstudio.ui.screens.PreviewPage
import com.pumpcraftstudio.ui.screens.RegistrationPage
import kotlinx.serialization.Serializable

//Per la navigazione, uso un object per tutorial e login perché nel ciclo di vita della app sono
//schermate che non ricevono dei dati per poter funzionare e sono fisse nel loro funzionamento.
//Tutorial al primo avvio
@Serializable
object TutorialRoute

//Pagina di Login
@Serializable
object LoginRoute

//Pagina di Registrazione
@Serializable
object RegistrationRoute

//Per la navigazione verso pagine che ricevono dati
//Completa profilo - Accesso effettuato con account Google+
@Serializable
data class CompleteProfileRoute(
    val email: String,
    val firstName: String,
    val lastName: String
)


//Creo la mappa di navigazione
@Composable
fun AppNavHost(
    //La prima schermata la si decide in base al contenuto di Datastore
    startDestination: Any,
    //Se il tutorial è finito, si salva il completamento così non si ripete ad ogni avvio
    onTutorialFinished: () -> Unit,
modifier: Modifier = Modifier,
navController: NavHostController = rememberNavController()
) {
    //NavHost che si occupa della gestione delle schermate e tiene traccia della pila di queste
    NavHost(
        navController = navController,
        //Prima schermata
        startDestination = startDestination,
        modifier = modifier
    ) {
        //Tutorial
        composable<TutorialRoute> {
            PreviewPage(
                onFinish = {
                    //Finito il tutorial, si passa al login
                    onTutorialFinished()
                    navController.navigate(LoginRoute) {
                        //Una volta visualizzato il tutorial, viene rimosso dalla pila di schermate
                        //presenti perché al primo avvio deve essere visualizzato solo e soltanto
                        //una volta. Premere indietro da Login chiuderà l'applicazione.
                        popUpTo<TutorialRoute> { inclusive = true }
                    }
                }
            )
        }

        //Login
        composable<LoginRoute> {
            LoginPage(
                onRegistration = { navController.navigate(RegistrationRoute) },
                onGoogleLogin = {
                    navController.navigate(
                        /* TODO Login reale con Google da implementare */
                        CompleteProfileRoute(
                            email = "test@gmail.com",
                            firstName = "Mario",
                            lastName = "Rossi"
                        )
                    )
                }
            )
        }

        //Registrazione
        composable<RegistrationRoute> {
            RegistrationPage(
                //Lo rimuovo dallo stack per evitare circoli viziosi, torno indietro
                onLogin = { navController.popBackStack() }
            )
        }

        //Completa profilo legge i dati in ingresso e poi compone la schermata: non passo la pagina
        //già pronta perché in caso di anomalie Android deve essere in grado di rigenerarla
        composable<CompleteProfileRoute> { backStackEntry ->
            val route: CompleteProfileRoute = backStackEntry.toRoute()
            CompleteProfilePage(
                gMail = route.email,
                gFirstName = route.firstName,
                gLastName = route.lastName
            )
        }
    }
}