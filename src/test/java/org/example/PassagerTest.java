package org.example;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PassagerTest {
    private Passager passager;

    @BeforeEach
    void setUp() {
        passager = new Passager("P1", "Madri", "1 rue x", "0600000000", "AB123");
    }

    @Test
    void listeVideAuDepart() {
        assertTrue(passager.obtenirReservations().isEmpty());
    }

    @Test
    void annulationReussie() {
        passager.ajouterReservation(new Reservation(1, "2026-12-04", "confirmée"));
        assertTrue(passager.annulerReservation(1));
    }

    @Test
    void statutModifieApresAnnulation() {
        Reservation r = new Reservation(1, "2026-12-04", "confirmée");
        passager.ajouterReservation(r);
        passager.annulerReservation(1);
        assertEquals("annulée", r.getStatut());
    }

    @Test
    void numeroInexistant() {
        assertFalse(passager.annulerReservation(99));
    }

    @Test
    void listeNonModifiable() {
        assertThrows(UnsupportedOperationException.class,
                () -> passager.obtenirReservations().add(new Reservation(2, "2026-12-04", "confirmée")));
    }
}
