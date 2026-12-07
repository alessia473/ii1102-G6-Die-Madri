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
        assertEquals("ANNULEE", r.getStatut());    }

    @Test
    void numeroInexistant() {
        assertFalse(passager.annulerReservation(99));
    }

    @Test
    void listeNonModifiable() {
        assertThrows(UnsupportedOperationException.class,
                () -> passager.obtenirReservations().add(new Reservation(2, "2026-12-04", "confirmée")));
    }

    @Test
    void doubleAnnulationRefusee() {
        passager.ajouterReservation(new Reservation(1, "2026-12-04", "confirmée"));
        passager.annulerReservation(1);                  // 1ʳᵉ annulation
        assertFalse(passager.annulerReservation(1));    // 2ᵉ annulation : doit renvoyer false
    }

    @Test
    void obtenirReservationParNumero() {
        Reservation r = new Reservation(1, "2026-12-04", "confirmée");
        passager.ajouterReservation(r);
        assertEquals(r, passager.obtenirReservations(1));    // doit renvoyer r
        assertNull(passager.obtenirReservations(99));        // numéro inconnu : doit renvoyer null
    }
    @Test
    void annulerLaBonneReservationParmiPlusieurs() {
        Reservation r1 = new Reservation(1, "2026-12-04", "confirmée");
        Reservation r2 = new Reservation(2, "2026-12-04", "confirmée");
        Reservation r3 = new Reservation(3, "2026-12-04", "confirmée");
        passager.ajouterReservation(r1);
        passager.ajouterReservation(r2);
        passager.ajouterReservation(r3);

        assertTrue(passager.annulerReservation(2));

        assertEquals("confirmée", r1.getStatut());
        assertEquals("ANNULEE", r2.getStatut());
        assertEquals("confirmée", r3.getStatut());
    }
    @Test
    void numeroInexistantAvecListeNonVide() {
        Reservation r1 = new Reservation(1, "2026-12-04", "confirmée");
        passager.ajouterReservation(r1);

        assertFalse(passager.annulerReservation(99));
        assertEquals("confirmée", r1.getStatut());
    }
    @Test
    void obtenirLaBonneReservationParmiPlusieurs() {
        Reservation r1 = new Reservation(1, "2026-12-04", "confirmée");
        Reservation r2 = new Reservation(2, "2026-12-04", "confirmée");
        Reservation r3 = new Reservation(3, "2026-12-04", "confirmée");
        passager.ajouterReservation(r1);
        passager.ajouterReservation(r2);
        passager.ajouterReservation(r3);

        assertEquals(r2, passager.obtenirReservations(2));
        assertEquals(r3, passager.obtenirReservations(3));
        assertNull(passager.obtenirReservations(99));
    }
}
