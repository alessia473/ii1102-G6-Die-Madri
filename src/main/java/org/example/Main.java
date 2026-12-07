package org.example;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        // Démonstration de l'API (partie II de la séance 2)
        Compagnie compagnie = new Compagnie(new HttpFlightApiClient());
        compagnie.importerVolsDepuisApi("CDG", "FCO");
        System.out.println(compagnie.getVols().size() + " vol(s) importé(s)");

        // Démonstration du bonus : rapport de la compagnie
        Compagnie demo = new Compagnie();
        Vol rome = new Vol("TO350", "Paris", "Rome", "PREVU",
                LocalDateTime.of(2026, 12, 25, 10, 15), LocalDateTime.of(2026, 12, 25, 12, 15), 100.0);
        Vol nice = new Vol("TO235", "Paris", "Nice", "PREVU",
                LocalDateTime.of(2026, 12, 25, 8, 0), LocalDateTime.of(2026, 12, 25, 10, 0), 50.0);
        demo.ajouterVol(rome);
        demo.ajouterVol(nice);

        Reservation r1 = new Reservation(1, "2026-12-07", "confirmée");
        r1.setVol(rome);
        Reservation r2 = new Reservation(2, "2026-12-07", "confirmée");
        r2.setVol(rome);
        Reservation r3 = new Reservation(3, "2026-12-07", "confirmée");
        r3.setVol(nice);
        demo.ajouterReservation(r1);
        demo.ajouterReservation(r2);
        demo.ajouterReservation(r3);

        demo.afficherRapport();
    }
}