# ii1102-G6-Die-Madri



\# ii1102-G6-Die-Madri : application de réservation d'une compagnie aérienne



Projet assisté du cours II.1102 (Algorithmes et programmation), groupe 6 : \*\*Alessia Madri\*\* et \*\*Solène Die\*\*.



Application Java orientée objet qui gère les passagers, les employés (pilotes, personnel de cabine), les avions, les aéroports, les vols et les réservations. Elle lit et écrit des fichiers CSV et importe des vols depuis une API simulée.



\## Prérequis

\- \*\*Java 21\*\* ou plus récent (JDK)

\- \*\*Maven\*\* (ou IntelliJ IDEA, qui l'intègre)

\- Git



\## Installation

```bash

git clone https://github.com/alessia473/ii1102-G6-Die-Madri.git

cd ii1102-G6-Die-Madri

mvn compile

```



\## Lancer les tests

```bash

mvn test

```

Les tests JUnit 5 (dont un test Mockito sans réseau) sont aussi lancés automatiquement par la CI GitHub Actions à chaque push et à chaque pull request (`.github/workflows/maven.yml`).



\## Exécution

Le programme principal importe des vols depuis une API simulée. Il faut d'abord démarrer le faux serveur dans un premier terminal :

```bash

jwebserver -d ./mock-api -p 8000

```

puis lancer `org.example.Main` (bouton ▶️ dans IntelliJ, ou depuis un second terminal) :



Si le serveur n'est pas démarré, le programme affiche l'erreur et continue avec 0 vol importé.



\## Fonctionnalités

| Domaine | Classes et méthodes principales |

|---|---|

| Personnes | `Personne`, `Employe`, `Pilote`, `PersonnelCabine`, `Passager` (héritage) ; `obtenirInfos()` |

| Réservations | `Reservation` ; `Passager.annulerReservation()`, `obtenirReservations()` |

| Vols et avions | `Vol`, `Avion`, `Aeroport` ; `Avion.verifierDisponibilite()` (chevauchement des créneaux) |

| Compagnie | `Compagnie` : listes des vols, passagers et réservations |

| Fichiers CSV | `Compagnie.importFlights(Path)` (lecture de `Vols.csv`) et `Compagnie.saveReservationFile(Path, Passager, Vol)` (ajout dans `passagers.csv`) |

| API | `FlightApiClient`, `HttpFlightApiClient` (OkHttp + Jackson), `Compagnie.importerVolsDepuisApi()` |

| Bonus | statistiques : nombre de vols, passagers transportés, chiffre d'affaires, destinations les plus populaires, `afficherRapport()` |



\## Utilisation de l'IA

L'IA a été utilisée uniquement sur les tâches marquées « IA autorisée » : chaque contribution est déclarée (`Assisted-by:` dans le commit, label `ia` sur la PR), relue par l'autre membre du binôme et documentée dans \[`JOURNAL\_IA.md`](JOURNAL\_IA.md). Les tests contrat de `importFlights()` et `saveReservationFile()` ont été écrits sans IA avant l'implémentation.



\## Répartition du travail

| Alessia Madri | Solène Die |

|---|---|

| Classes `Personne`, `Employe`, `Passager`, `Pilote`, `PersonnelCabine` | Classes `Avion`, `Aeroport`, `Reservation`, première version de `Vol` |

| Attributs complets de `Vol`, prix, prénom, association `Reservation` → `Vol` | `verifierDisponibilite()` |

| `Compagnie` et statistiques (bonus) | `annulerReservation()` / `obtenirReservations()` (PR #24) |

| Relecture critique et corrections de la PR #24 | Partie API : client HTTP, `importerVolsDepuisApi()`, faux serveur |

| Configuration Maven (Java 21) et CI GitHub Actions | Audit des tests de l'IA (injection de bugs, PR #36) |

| Tests contrat et implémentation de `importFlights()` / `saveReservationFile()` | Relecture des PR |

| Corrections de la PR API et test Mockito | |

## Exercice git bisect

Régression simulée sur une branche jetable `exercice/bisect` : 5 commits au-dessus de `main`, dont un au message trompeur (« docs: étape 3 ») qui réautorisait la double annulation d'une réservation dans `Passager.annulerReservation()`.
Recherche avec `git bisect start`, `git bisect bad` (HEAD), `git bisect good main`, en relançant `mvn clean test` à chaque étape.
Résultat : le commit fautif (`docs: étape 3`) a été trouvé en 2 tests. La branche jetable a ensuite été supprimée.


\## Versions

\- `v0.1` : fin de la séance 1 (modèle de classes)

\- `v1.0` : version finale (fichiers, API, tests, CI)

