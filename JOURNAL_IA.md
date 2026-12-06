# Journal des contributions IA 
| Date | Issue / PR | Outil | Demande faite à l'IA | Gardé | Rejeté / corrigé (pourquoi) |
|------|------------|-------|----------------------|-------|-----------------------------|
| 04/12 | #4 / #24 | Claude | Implémenter annulerReservation() et obtenirReservations() dans Passager, avec tests JUnit | Liste non modifiable, annulation par numéro avec retour true/false, ajouterReservation(), 5 tests | pom.xml invalide ; pas de recherche par numéro dans obtenirReservations() ; double annulation acceptée ; tests incomplets. Corrigé dans #28 (voir détail ci-dessous) |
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