" Journal des contributions IA 
| Date | Issue / PR | Outil | Demande faite à l'IA | Gardé | Rejeté / corrigé (pourquoi) |
|------|------------|-------|----------------------|-------|-----------------------------|
## issue #4 : passager, annulerReservation() et obtenirReservations()

- **date :** 4 décembre 2026
- **outil utilisé :** claude (assistant ia)
- **branche / pull request :** `feat/reservation-annuler`, `closes #4`

### prompt

le texte de l'issue #4 : implémenter `annulerReservation()` et `obtenirReservations()` avec les critères d'acceptation (liste non exposée, retour `true`/`false`, statut modifié, tests junit, `mvn test` sans erreur), accompagné du code de mes classes `Reservation` et `Passager`.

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

- **adaptation à notre `Vol` :** l'ordre du constructeur (`etat` avant les dates) a été respecté, l'état par défaut est "PREVU" (choix de notre équipe) et `dateHeureArrivee` est à `null` car l'api ne la fournit pas.
- **pom.xml :** les deux dépendances étaient posées sans la balise `<dependencies>`, je les ai regroupées dedans.
- **test réel :** serveur `jwebserver` lancé, `Main` affiche 1 vol importé ; serveur arrêté, le `catch` affiche l'erreur et le programme continue avec 0 vol.
- **git :** le travail avait été commité sur `feat/reservation-annuler` par erreur, j'ai créé `feat/api-vols`.