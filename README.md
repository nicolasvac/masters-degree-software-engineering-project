# Progetto del corso "Progettazione e validazione del software" A.A. 2025/2026

## Componenti del gruppo

- Nicolas Vaccari VR540917 (nicolas.vaccari@studenti.univr.it)
- Samuel Veronese VR542013 (samuel.veronese@studenti.univr.it)

## Come interpretare il documento

Questo documento vuole essere un documento in terza persona che mina a replicare un documento di requisiti semplificato.
Indica le direttive da seguire, l'organizzazione da impostare e le metodologie da utilizzare.
Per la parte dei test, è stato aggiunto un commento personale con alcune osservazioni da parte dei componenti del gruppo. 

## Scelta del progetto

Si è scelto la modalità di esecuzione numero 3, ovvero la gestione delle spedizioni con le seguenti funzionalità:

- API
    - creazione spedizioni
    - lista spedizioni
    - attiva/disattiva tracking
    - associazione device/spedizione
- WEB
    - creazione spedizioni
    - lista spedizioni
    - attiva/disattiva tracking
    - associazione device/spedizione

## Requisiti del progetto

I requisiti sono stati elaborati a partire dai file `requisiti.pdf` e `requisiti_spiegazioni.pdf` presenti nella repository, oltre ai chiarimenti forniti dal professore attraverso lo scambio di email.

### Requisiti utente

- Un utente di magazzino, dovrà essere in grado di visualizzare i dettagli completi di una spedizione, inclusi tutti i prodotti associati, il device (se presente), e tutte le informazioni relative;
- Un utente di magazzino, dovrà essere in grado di creare una spedizione di uno o più prodotti inserendo i dettagli necessari. Tutti i prodotti verranno inseriti all'interno in un unico pacco fisico che rappresenterà la spedizione;
- Un utente di magazzino, dovrà essere in grado di associare ad ogni spedizione un dispositivo di tracciamento dei dati che verrà inserito fisicamente all'interno del pacco della spedizione;
- Un utente di magazzino, dovrà essere in grado di visualizzare l'elenco completo delle spedizioni effettuate e da effettuare;
- Il sistema, per ogni spedizione con device associato, dovrà essere in grado di tenere traccia dello stato delle spedizioni attraverso l'elaborazione dei dati di tracciamento ricevuti dai device;
- Il sistema, una volta che la spedizione sarà consegnata, dovrà gestire il decommissioning del device e il relativo rientro nel pool dei device disponibili per l'associazione con una nuova spedizione;
- Il sistema non dovrà preoccuparsi della effettiva disponibilità fisica dei prodotti da spedire all'interno dell'ubicazione del magazzino;

### Requisiti di sistema

#### Requisiti funzionali

- Il sistema dovrà proteggere la visualizzazione dei dati sulle spedizioni e la loro creazione/modifica attraverso un sistema di autenticazione che prevederà l'identificazione dei soli utenti autorizzati;
- Il sistema dovrà esporre un servizio che consentirà ad un membro dello staff di magazzino di visualizzare l'elenco delle spedizioni, potendo filtrare per data di spedizione, stato del tracciamento, device associato, prodotto, e cliente finale ricevente della spedizione;
- Il sistema dovrà esporre una pagina web che consenta ad un membro dello staff di magazzino di visualizzare i dettagli completi di una spedizione, includendo tutte le informazioni: identificativo, cliente finale, indirizzo di destinazione, data prevista, data di consegna (se presente), stato, note, lista completa dei prodotti con relative quantità, device associato (se presente), stato del tracking, e date di creazione e aggiornamento;
- Il sistema dovrà esporre un servizio che consentirà ad un membro dello staff di magazzino di catalogare una nuova spedizione collegando prodotto e quantità con il relativo cliente finale che riceverà la spedizione, verificando che i dati inseriti siano corretti;
- Il sistema dovrà esporre un servizio che consentirà ad un membro dello staff di magazzino, una volta che la spedizione sarà creata, di associare al massimo 1 device tra quelli con lo stato "ready";
- Il sistema dovrà esporre un servizio che consentirà ad un membro dello staff di magazzino, in un qualsiasi momento durante l'arco di vita della spedizione (ad esclusione delle spedizioni già consegnate), di sostituire il device associato alla spedizione (effettuando di fatto un decommissioning) con un altro device tra il pool di quelli con lo stato "ready";
- Il sistema dovrà esporre un servizio che consentirà ad un membro dello staff di magazzino, una volta che la spedizione sarà consegnata fisicamente, di cambiare lo stato della spedizione in "consegnata" ed effettuare il decommissioning del device contenuto nel pacco;

#### Requisiti non funzionali

- Il sistema dovrà essere testato, convalidato e consegnato entro e non oltre il 28 gennaio 2026;
- Il sistema dovrà essere sviluppato seguendo le nomenclature dello standard Java, con codice e database in lingua Inglese ad eccezione dei dati di test che dovranno essere scritti in Italiano;
- Il sistema una volta inserito in produzione, esclusi difetti hardware, dovrà garantire un uptime del 99.90%;
- Il sistema dovrà essere sviluppato utilizzando SpringBoot, RestAssured, Selenium, Thymeleaf, Tailwind, JUnit, Java JDK 17 e Gradle;
- Il sistema dovrà essere sviluppato seguendo un design architetturale MVC, seguendo le logiche di funzionamento di SpringBoot;
- Il sistema dovrà essere collegatoad un database SQL supportato da JPA e SpringBoot-JPA;
- Il sistema dovrà avviarsi localmente su una qualsiasi postazione di sviluppo Windows, Linux o MacOS che supporti Java 17 + Gradle con dati di test sulla porta 8080;
- I servizi esposti dal sistema tramite API dovranno rispettare il pattern tecnologico "REST" e "CRUD API" e essere scritti in formato JSON;
- Lo scambio di informazioni tra il sistema e i componenti esterni dovrà avvenire tramite protocollo HTTP o HTTPS;
- Il sistema dovrà essere in grado di certificare e garantire che i dati in arrivo dai devices siano autentici e che non siano stati compromessi in alcun modo;
- Il sistema dovrà avere test autonomi di accettazione per ogni scenario descritto nei requisiti, sia per la parte API che per la parte WEB;
- I test per la parte WEB scritti con Selenium dovranno utilizzare il pattern "Page Object Model";
- Il sistema dovrà avere test autonomi unit con una code coverage pari o superiore al 80%;
- Il sistema dovrà essere state-less, al fine di poterlo deployare e scalare orizzontalmente su molteplici server di produzione on-premise o ambiente cloud;
- Il sistema dovrà essere interoperabile con le altre modalità di esecuzione del progetto del corso, attraverso la costruzione di interfacce e dati di mock;
- Tutte le operazioni effettuate dal sistema o eventuali errori riscontrati, dovranno essere registrate in modalità append su un file di log strutturato, compreso di timestamp al millisecondo;
- Tutta la gestione degli errori da parte del sistema sia prevista che imprevista, dovrà essere gestita attraverso l'uso delle eccezioni Java, creandone di custom dove opportuno.

#### Requisiti fuori scope dal progetto scelto e implementati con dati di Mock

- Censimento anagrafiche clienti, censimento anagrafiche staff, configurazione ruoli e permessi;
- Autenticazione e riconoscimento utilizzatori del sistema;
- Acquisto, provisioning, decommissioning e cambio di configurazione dei device fisici per il tracking;
- Ricezione, visualizzazione, verifica, certificazione e acknowledgment dei dati in entrata verso il sistema provenienti dai device;
- Visualizzazione della singola spedizione con relativa posizione sulla mappa gps attraverso il tracciamento da parte del cliente finale;

## Scenari di funzionamento

Gli scenari sono elicitati con le seguenti 4 indicazioni:
- Assunzione iniziale, viene spiegato il contesto in cui è ambientato lo scenario e le entità che dovranno interagire con il sistema;
- Normale esecuzione, viene spiegato il normale flusso necessario per terminare lo scenario, supponendo che tutti i pre-requisiti e controlli vadano a buon fine;
- Esecuzione errata, un elenco di tutti gli errori che possono comparire (dove con errori si intendono non rispetto dei pre-requisiti, Failures e Faults) e come il sistema deve comportarsi al presentarsi dell'errore;
- Stato finale del sistema, una descrizione dello stato di ogni entità presente nello scenario e del sistema supponendo che lo scenario abbia seguito la normale esecuzione andando a buon fine. 

### 1. Visualizzare l'elenco delle spedizioni

#### Assunzione iniziale

Il sistema contiene già una o più spedizioni create in precedenza, alcune delle quali possono avere un device associato e altre no. Le spedizioni possono trovarsi in diversi stati (daConsegnare, consegnata) e possono avere il tracking attivo o disattivo.

#### Normale esecuzione

Un membro dello staff di magazzino accede alla sezione dedicata alla visualizzazione dell'elenco delle spedizioni. Il sistema presenta inizialmente tutte le spedizioni presenti nel database. L'utente può applicare filtri per restringere la visualizzazione in base a: data di spedizione (intervallo di date), stato del tracciamento (attivo/disattivo), device associato (selezionando un device specifico), prodotto (nome o codice prodotto), e cliente finale ricevente (nome). I filtri possono essere combinati tra loro. Il sistema presenta i risultati in formato tabellare con le informazioni principali di ogni spedizione.

#### Esecuzione errata

| Entità che provoca l'errore | Errore | Conseguenze / reazione del sistema |
|----------------------------|--------|-----------------------------------|
| Utente di magazzino | L'utente non è autenticato o non ha i permessi necessari per visualizzare le spedizioni | Il sistema reindirizza l'utente alla pagina di login e mostra un messaggio di errore che indica la necessità di autenticazione |
| Utente di magazzino | I filtri inseriti dall'utente non corrispondono a nessuna spedizione presente nel sistema | Il sistema mostra un messaggio informativo che indica che non sono state trovate spedizioni corrispondenti ai criteri di ricerca, mantenendo comunque visibili i filtri applicati per permettere all'utente di modificarli |
| Utente di magazzino | La data di inizio dell'intervallo di ricerca è successiva alla data di fine | Il sistema mostra un messaggio di errore che indica che l'intervallo di date non è valido e richiede la correzione delle date prima di procedere con la ricerca |
| Sistema | Il sistema non riesce a recuperare i dati dal database | Il sistema mostra un messaggio di errore generico che indica un problema temporaneo e suggerisce di riprovare più tardi |


#### Stato finale del sistema

L'utente rimane autenticato nel sistema. L'elenco delle spedizioni viene visualizzato correttamente secondo i filtri applicati (o tutte le spedizioni se nessun filtro è stato applicato). I filtri applicati rimangono visibili e modificabili. Il sistema mantiene lo stato di tutte le spedizioni invariato rispetto a prima della visualizzazione.

### 2. Visualizzare i dettagli completi di una spedizione

#### Assunzione iniziale

Il sistema contiene già una o più spedizioni create in precedenza. Un membro dello staff di magazzino ha individuato una spedizione specifica dalla lista delle spedizioni e desidera visualizzarne tutti i dettagli completi.

#### Normale esecuzione

Un membro dello staff di magazzino accede alla pagina di dettaglio di una spedizione selezionata, ad esempio cliccando sul pulsante "Dettagli" nella lista delle spedizioni o inserendo direttamente l'identificativo della spedizione. Il sistema presenta una pagina web completa con tutte le informazioni relative alla spedizione: identificativo univoco della spedizione, cliente finale ricevente (nome, indirizzo, città, contatti), indirizzo di destinazione completo, data prevista per la spedizione, data di consegna (se la spedizione è già stata consegnata), stato corrente della spedizione (da consegnare o consegnata), note aggiuntive (se presenti), lista completa dei prodotti inclusi nella spedizione con codice prodotto, nome prodotto, descrizione e quantità per ciascun prodotto, device associato (se presente) con identificativo e stato, stato del tracking (attivo o disattivo), data e ora di creazione della spedizione, data e ora dell'ultimo aggiornamento. La pagina presenta le informazioni in modo chiaro e organizzato, facilitando la lettura e la comprensione di tutti i dettagli.

#### Esecuzione errata

| Entità che provoca l'errore | Errore | Conseguenze / reazione del sistema |
|----------------------------|--------|-----------------------------------|
| Utente di magazzino | L'utente non è autenticato o non ha i permessi necessari per visualizzare i dettagli delle spedizioni | Il sistema reindirizza l'utente alla pagina di login e mostra un messaggio di errore che indica la necessità di autenticazione |
| Utente di magazzino | L'identificativo della spedizione inserito o selezionato non esiste nel sistema | Il sistema mostra un messaggio di errore che indica che la spedizione non è stata trovata e suggerisce di verificare l'identificativo o tornare alla lista delle spedizioni |
| Sistema | Il sistema non riesce a recuperare i dati della spedizione dal database | Il sistema mostra un messaggio di errore generico che indica un problema temporaneo e suggerisce di riprovare più tardi, registrando l'errore nei log di sistema |


#### Stato finale del sistema

L'utente rimane autenticato nel sistema. La pagina di dettaglio della spedizione viene visualizzata correttamente con tutte le informazioni richieste. L'utente può navigare dalla pagina di dettaglio ad altre sezioni del sistema (ad esempio tornare alla lista delle spedizioni, associare un device, o modificare la spedizione se consentito). Il sistema mantiene lo stato di tutte le spedizioni invariato rispetto a prima della visualizzazione. Tutte le informazioni visualizzate sono accurate e aggiornate al momento della visualizzazione.

### 3. Creare una nuova spedizione

#### Assunzione iniziale

Un membro dello staff di magazzino ha a disposizione le informazioni necessarie per creare la spedizione: uno o più prodotti da spedire con le relative quantità,  indirizzo di destinazione completo, i dettagli del cliente finale ricevente (nome), e la data prevista per la spedizione. Il sistema contiene già le anagrafiche dei clienti e dei prodotti.

#### Normale esecuzione

L'utente di magazzino accede alla sezione dedicata alla creazione di una nuova spedizione. Il sistema presenta un form che richiede l'inserimento dei seguenti dati: cliente finale ricevente (selezione da un elenco), uno o più prodotti con le relative quantità, indirizzo di destinazione completo, data prevista per la spedizione, e eventuali note aggiuntive. L'utente compila tutti i campi obbligatori e conferma la creazione. Il sistema verifica che tutti i dati inseriti siano corretti e completi: valida l'esistenza del cliente, l'esistenza dei prodotti, che le quantità siano numeri positivi, e che la data di spedizione sia valida e non nel passato. Se tutte le validazioni passano, il sistema crea la nuova spedizione con uno stato "da consegnare" e senza device associato. Il sistema mostra un messaggio di conferma all'utente indicando che la spedizione è stata creata con successo e assegna un identificativo univoco alla spedizione.

#### Esecuzione errata

| Entità che provoca l'errore | Errore | Conseguenze / reazione del sistema |
|----------------------------|--------|-----------------------------------|
| Utente di magazzino | L'utente non è autenticato o non ha i permessi necessari per creare spedizioni | Il sistema reindirizza l'utente alla pagina di login e mostra un messaggio di errore |
| Utente di magazzino | Il cliente finale inserito non esiste nel sistema o il codice cliente non è valido | Il sistema mostra un messaggio di errore specifico che indica che il cliente selezionato non è valido e richiede la correzione |
| Utente di magazzino | Uno o più prodotti inseriti non esistono nel sistema o i codici prodotto non sono validi | Il sistema mostra un messaggio di errore che elenca i prodotti non validi e richiede la correzione |
| Utente di magazzino | Le quantità inserite per uno o più prodotti non sono valide (valori negativi, zero, o non numerici) | Il sistema mostra un messaggio di errore che indica quali prodotti hanno quantità non valide e richiede la correzione |
| Utente di magazzino | La data di spedizione inserita è nel passato o non è in un formato valido | Il sistema mostra un messaggio di errore che indica che la data non è valida e richiede la correzione |
| Utente di magazzino | Uno o più campi obbligatori non sono stati compilati | Il sistema mostra un messaggio di errore che elenca i campi mancanti e richiede il completamento del form |
| Sistema | Il sistema non riesce a salvare la spedizione nel database | Il sistema mostra un messaggio di errore generico che indica un problema temporaneo e suggerisce di riprovare. |


#### Stato finale del sistema

L'utente rimane autenticato nel sistema. Una nuova spedizione è stata creata nel database con uno stato "da consegnare", senza device associato, e con il tracking disattivato di default. La spedizione è visibile nell'elenco delle spedizioni e può essere modificata o associata a un device. Tutti i dati della spedizione sono stati salvati correttamente e sono disponibili per le successive operazioni.

### 4. Associare un device a una spedizione

#### Assunzione iniziale

Esiste almeno una spedizione creata nel sistema con stato diverso da "consegnata" che non ha ancora un device associato. Il sistema contiene almeno un device con stato "ready" disponibile per l'associazione. L'utente di magazzino ha individuato la spedizione alla quale desidera associare un device.

#### Normale esecuzione

L'utente di magazzino accede alla pagina di dettaglio della spedizione selezionata. Il sistema presenta l'elenco dei device disponibili con stato "ready" che possono essere associati alla spedizione. L'utente seleziona un device dall'elenco e conferma l'associazione. Il sistema verifica che la spedizione non abbia già un device associato, che il device selezionato abbia effettivamente lo stato "ready", e che la spedizione non sia già stata consegnata. Se tutte le verifiche passano, il sistema associa il device alla spedizione, cambia lo stato del device da "ready" a "inUse", e mostra un messaggio di conferma all'utente indicando che l'associazione è avvenuta con successo. Il sistema attiva automaticamente il tracking per la spedizione.

#### Esecuzione errata

| Entità che provoca l'errore | Errore | Conseguenze / reazione del sistema |
|----------------------------|--------|-----------------------------------|
| Utente di magazzino | L'utente non è autenticato o non ha i permessi necessari per associare device alle spedizioni | Il sistema reindirizza l'utente alla pagina di login e mostra un messaggio di errore |
| Utente di magazzino | La spedizione selezionata ha già un device associato | Il sistema mostra un messaggio di errore che indica che la spedizione ha già un device associato e suggerisce di sostituirlo se necessario, oppure di selezionare un'altra spedizione |
| Utente di magazzino | La spedizione selezionata è già stata consegnata | Il sistema mostra un messaggio di errore che indica che non è possibile associare un device a una spedizione già consegnata |
| Utente di magazzino | Il device selezionato non ha lo stato "ready" | Il sistema mostra un messaggio di errore che indica che il device selezionato non è disponibile per l'associazione e mostra solo i device con stato "ready" |
| Sistema | Non ci sono device disponibili con stato "ready" nel sistema | Il sistema mostra un messaggio informativo che indica che al momento non ci sono device disponibili e suggerisce di attendere che alcuni device vengano decommissionati e tornino disponibili |
| Sistema | Il sistema non riesce a salvare l'associazione nel database | Il sistema mostra un messaggio di errore generico che indica un problema temporaneo e suggerisce di riprovare, mantenendo lo stato invariato sia della spedizione che del device |


#### Stato finale del sistema

L'utente rimane autenticato nel sistema. La spedizione selezionata ha ora un device associato. Il device associato ha cambiato stato da "ready" a "inUse" e non è più disponibile per altre associazioni. La spedizione può ora essere tracciata attraverso i dati provenienti dal device associato. Il tracking della spedizione viene attivato automaticamente.

### 5. Sostituire il device associato a una spedizione

#### Assunzione iniziale

Esiste una spedizione nel sistema che ha già un device associato e che non è ancora stata consegnata (stato "daConsegnare"). Il sistema contiene almeno un device con stato "ready" disponibile per la sostituzione. L'utente ha selezionato la spedizione alla quale desidera sostituire il device.

#### Normale esecuzione

L'utente di magazzino accede alla pagina di dettaglio della spedizione selezionata e seleziona l'opzione per sostituire il device associato. Il sistema presenta l'elenco dei device disponibili con stato "ready" che possono essere associati alla spedizione, escludendo il device attualmente associato. L'utente seleziona un nuovo device dall'elenco e conferma la sostituzione. Il sistema verifica che la spedizione abbia effettivamente un device associato, che la spedizione non sia già stata consegnata, e che il nuovo device selezionato abbia lo stato "ready". Se tutte le verifiche passano, il sistema effettua il decommissioning del device attualmente associato (cambiando il suo stato da "inUse" a "ready" pronto per essere associato a nuova spedizione), associa il nuovo device alla spedizione (cambiando il suo stato da "ready" a "inUse"), e mostra un messaggio di conferma all'utente indicando che la sostituzione è avvenuta con successo. Il sistema mantiene attivo il tracking se era già attivo.

#### Esecuzione errata

| Entità che provoca l'errore | Errore | Conseguenze / reazione del sistema |
|----------------------------|--------|-----------------------------------|
| Utente di magazzino | L'utente non è autenticato o non ha i permessi necessari per sostituire device nelle spedizioni | Il sistema reindirizza l'utente alla pagina di login e mostra un messaggio di errore |
| Utente di magazzino | La spedizione selezionata non ha un device associato | Il sistema mostra un messaggio di errore che indica che la spedizione non ha un device da sostituire e suggerisce di associare un device se necessario |
| Utente di magazzino | La spedizione selezionata è già stata consegnata | Il sistema mostra un messaggio di errore che indica che non è possibile sostituire il device di una spedizione già consegnata |
| Utente di magazzino | Il nuovo device selezionato non ha lo stato "ready" | Il sistema mostra un messaggio di errore che indica che il device selezionato non è disponibile per l'associazione e mostra solo i device con stato "ready" |
| Utente di magazzino | Il nuovo device selezionato è lo stesso device già associato alla spedizione | Il sistema mostra un messaggio di errore che indica che il device selezionato è già associato alla spedizione e richiede la selezione di un device diverso |
| Sistema | Non ci sono device disponibili con stato "ready" nel sistema oltre a quello già associato | Il sistema mostra un messaggio informativo che indica che al momento non ci sono altri device disponibili per la sostituzione |
| Sistema | Il sistema non riesce a salvare le modifiche nel database | Il sistema mostra un messaggio di errore generico che indica un problema temporaneo e suggerisce di riprovare, mantenendo lo stato invariato sia della spedizione che dei device |


#### Stato finale del sistema

L'utente rimane autenticato nel sistema. La spedizione selezionata ha ora il nuovo device associato al posto di quello precedente. Il device precedentemente associato ha cambiato stato da "inUse" a "ready" ed è tornato nel pool dei device da associare a una nuova spedizione. Il nuovo device associato ha cambiato stato da "ready" a "inUse" e non è più disponibile per altre associazioni. Il tracking della spedizione rimane attivo se lo era già.

### 6. Cambiare lo stato di una spedizione in "consegnata" e decommissioning del device

#### Assunzione iniziale

Esiste una spedizione nel sistema che ha un device associato e che è stata fisicamente consegnata al cliente finale. La spedizione ha uno stato diverso da "consegnata". L'utente di magazzino ha ricevuto conferma della consegna fisica della spedizione e desidera aggiornare lo stato nel sistema.

#### Normale esecuzione

L'utente di magazzino accede alla pagina di dettaglio della spedizione consegnata e seleziona l'opzione per cambiare lo stato in "consegnata". Il sistema verifica che la spedizione non sia già nello stato "consegnata" e che abbia un device associato. L'utente conferma l'operazione, eventualmente inserendo la data di consegna se richiesta. Il sistema cambia lo stato della spedizione da "daConsegnare" a "consegnata", effettua il decommissioning del device associato cambiando il suo stato da "inUse" a "ready", disattiva il tracking della spedizione, e mostra un messaggio di conferma all'utente indicando che lo stato è stato aggiornato e il device è stato decommissionato con successo. Il sistema può anche registrare la data e l'ora della consegna.

#### Esecuzione errata

| Entità che provoca l'errore | Errore | Conseguenze / reazione del sistema |
|----------------------------|--------|-----------------------------------|
| Utente di magazzino | L'utente non è autenticato o non ha i permessi necessari per cambiare lo stato delle spedizioni | Il sistema reindirizza l'utente alla pagina di login e mostra un messaggio di errore |
| Utente di magazzino | La spedizione selezionata è già nello stato "consegnata" | Il sistema mostra un messaggio informativo che indica che la spedizione è già stata marcata come consegnata e non è necessaria alcuna modifica |
| Utente di magazzino | La spedizione selezionata non ha un device associato | Il sistema mostra un messaggio di avviso che indica che la spedizione non ha un device associato, ma permette comunque di cambiare lo stato in "consegnata" senza effettuare il decommissioning di alcun device |
| Sistema | Il sistema non riesce a salvare le modifiche nel database | Il sistema mostra un messaggio di errore generico che indica un problema temporaneo e suggerisce di riprovare, mantenendo lo stato invariato sia della spedizione che del device |
| Sistema | Il sistema non riesce a effettuare il decommissioning del device | Il sistema mostra un messaggio di errore specifico che indica che lo stato della spedizione è stato aggiornato ma il decommissioning del device non è stato completato, suggerendo di riprovare l'operazione di decommissioning separatamente |


#### Stato finale del sistema

L'utente rimane autenticato nel sistema. La spedizione selezionata ha ora lo stato "consegnata" e non può più essere modificata o associata a nuovi device. Se la spedizione aveva un device associato, il device ha cambiato stato da "inUse" a "ready" ed è ora di nuovo disponibile per essere associato a una nuova spedizione. Il tracking della spedizione è stato disattivato. La data di consegna è stata registrata nel sistema. La spedizione è visibile nell'elenco delle spedizioni con il nuovo stato.

### 7. Cancellazione di una spedizione non ancora consegnata

#### Assunzione iniziale

Esiste una spedizione nel sistema che non è ancora stata consegnata (stato "daConsegnare"). La spedizione può avere o meno un device associato. L'utente di magazzino ha individuato la spedizione che desidera cancellare e ha confermato che la cancellazione è necessaria.

#### Normale esecuzione

L'utente di magazzino accede alla pagina di dettaglio della spedizione selezionata e seleziona l'opzione per cancellare la spedizione. Il sistema verifica che la spedizione non sia già stata consegnata e richiede una conferma esplicita all'utente per procedere con la cancellazione. L'utente conferma l'operazione. Il sistema verifica che la spedizione abbia effettivamente uno stato diverso da "consegnata". Se la spedizione ha un device associato, il sistema effettua il decommissioning del device cambiando il suo stato da "inUse" a "ready". Il sistema elimina la spedizione dal database e mostra un messaggio di conferma all'utente indicando che la spedizione è stata cancellata con successo.

#### Esecuzione errata

| Entità che provoca l'errore | Errore | Conseguenze / reazione del sistema |
|----------------------------|--------|-----------------------------------|
| Utente di magazzino | L'utente non è autenticato o non ha i permessi necessari per cancellare le spedizioni | Il sistema reindirizza l'utente alla pagina di login e mostra un messaggio di errore |
| Utente di magazzino | La spedizione selezionata è già stata consegnata | Il sistema mostra un messaggio di errore che indica che non è possibile cancellare una spedizione già consegnata |
| Utente di magazzino | La spedizione selezionata non esiste nel sistema o è già stata cancellata | Il sistema mostra un messaggio di errore che indica che la spedizione non è stata trovata o è già stata eliminata |
| Sistema | Il sistema non riesce a eliminare la spedizione dal database | Il sistema mostra un messaggio di errore generico che indica un problema temporaneo e suggerisce di riprovare, mantenendo lo stato invariato della spedizione |
| Sistema | Il sistema non riesce a effettuare il decommissioning del device associato alla spedizione | Il sistema mostra un messaggio di errore specifico che indica che la cancellazione della spedizione non è stata completata a causa di un problema con il decommissioning del device, suggerendo di riprovare l'operazione |

#### Stato finale del sistema

L'utente rimane autenticato nel sistema. La spedizione selezionata è stata eliminata dal database e non è più visibile nell'elenco delle spedizioni. Se la spedizione aveva un device associato, il device ha cambiato stato da "inUse" a "ready" ed è ora disponibile per essere associato a una nuova spedizione. La cancellazione è stata registrata nei log di sistema. Il sistema mantiene l'integrità dei dati e non ci sono riferimenti orfani alla spedizione cancellata.


## Design e interfacce comuni

Come esplicitato dai requisiti, l'architettura del progetto si basa sulle funzionalità offerte da spring boot in modalità MVC.

Abbiamo quindi:
- I controller, dove ogni controller che contiene tutti i servizi esposti (gestendo input e output inviato) agli utilizzatori finali, sia in modalità API che WEB. I controller sono sviluppati nel package `it.univr.track.controller`;
- I modelli, dove ogni modello rappresenta una entità logica da memorizzare a database come Utenti, Spedizioni, Ruoli, ... . I modelli sono sviluppati nel package `it.univr.track.entity`;
- I repository, dove ogni repository collega il modello alla corrispondente sorgente dati SQL e fornisce metodi per interrogare i dati ritornando istanze di modelli. I repository sono sviluppati nel package `it.univr.track.repository`;
- I servizi, dove ogni servizio ha la responsabilità di occuparsi delle determinate business logic (BloC) che riguardano il sistema. Fungono da collante tra i controller e i repository e sono sviluppati nel package `it.univr.track.service`;
- Le eccezioni personalizzate, per la gestione degli errori sviluppate nel package `it.univr.track.exception`;
- Le viste, sviluppate attraverso codice HTML/CSS/Javascript e l'utilizzo della libreria Thymeleaf per popolare i dati delle viste a partire dai controller e inviarle all'utente renderizzate. Le viste vengono sviluppate all'interno di `src/main/resources`:
- I test, sviluppati con Selenium per la parte web nel package `it.univr.track.web` e con RestAssured per la parte api nel package `it.univr.track.api` all'interno di `src/test`;

### Interfacce comuni

Al fine di sviluppare il progetto e vederlo operativo, sarà necessario mockare o implementare in maniera custom:
- Il sistema di autenticazione e identificazione degli utenti, con la relativa gestione della sessione;
- I campi mancanti nei modelli `Device`, `UserRegistered`;
- Eventuali repository o servizi collegati ai modelli mockati;

## Testing & coverage

I test dovranno coprire tutti gli scenari descritti sia in formato API che in formato WEB.
Per ogni scenario di test, dovranno essere generati il rispettivo file di test API e file di test WEB, e al loro interno contenere una funzione di test per ogni possibilità dello scenario.
Gli unit test sono da considerarsi whitebox.
I test web e api sono da considerarsi integration tests eseguiti in modalità blackbox basati sulla descrizione degli scenari.
La libreria JaCoCo produrrà un report di coverage in modalità Statement coverage e in modalità Branch coverage.


### UNIT

Come da requisiti, i test dovranno essere sviluppati in `it.univr.track.tests` con l'utilizzo della libreria JUnit.
Per gli unit test, si dovranno testare solamente i servizi che sono effettivamente implementati nella parte di progetto, escludendo i provider mockati creati ad hoc solamente per simulare gli scenari.

### WEB

Come da requisiti, i test dovranno essere sviluppati in `it.univr.track.tests.web` con l'utilizzo della libreria Selenium.
Ogni test dovrà estendere `it.univr.track.tests.web.AbstractWebTest`, dove dovranno essere implementati eventuali metodi comuni a tutti i test.
All'interno del test ogni metodo dovrà ottenere dinamicamente il proprio webDriver in base al browser disponibile nel host.
Ogni metodo di test dovrà utilizzare dei "Page Object Model" (maggiori informazioni disponibili nella documentazione ufficiale di Selenium https://www.selenium.dev/documentation/test_practices/encouraged/page_object_models/) che dovranno essere sviluppati all'interno di `it.univr.track.web.objects` ed estendere `it.univr.track.web.objects.AbstractPageObject` dove dovranno essere implementati eventuali metodi comuni a tutti gli oggetti PageObject.
Per modernizzare lo sviluppo dei test, verrà utilizzata l'integrazione `selenium-jupiter` disponibile qui https://github.com/bonigarcia/selenium-jupiter .

#### Osservazioni

I test web si sono rilevati essere i più complicati. Alcuni test, nonostante la loro correttezza, si sono rivelati essere "flaky" (fragili), per fattori come ritardi nei comandi inviati al browser, errori nel web driver dipendenti da selenium e la gestione delle interazioni di chrome (ad esempio, inserendo le date con input html required, per testare il mancato inserimento, abbiamo dovuto ricorrere all'utilizzo del javascript per impostare direttamente il valore scalvando la scrittura attraverso la digitazione con chrome).

Abbiamo osservato infatti che una esecuzione di test produceva dei "WebDriverException" "StateElementReferenceException" o dei "AssertionFailedError" che alla successiva esecuzione non si riverificavano.

Al fine di terminare il progetto, abbiamo comunque deciso di tenere i test, in quanto investigare le minime particolarità del funzionamento di selenium, dei suoi webdriver e di chrome al fine di fare del "fine-tuning" sulla batteria di test avrebbe richiesto molto tempo e ci avrebbe portato fuori scope.

### API

Come da requisiti, i test dovranno essere sviluppati in `it.univr.track.api` con l'utilizzo della libreria RestAssured.
Ogni test dovrà estendere `it.univr.track.api.AbstractApiTest`, dove dovranno essere implementati eventuali metodi comuni a tutti i test.
