package org.example;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class CompagnieFichiersTest {

    @Test
    void importLitTousLesVols(@TempDir Path dossier) throws IOException {
        Path csv = dossier.resolve("Vols.csv");
        Files.writeString(csv, """
                Code;Dep;Arriv;Date;Heure
                TO350;Paris;Rome;25-12;10:15
                TO761;Lyon;Prague;25-12;12:25
                """);

        List<Vol> vols = Compagnie.importFlights(csv);

        assertEquals(2, vols.size());                          // combien de vols ?
        assertEquals("TO350", vols.get(0).getNumeroVol());       // le 1er vol a le bon code
        assertEquals("Paris", vols.get(0).getOrigine());        // sa ville de départ
        assertEquals("Rome", vols.get(0).getDestination());     // sa destination
        assertEquals("TO761", vols.get(1).getNumeroVol());     // le 2e vol
    }
}