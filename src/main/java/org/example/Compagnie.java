package org.example;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class Compagnie {
    private List<Vol> vols;
    private List<Passager> passagers;
    private List<Reservation> reservations;
    private FlightApiClient api;

    public Compagnie() {
        this.vols = new ArrayList<>();
        this.passagers = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }

    public Compagnie(FlightApiClient api) {
        this();
        this.api = api;
    }
    public void ajouterVol(Vol vol) {
        vols.add(vol);
    }

    public void ajouterPassager(Passager passager) {
        passagers.add(passager);
    }

    public void ajouterReservation(Reservation reservation) {
        reservations.add(reservation);
    }

    public List<Vol> getVols() {
        return vols;
    }

    public List<Passager> getPassagers() {
        return passagers;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }
    public void importerVolsDepuisApi(String origine, String destination) {
        try {
            List<OffreVol> offres = api.rechercherVols(origine, destination);
            for (OffreVol offre : offres) {
                LocalDateTime depart = LocalDateTime.parse(offre.depart());
                Vol vol = new Vol(
                        offre.code(),
                        offre.origine(),
                        offre.destination(),
                        "PREVU",
                        depart,
                        depart.plusHours(2),
                        offre.prix()
                );
                vols.add(vol);
            }
        } catch (IOException | DateTimeParseException e) {
            System.err.println("erreur lors de l'appel à l'api : " + e.getMessage());
        }
    }
    // ===== Statistiques et rapports (bonus) =====

    // Une réservation compte si elle n'est pas annulée, est liée à un vol,
    // et que ce vol n'est pas annulé.
    private boolean estComptabilisee(Reservation r) {
        return r != null
                && !"ANNULEE".equals(r.getStatut())
                && r.getVol() != null
                && !"ANNULE".equals(r.getVol().getEtat());
    }

    // Nombre de vols qui ne sont pas annulés
    public int nombreDeVols() {
        int total = 0;
        for (Vol vol : vols) {
            if (!"ANNULE".equals(vol.getEtat())) {
                total++;
            }
        }
        return total;
    }

    // Nombre de passagers transportés = nombre de réservations comptabilisées
    public int nombreDePassagersTransportes() {
        int total = 0;
        for (Reservation r : reservations) {
            if (estComptabilisee(r)) {
                total++;
            }
        }
        return total;
    }

    // Chiffre d'affaires = somme des prix des vols des réservations comptabilisées
    public double chiffreAffaires() {
        double total = 0;
        for (Reservation r : reservations) {
            if (estComptabilisee(r)) {
                total += r.getVol().getPrix();
            }
        }
        return total;
    }

    // Destinations classées de la plus réservée à la moins réservée
    // (à égalité, par ordre alphabétique). Renvoie au plus "nombre" destinations.
    public List<String> destinationsLesPlusPopulaires(int nombre) {
        Map<String, Integer> compteur = new HashMap<>();
        for (Reservation r : reservations) {
            if (estComptabilisee(r)) {
                String destination = r.getVol().getDestination();
                compteur.put(destination, compteur.getOrDefault(destination, 0) + 1);
            }
        }
        List<String> destinations = new ArrayList<>(compteur.keySet());
        destinations.sort((a, b) -> {
            int comparaison = compteur.get(b) - compteur.get(a);
            return comparaison != 0 ? comparaison : a.compareTo(b);
        });
        if (nombre < destinations.size()) {
            return new ArrayList<>(destinations.subList(0, Math.max(nombre, 0)));
        }
        return destinations;
    }

    // Affiche le rapport complet dans la console
    public void afficherRapport() {
        System.out.println("=== Rapport de la compagnie ===");
        System.out.println("Nombre de vols : " + nombreDeVols());
        System.out.println("Passagers transportés : " + nombreDePassagersTransportes());
        System.out.printf("Chiffre d'affaires : %.2f €%n", chiffreAffaires());
        System.out.println("Destinations les plus populaires : " + destinationsLesPlusPopulaires(3));
    }


    public static List<Vol> importFlights(Path fichier) throws IOException {
        Map<String, Vol> volsParCode = new LinkedHashMap<>();
        List<String> lignes = Files.readAllLines(fichier, StandardCharsets.UTF_8);
        int annee = LocalDate.now().getYear();

        for (int i = 0; i < lignes.size(); i++) {
            String ligne = lignes.get(i).strip();
            if (i == 0 && ligne.startsWith("\uFEFF")) {
                ligne = ligne.substring(1);
            }
            if (ligne.isEmpty()) {
                continue;
            }
            if (i == 0 && ligne.startsWith("Code")) {
                continue;
            }
            Vol vol = lireLigneVol(ligne, annee);
            if (vol != null) {
                volsParCode.put(vol.getNumeroVol(), vol);
            }
        }
        return new ArrayList<>(volsParCode.values());
    }

    private static Vol lireLigneVol(String ligne, int annee) {
        String[] champs = ligne.split(";", -1);
        if (champs.length != 5) {
            return null;
        }
        for (int j = 0; j < champs.length; j++) {
            champs[j] = champs[j].strip();
            if (champs[j].isEmpty()) {
                return null;
            }
        }
        try {
            String[] jourMois = champs[3].split("-");
            if (jourMois.length != 2) {
                return null;
            }
            int jour = Integer.parseInt(jourMois[0]);
            int mois = Integer.parseInt(jourMois[1]);
            LocalTime heure = LocalTime.parse(champs[4]);
            LocalDateTime depart = LocalDateTime.of(LocalDate.of(annee, mois, jour), heure);
            return new Vol(champs[0], champs[1], champs[2], "PREVU", depart, depart.plusHours(2), 0.0);
        } catch (NumberFormatException | DateTimeException e) {
            return null;
        }
    }

    public static void saveReservationFile(Path fichier, Passager passager, Vol vol) throws IOException {
        Objects.requireNonNull(passager, "passager manquant");
        Objects.requireNonNull(vol, "vol manquant");

        String prenom = passager.getPrenom() == null ? "" : passager.getPrenom(); // règle R11
        String ligne = passager.getPasseport() + ";" + passager.getNom() + ";" + prenom + ";" + vol.getNumeroVol();

        StringBuilder contenu = new StringBuilder();
        boolean nouveauFichier = Files.notExists(fichier) || Files.size(fichier) == 0;
        if (nouveauFichier) {
            contenu.append("Passeport;Nom;Prenom;CodeVol").append(System.lineSeparator()); // règle R9
        }
        contenu.append(ligne).append(System.lineSeparator());

        Files.writeString(fichier, contenu, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }
}