package org.example;
import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;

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
        throw new UnsupportedOperationException("importFlights() pas encore implémentée");
    }

    public static void saveReservationFile(Path fichier, Passager passager, Vol vol) throws IOException {
        throw new UnsupportedOperationException("saveReservationFile() pas encore implémentée");
    }
}