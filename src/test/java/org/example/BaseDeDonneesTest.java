package org.example;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.Test;

class BaseDeDonneesTest {

    // Test 1 : une base neuve ne contient aucun vol
    @Test
    void baseNeuveSansVol() throws SQLException {
        try (Connection connexion = BaseDeDonnees.connectDB("jdbc:h2:mem:test1")) {
            List<Vol> vols = BaseDeDonnees.importFlightsDB(connexion);
            assertTrue(vols.isEmpty());
        }
    }

    // Test 2 : on exporte 2 vols, puis on les relit depuis la base
    @Test
    void exporterPuisRelireLesVols() throws SQLException {
        Vol rome = new Vol("TO350", "Paris", "Rome", "PREVU",
                LocalDateTime.of(2026, 12, 25, 10, 15), LocalDateTime.of(2026, 12, 25, 12, 15), 89.0);
        Vol nice = new Vol("TO235", "Paris", "Nice", "PREVU",
                LocalDateTime.of(2026, 12, 25, 8, 0), LocalDateTime.of(2026, 12, 25, 10, 0), 50.0);

        try (Connection connexion = BaseDeDonnees.connectDB("jdbc:h2:mem:test2")) {
            BaseDeDonnees.exportFlights(connexion, List.of(rome, nice));
            List<Vol> relus = BaseDeDonnees.importFlightsDB(connexion);

            assertEquals(2, relus.size());                              // combien de vols ?
            assertEquals("TO235", relus.get(0).getNumeroVol());           // triés par numéro : TO235 avant TO350
            assertEquals("Rome", relus.get(1).getDestination());        // destination du 2e
            assertEquals(89.0, relus.get(1).getPrix(), 0.001);             // prix du 2e
            assertEquals(LocalDateTime.of(2026, 12, 25, 10, 15), relus.get(1).getDateHeureDepart());
        }
    }

    // Test 3 : on enregistre 2 passagers (dont un sans prénom), puis on les relit
    @Test
    void enregistrerPuisRelireLesPassagers() throws SQLException {
        Passager paul = new Passager("P1", "Lemont", "1 rue x", "0600000000", "N012J14");
        paul.setPrenom("Paul");
        Passager sansPrenom = new Passager("P2", "Martin", "2 rue y", "0611111111", "AJ09090");

        try (Connection connexion = BaseDeDonnees.connectDB("jdbc:h2:mem:test3")) {
            BaseDeDonnees.saveListPassengers(connexion, List.of(paul, sansPrenom));
            List<Passager> relus = BaseDeDonnees.importPassengersDB(connexion);

            assertEquals(2, relus.size());
            // triés par passeport : "AJ09090" avant "N012J14"
            assertEquals("Martin", relus.get(0).getNom());      // le 1er est Martin
            assertNull(relus.get(0).getPrenom());                // son prénom est resté vide
            assertEquals("Paul", relus.get(1).getPrenom());     // Paul est le 2e
        }
    }
}