# Journal des contributions IA 
| Date | Issue / PR | Outil | Demande faite à l'IA | Gardé | Rejeté / corrigé (pourquoi) |
|------|------------|-------|----------------------|-------|-----------------------------|
| 04/12 | #4 / #24 | Claude | Implémenter annulerReservation() et obtenirReservations() dans Passager, avec tests JUnit | Liste non modifiable, annulation par numéro avec retour true/false, ajouterReservation(), 5 tests | pom.xml invalide ; pas de recherche par numéro dans obtenirReservations() ; double annulation acceptée ; tests incomplets. Corrigé dans #28 (voir détail ci-dessous) |
| 06/12 | #33 / #33 | Claude | Adapter le client http du slide 18 : FlightApiClient, OffreVol, HttpFlightApiClient et Compagnie.importerVolsDepuisApi avec gestion de l'IOException | Interface, record, client okhttp/jackson, try/catch sur IOException, dépendances du pom | Adapté à notre Vol (ordre du constructeur, prix, état PREVU) ; pom.xml mal structuré corrigé ; importerVolsDepuisApi perdue dans la fusion avec main, réintégrée à la main.  ; relecture d'Alessia : arrivée à départ + 2 h (au lieu de null), DateTimeParseException gérée, Main nettoyé, test Mockito ajouté |
| 07/12 | - / #32 | Implémenter importFlights() et saveReservationFile() pour faire passer les 11 tests contrat écrits sans IA | Lecture/écriture UTF-8, en-tête, lignes mal formées ignorées, doublon → dernier, valeurs par défaut ; les 11 tests passent | <ta remarque de relecture : par ex. un « ; » dans un nom casse le format, lignes rejetées jamais signalées> |
| 06/12 | — / #30 | Claude | Écrire les statistiques du bonus (nb de vols, passagers transportés, chiffre d'affaires, destinations populaires) à partir de Compagnie | Les 5 méthodes et estComptabilisee() pour ne pas répéter la condition | Limites relevées : passagers comptés par réservation (pas par personne), statuts en texte brut, chiffre d'affaires basé sur le prix actuel du vol |
## issue #4 : passager, annulerReservation() et obtenirReservations()

- **date :** 4 décembre 2026
- **outil utilisé :** claude (assistant ia)
- **branche / pull request :** `feat/reservation-annuler`, `closes #4`

### prompt

le texte de l'issue #4 : implémenter `annulerReservation()` et `obtenirReservations()` avec les critères d'acceptation (liste non exposée, retour `true`/`false`, statut modifié, tests junit, `mvn test` sans erreur), accompagné du code de mes classes `Reservation` et `Passager`.

### ce que l'ia a produit

- l'attribut `reservations` dans `Passager`, initialisé dans le constructeur
- `obtenirReservations()` qui renvoie une liste non modifiable
- `annulerReservation(int)` qui passe le statut à "annulée" et renvoie `true`, ou `false` si le numéro n'existe pas
- `ajouterReservation()` pour pouvoir tester
- 5 tests junit dans `PassagerTest`

### ce que j'ai vérifié et corrigé

- **diagramme uml :** l'issue était mal rédigée au départ, les deux méthodes appartiennent à `Passager` et non à `Reservation`. j'ai corrigé l'issue avant de générer le code.
- **package :** `Reservation`, `Avion`, `Vol` et `Aeroport` n'étaient pas dans `org.example`, ce qui empêchait `Passager` de compiler. je les ai déplacés.
- **tests :** le fichier de test était au mauvais endroit (`src/main`), je l'ai déplacé dans `src/test/java/org/example`.
- **git :** un conflit est apparu sur `Aeroport.java` et `Vol.java`, je l'ai résolu en gardant la version de ma branche, puisque ces fichiers ne concernent pas cette issue.

- **pom.xml invalide** : la dépendance JUnit était placée en dehors d'une balise `<dependencies>`. Maven refusait le fichier (« Malformed POM »), donc le critère « `mvn test` sans erreur » n'était pas rempli. Ajout de `<dependencies>` et du plugin Surefire.
- **double annulation acceptée** : `annulerReservation()` renvoyait `true` pour une réservation déjà annulée. Ajout d'une condition sur le statut, harmonisé en `"ANNULEE"` (cohérent avec `"ANNULE"` des vols).
- **écart avec le sujet** : `obtenirReservations()` devait renvoyer une réservation à partir de son numéro. Ajout de la surcharge `obtenirReservations(int numeroReservation)`, qui renvoie la réservation ou `null`.
- **tests incomplets** : ajout de `doubleAnnulationRefusee()` et `obtenirReservationParNumero()`. Les 7 tests passent.


### ce que je retiens

-le code généré est correct sur le fond, mais il faut vérifier l'énoncé et le diagramme avant de rédiger une issue, et relire l'organisation des fichiers (packages, dossiers de tests) que l'ia ne voit pas.
- les tests générés par l'IA passaient tous, mais ils ne vérifiaient pas les cas limites. Il faut relire le code de l'IA avant le merge, et vérifier soi-même que `mvn test` tourne vraiment.

## api de vols simulée : client http et import des vols (séance 2)

- **date :** 6 décembre 2026
- **outil utilisé :** claude (assistant ia)
- **branche / pull request :** `feat/api-vols`, `closes #33`

### prompt

le slide 18 du cours (code du client http), avec la demande de m'aider à l'adapter à notre projet : créer `Compagnie` avec `importerVolsDepuisApi` (étape 4 : gestion des exceptions), ajouter okhttp et jackson, et tester contre `mock-api`. j'ai donné le constructeur de ma classe `Vol` pour que l'import soit adapté.

### ce que l'ia a produit

- `FlightApiClient` (interface), `OffreVol` (record) et `HttpFlightApiClient` (okhttp + jackson), d'après le slide 18
- `Compagnie` avec le client injecté par le constructeur et `importerVolsDepuisApi` avec try/catch sur `IOException`
- le bloc `<dependencies>` du `pom.xml`

### ce que j'ai vérifié et corrigé

- **adaptation à notre `Vol` :** l'ordre du constructeur (`etat` avant les dates, puis le prix ajouté par main) a été respecté, l'état par défaut est "PREVU" (choix de notre équipe)  et `dateHeureArrivee` était à `null` car l'api ne la fournit pas (corrigé en relecture, voir ci-dessous).
- **pom.xml :** les deux dépendances étaient posées sans la balise `<dependencies>`, je les ai regroupées dedans, puis fusionnées avec junit et surefire de main.
- **test réel :** serveur `jwebserver` lancé, `Main` affiche 1 vol importé ; serveur arrêté, le `catch` affiche l'erreur et le programme continue avec 0 vol.
- **git :** le travail avait été commité sur `feat/reservation-annuler` par erreur, j'ai créé `feat/api-vols`.
- **fusion avec main :** `Compagnie` existait déjà côté main (listes, statistiques), j'ai gardé sa version et réintégré l'attribut `api`, le constructeur `Compagnie(FlightApiClient)` et `importerVolsDepuisApi`, qui avaient disparu dans la résolution du conflit.


### relecture critique 

**défauts trouvés et corrigés (commits e8b5b22 et 3d296ae) :**
- **arrivée à `null`** : contraire à notre règle (arrivée = départ + 2 h), et `Avion.verifierDisponibilite()` aurait planté sur une valeur `null`. Corrigé : la date de départ est lue une seule fois, et l'arrivée vaut `depart.plusHours(2)`.
- **date mal formée non gérée** : `LocalDateTime.parse()` peut lever une `DateTimeParseException`, que le `catch (IOException)` n'attrapait pas. Corrigé avec `catch (IOException | DateTimeParseException e)`.
- **`Main`** contenait encore l'exemple d'IntelliJ, revenu lors de la fusion : retiré.
- **pas de test sans réseau** : ajout de `CompagnieApiTest` avec Mockito (slide 28) : import réussi, valeurs du vol importé (état, dates, prix), API en panne → 0 vol sans plantage.

**charte IA :** le commit `272c689`, qui contient le code généré (client HTTP, `Compagnie`), n'a pas la ligne `Assisted-by`. Elle figure seulement sur les commits suivants. On ne réécrit pas l'historique déjà poussé, donc on le signale ici.

**ce qu'on retient :** l'IA a reproduit le code du cours correctement, mais elle ne connaissait ni nos règles d'équipe (arrivée + 2 h), ni les exceptions possibles d'un `parse()`. Un test Mockito permet de vérifier ces comportements sans dépendre du serveur.

## audit des tests de l'ia sur annulerReservation() (séance 2, slide 29)

- **date :** 7 décembre 2026
- **outil utilisé :** claude (assistant ia)
- **branche / pull request :** `test/annuler-cas-limites`, `closes #35`

### méthode

sur une branche jetable (`audit/bugs-annuler`, jamais poussée), j'ai injecté 4 bugs un par un dans `annulerReservation()` et lancé `PassagerTest` après chacun, avec les 5 tests écrits par l'ia (pr #24) et mes 2 tests de la pr #28.

| bug injecté | tests de l'ia rouges | mes tests rouges | détecté |
|---|---|---|---|
| A. double annulation autorisée | aucun | `doubleAnnulationRefusee` | oui, grâce à mon test seulement |
| B. statut non modifié | `statutModifieApresAnnulation` | `doubleAnnulationRefusee` | oui, par l'ia et par moi |
| C. condition sur le numéro inversée | `annulationReussie`, `statutModifieApresAnnulation` | aucun | oui, par l'ia |
| D. toujours la 1re réservation annulée | aucun | `doubleAnnulationRefusee` | oui, mais par hasard : aucun test ne ciblait ce bug |

### cas oubliés par l'ia

- annuler une réservation quand la liste en contient **plusieurs** : tous les tests de l'ia n'utilisent qu'une seule réservation, donc « annuler la bonne » et « annuler toujours la première » étaient indiscernables
- vérifier que **les autres réservations ne changent pas** de statut
- numéro inexistant avec une liste **non vide** : `numeroInexistant` testait une liste vide, donc il ne pouvait pas voir le bug D
- `obtenirReservations(int)` avec plusieurs réservations (mon test de la pr #28 n'en mettait qu'une)

### tests ajoutés

`annulerLaBonneReservationParmiPlusieurs`, `numeroInexistantAvecListeNonVide` et `obtenirLaBonneReservationParmiPlusieurs`. j'ai vérifié que `annulerLaBonneReservationParmiPlusieurs` devient rouge quand le bug D est réinjecté.

### ce que je retiens

un test qui passe ne prouve pas qu'il détecte les erreurs : il faut le mettre à l'épreuve en cassant le code. les tests de l'ia couvrent le cas simple (une seule réservation) mais pas les cas où plusieurs objets sont en jeu, et je dois penser moi-même à ces cas.

## Bonus séance 2 : 
- **Outil** : Claude
- **Ce que l'IA a produit** : la classe `BaseDeDonnees` (connectDB, exportFlights, importFlightsDB, saveListPassengers, importPassengersDB), commit avec `Assisted-by: Claude`.
- **Ce qu'on a écrit nous-mêmes [Humain]** : le schéma `schema.sql` (3 tables, clés primaires et étrangères) et les 3 tests `BaseDeDonneesTest`.
- **Vérification** : les 3 tests utilisent une base H2 en mémoire (`jdbc:h2:mem:`) → 29 tests verts, la CI ne dépend d'aucun serveur.
- **Relecture critique** :
- quand on lit 'schema.sql' on découpe par ';' sauf que ça casse si il y a un ';' dans un commentaire par exemple.
- on a créé 'reservations' mais on l'a pas encore utilisée dans le code.
- Claude a ajouté `importPassengersDB`, qui n'était pas demandée. On l'a gardée car elle sert à vérifier `saveListPassengers` dans les tests.