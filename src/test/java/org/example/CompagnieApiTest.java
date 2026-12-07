package org.example;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CompagnieApiTest {

    @Mock
    FlightApiClient api;

    // Test 1 : celui de la slide 28, adapté
    @Test
    void importeLesVolsRenvoyesParLApi() throws IOException {
        when(api.rechercherVols("CDG", "FCO")).thenReturn(List.of(
                new OffreVol("TO350", "CDG", "FCO", "2026-12-25T10:15", 89.0)));

        Compagnie compagnie = new Compagnie(api);
        compagnie.importerVolsDepuisApi("CDG", "FCO");

        assertEquals(1, compagnie.getVols().size());
        verify(api).rechercherVols("CDG", "FCO");
    }

    // Test 2 : les valeurs du vol importé (à toi ✍️)
    @Test
    void volImporteAvecLesBonnesValeurs() throws IOException {
        when(api.rechercherVols("CDG", "FCO")).thenReturn(List.of(
                new OffreVol("TO350", "CDG", "FCO", "2026-12-25T10:15", 89.0)));

        Compagnie compagnie = new Compagnie(api);
        compagnie.importerVolsDepuisApi("CDG", "FCO");
        Vol vol = compagnie.getVols().get(0);

        assertEquals("PREVU", vol.getEtat());
        assertEquals(LocalDateTime.of(2026, 12, 25, 10, 15), vol.getDateHeureDepart());
        assertEquals(LocalDateTime.of(2026, 12, 25, 12, 15), vol.getDateHeureArrivee());
        assertEquals(89.0, vol.getPrix(), 0.001);
    }

    // Test 3 : si l'API est en panne, pas de plantage (à toi ✍️)
    @Test
    void apiEnPanneDonneZeroVolSansPlanter() throws IOException {
        when(api.rechercherVols("CDG", "FCO")).thenThrow(new IOException("serveur éteint"));

        Compagnie compagnie = new Compagnie(api);
        compagnie.importerVolsDepuisApi("CDG", "FCO");

        assertEquals(0, compagnie.getVols().size());
    }
}