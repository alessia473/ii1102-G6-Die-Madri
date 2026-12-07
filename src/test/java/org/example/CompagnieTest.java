package org.example;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class CompagnieTest {

    @Test
    void chiffreAffairesAdditionneLesPrixDesReservations() {
        Compagnie compagnie = new Compagnie();

        Vol rome = new Vol("TO350", "Paris", "Rome", "PREVU",
                LocalDateTime.of(2026, 12, 25, 10, 15), LocalDateTime.of(2026, 12, 25, 12, 15), 100);
        Vol nice = new Vol("TO235", "Paris", "Nice", "PREVU",
                LocalDateTime.of(2026, 12, 25, 8, 0), LocalDateTime.of(2026, 12, 25, 10, 0), 50);
        compagnie.ajouterVol(rome);
        compagnie.ajouterVol(nice);

        Reservation r1 = new Reservation(1, "2026-12-07", "confirmée");
        r1.setVol(rome);
        compagnie.ajouterReservation(r1);

        Reservation r2 = new Reservation(2, "2026-12-07", "confirmée");
        r2.setVol(rome);
        compagnie.ajouterReservation(r2);

        Reservation r3 = new Reservation(3, "2026-12-07", "confirmée");
        r3.setVol(nice);
        compagnie.ajouterReservation(r3);

        assertEquals(250, compagnie.chiffreAffaires(), 0.001);
    }

    @Test
    void chiffreAffairesIgnoreLesReservationsAnnulees() {
        Compagnie compagnie = new Compagnie();
        Vol rome = new Vol("TO350", "Paris", "Rome", "PREVU",
                LocalDateTime.of(2026, 12, 25, 10, 15), LocalDateTime.of(2026, 12, 25, 12, 15), 100.0);
        compagnie.ajouterVol(rome);

        Reservation confirmee = new Reservation(1, "2026-12-07", "confirmée");
        confirmee.setVol(rome);
        compagnie.ajouterReservation(confirmee);

        Reservation annulee = new Reservation(2, "2026-12-07", "ANNULEE");
        annulee.setVol(rome);
        compagnie.ajouterReservation(annulee);

        assertEquals(100.0, compagnie.chiffreAffaires(), 0.001);
    }
}