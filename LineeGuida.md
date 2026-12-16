# LINEE GUIDA PROGETTO PUMPCRAFTSTUDIO

## 1. Temi e argomenti coperti

- Android 14, Material 3, Jetpack Compose + Kotlin.
- Kotlin e Jetpack compose per la struttura base dell'app.
- Navigation.
- Autenticazione con Firebase.
- Room come database dell'app + Catalogo esercizi da API esterna (WGER + cache catalogo); garantire liberta' di creazione delle schede.
- Datastore per temi, avatar.
- Health Connect per gestione dati biometrici + progressi allenamenti (grafici)
- Gestione dati personali solo da pagina Profilo (collegamento Health Connect Si'/No e registrazione peso corporeo se non presente). Registrazione dati personali per: passi, calorie bruciate aggiornabili solo tramite Health Connect.
- Gamification: temi e avatar sbloccabili tramite PumpCrediti: ottenibili ad ogni obiettivo completato.
- Temi gratuiti: chiaro, scuro, sistema (gratis).
- Temi sbloccabili: Crimson Red (1 chiaro, 1 scuro), Midnight Purple (solo scuro), Forest Green (1 chiaro, 1 scuro), Grey Shade (solo chiaro), Yellow Sun (solo scuro), Basic White (solo chiaro) La scelta di un tema che funziona solo in light/dark mode invalida il cambio di tema chiaro/scuro/sistema.
- Avatar: Uomo, Donna (Gratis), Red Orb, Moon, Tree, Car, Sun.
- Scheda allenamento con esercizi che registra stato di Attiva, Disattiva nell'elenco schede. Possiede stato in corso, da eseguire e completata che si aggiorna quotidianamente, se attiva.
- Per i grafici usiamo Vico o Canvas.

## 2. Schermate

- *Caricamento*: logo app tramite Splash.
Al primo avvio mostrare tutorial app.
Login utente (o registrazione).
- *Tutorial*: mostrare e riassumere scopo app in qualche schermata (massimo 3 schermate). pulsanti di direzione (avanti/salta) e gesture per scorrere tutorial. Tutorial e info aggiuntive nelle impostazioni.
- *Login/Registrazione*: registrazione tramite e-mail e password oppure tramite dati account Google. Questo si fa per proteggere i dati dell'utente all'interno della applicazione. Firebase fornisce dati base (nome, e-mail), altre info vanno inserite dall'utente a mano, come nome, cognome, data di nascita e peso. La sessione deve rimanere valida anche offline (one time login). Gestire bene status login con account google.
Possibilita' di inserire una foto profilo personale.
Una volta inseriti qui i dati, possono essere solo modificabili dalla sezione *Profilo*.

- *Home page*: benvenuto in app, icona carrello in alto a destra, bottom bar di navigazione tramite icone Material(*Home*, *Schedario*, *Statistiche*, *Traguardi*,  *Profilo e Impostazioni*).
Schede preferite (massimo 3, poi bottone a sezione *Schedario*, inoltre per essere preferita deve essere anche attiva) oppure nessuna scheda in evidenza, bottone per andare alla sezione Schedario (se ne vuole attivare una disattivata, supponiamo sappiano usare l'app e sanno di dover andare nella sezione *Schedario*). Mostrare allenamento in corso se app crasha oppure utente chiude accidentalmente.
Tripla di card per obiettivi "Salute": Calorie bruciate, Passi, Allenamento giornaliero (riporta semplicemente fatto/non fatto e da' ok anche se solo traguardo passi).
Sincronizzazione smartwatch.
Saldo PumpCrediti, tasto sotto che riporta al negozio.

- *Schedario*: card che mostrano le schede registrate con filtri per ricerca. Toccare per aprire dettaglio scheda e modificare.
Filtri: Tutte, attive,  disattive (stato), Lower Body, Upper Body, Total Body, Libero (focus).
- *Scheda*: contiene dati su esercizi e tipologia. Nome scheda, Tipo scheda, Stato Scheda, Esercizi presenti (serie, ripetizioni, tempi di pausa e esecuzione, carico). Se aperta a seguito di un crash o chiusura, deve tenere traccia degli esercizi svolti fino all'interruzione.
Possibilita' di attivare e disattivare, modificare esercizi, duplicare scheda (creazione varianti da quella nuova), eliminare la scheda, aggiungere la scheda ai preferiti. Possibilita' di vedere nel dettaglio anche gli esercizi inseriti (card che estende informazioni) ma eliminabili o modificabili solo nell'editor.
- *Editor Scheda*: creazione scheda di allenamento con i seguenti campi: nome scheda, tipologia scheda, stato scheda, esercizi. Possibilita' di filtrare anche qui gli esercizi con le modalita' gia' citate. Per ciascun esercizio e' possibile inserire: serie, ripetizioni, carico usato, tempo di recupero, cadenza esecuzione (rapido, normale, lento) da cui si calcola poi il tempo di esecuzione totale dell'esercizio. Un esercizio puo' fare o meno parte di un circuito (esercizi eseguiti assieme senza riposo, eseguo una serie per ogni esercizio del circuito, poi riposo, poi riprendo).
Alcuni esercizi hanno esecuzione temporale, quindi cambiano i loro dettagli: tempo di esecuzione e note aggiuntive (es. aggiunta peso sulla schiena per i Plank).
- *Catalogo Esercizi*: gli esercizi si recuperano da un catalogo tramite API, che recuperano immagine, nome esercizi e muscoli coinvolti. ricerca esercizi per nome e filtri che riguardano muscoli o attrezzi. Possibilita' di vedere i dettagli dell'esercizio tramite card e di selezionarlo per poterlo aggiungere alla scheda. Dall'API i dati vengono scaricati, salvati e mostrati nella cache di Room, quindi e' necessario un primo download del catalogo. Successivamente gli esercizi fanno parte dell'app. Valutare altre soluzioni in corso d'opera. Gli esercizi possono essere filtrati per gruppi muscolari.
Nel dettaglio degli esercizi mostrare immagini, descrizione, muscoli coinvolti, attrezzi.
Se l'esercizio viene inserito in scheda mostrare anche il quantitativo di carico scelto.
Il catalogo vienhe scaricato una prima volta, poi l'aggiornamento da wger avviene tramite WorkManager (fare riferimento a Couritines e Intent). In caso di connessione interrotta accidentalmente, al ripristino si effettua una pull automatica, altrimenti l'app da se dovra' fare una pull ogni 7 gg per eventuali aggiornamenti.
- *Allenamento in corso*: scelta una scheda, si preme il pulsante di avvio allenamento. da qui, il programma tiene traccia della durata totale dell'allenamento (tempo reale). Si sceglie un esercizio della scheda e una volta premuto il pulsante FAB "Pronto" al centro dello schermo, l'esercizio parte. Ciclo temporale di cooldown iniziale di 5s, tempo esecuzione, tempo riposo. Dopo l'esecuzione, e' necessario confermare che si e' completata una serie per passare al recupero. Ogni cambio di fase di un esercizio viene contrassegnata da dei suoni acustici, più marcati ed evidenti quelli di fine serie e di fine esercizio. Se si vuole, si puo' uscire da un esercizio prima del previsto. Le azioni possibili sul telefono, durante una esecuzione, sono pausa, riprendi, salta o interrompi (si perde la serie in corso). Ad ogni serie, si salva subito il risultato in Room, se l'app va in background, usiamo una notifica per far vedere l'avanzamento dell'esercizio e un tasto "Apri" per poter confermare di aver completato una serie. La notifica permette di tornare all'esercizio in corso. I comandi funzionano anche dalla notifica tranne "Interrompi".
Un esercizio completato appare spuntato o barrato dall'elenco. Una volta terminato un allenamento, si potra' procedere a un riepilogo di fine allenamento.
- *Riepilogo allenamento*: al termine, appare subito la schermata di un premio guadagnato (fine allenamento), poi il riepilogo mostra i progressi e i dati registrati durante tutto l'allenamento. E' possibile inserire una foto opzionale per guadagnare ancora piu' crediti. L'immagine verra' salvata in galleria, se si vuole.
Terminato un allenamento, si riporta anche la sua durata totale reale (da Inizio allenamento a Termina allenamento).
- *Obiettivo raggiunto*: icona badge, crediti guadagnati e l'obiettivo raggiunto, tasto condividi (ispirato ai giochi di LinkedIn).

- *Statistiche e Dati Biometrici*: statistiche in cui si riportano grafici; allenamenti effettuati durante la settimana, progressi in termini di volume e numero di allenamenti nel tempo, carichi degli esercizi, calorie bruciate e andamento peso. Possibilita' di vedere i dati sia in visione settimanale che mensile.
Si riportano sostanzialmente: allenamento fatto si' o no, filtri di selezione per settimana e mese. Lettura di dati da Health Connect per importare dati mancanti.
**Da determinare** in corso d'opera come mostrare tutti i grafici dei singoli esercizi.

- *Traguardi*: la schermata mostra i traguardi giornalieri da raggiungere e 2 traguardi speciali:
    - Accesso Giornaliero: 10 crediti, giornaliero
    - Obiettivo calorico > 500 kcal: 30 crediti, giornaliero.
    - Allenamento completato: 30 crediti, giornaliero.
    - Foto post-workout: 10 crediti, giornaliero.
    - Passi giornalieri > 6000: 30 crediti, giornaliero.
    
    - Registrazione peso: 100 crediti, settimanale.
    - Collegamento dati biometrici: 500 crediti, one time.
Salvataggio progressi e crediti in Room. Mostrare giorni di attivita' consecutivi, bottone per accesso a negozio. Da adattare poi eventuali traguardi al sistema di misura imperiale.
- *Negozio*: articoli da comprare divisi per temi e avatar. Ogni tema costa 2000 crediti. Ogni avatar costa 500 crediti. In alto viene mostrato il saldo.

- *Impostazioni*: Diviso per sezioni, riporta
    - Generale: Account e informazioni personali, personalizzazione, rivedi tutorial. Da account e' possibile cancellare il profilo. Non chiediamo il sesso per via dei regolamenti GDPR che regolano la collezione di dati personali al solo scopo di funzionamento dell'app.
    - Permessi: collegamento wearable tramite Health Connect, notifiche.
    - Privacy e Info: Policy, Termini di utilizzo, Licenze, Contatti, Versione, Logout.
Nel profilo si mostrano nome, cognome, data di nascita, peso corporeo attuale, e-mail. Immagine profilo personalizzabile tramite foto o avatar.
In personalizzazione, si possono scegliere i temi, le unita' di misura da usare, gestione avvisi sonori on/off.

## 3. Diagrammi eventuali
Vedi cartella diagrams/

