package org.example;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class CompagnieFichiersTest {

    @Test //1
    void importLitTousLesVols(@TempDir Path dossier) throws IOException {
        Path csv = dossier.resolve("Vols.csv");
        Files.writeString(csv, """
                Code;Dep;Arriv;Date;Heure
                TO350;Paris;Rome;25-12;10:15
                TO761;Lyon;Prague;25-12;12:25
                """);

        List<Vol> vols = Compagnie.importFlights(csv);

        assertEquals(2, vols.size());
        assertEquals("TO350", vols.get(0).getNumeroVol());
        assertEquals("Paris", vols.get(0).getOrigine());
        assertEquals("Rome", vols.get(0).getDestination());
        assertEquals("TO761", vols.get(1).getNumeroVol());
    }


    @Test //2
    void importIgnoreLesLignesMalFormees(@TempDir Path dossier) throws IOException {
        Path csv = dossier.resolve("Vols.csv");
        Files.writeString(csv, """
                Code;Dep;Arriv;Date;Heure
                TO350;Paris;Rome;25-12;10:15
                ligne-invalide
                TO999;Paris;Rome
                TO888;Paris;Rome;99-99;10:15
                """);

        List<Vol> vols = Compagnie.importFlights(csv);

        assertEquals(1, vols.size());
        assertEquals("TO350", vols.get(0).getNumeroVol());
    }

    @Test //3
    void importFichierVideDonneListeVide(@TempDir Path dossier) throws IOException {
        Path csv = dossier.resolve("Vols.csv");
        Files.writeString(csv, "");

        List<Vol> vols = Compagnie.importFlights(csv);

        assertTrue(vols.isEmpty());
    }


    @Test //4
    void importDoublonGardeLeDernier(@TempDir Path dossier) throws IOException {
        Path csv = dossier.resolve("Vols.csv");
        Files.writeString(csv, """
                Code;Dep;Arriv;Date;Heure
                TO350;Paris;Rome;25-12;10:15
                TO350;Paris;Nice;26-12;08:00
                """);

        List<Vol> vols = Compagnie.importFlights(csv);

        assertEquals(1, vols.size());
        assertEquals("Nice", vols.get(0).getDestination());
    }

    @Test //5
    void importDateAvecAnneeEnCours(@TempDir Path dossier) throws IOException {
        Path csv = dossier.resolve("Vols.csv");
        Files.writeString(csv, """
                Code;Dep;Arriv;Date;Heure
                TO350;Paris;Rome;25-12;10:15
                """);

        List<Vol> vols = Compagnie.importFlights(csv);

        int annee = LocalDate.now().getYear();
        LocalDateTime attendu = LocalDateTime.of(annee, 12, 25, 10, 15);
        assertEquals(attendu, vols.get(0).getDateHeureDepart());
    }

    @Test //6
    void importValeursParDefaut(@TempDir Path dossier) throws IOException {
        Path csv = dossier.resolve("Vols.csv");
        Files.writeString(csv, """
                Code;Dep;Arriv;Date;Heure
                TO350;Paris;Rome;25-12;10:15
                """);

        List<Vol> vols = Compagnie.importFlights(csv);
        Vol vol = vols.get(0);

        assertEquals("PREVU", vol.getEtat());                                  // l'état par défaut
        assertEquals(vol.getDateHeureDepart().plusHours(2), vol.getDateHeureArrivee());
        assertEquals(0.0, vol.getPrix(), 0.001);                               // le prix par défaut
    }

    @Test //7
    void importSansEnteteGardeLaPremiereLigne(@TempDir Path dossier) throws IOException {
        Path csv = dossier.resolve("Vols.csv");
        Files.writeString(csv, """
                TO350;Paris;Rome;25-12;10:15
                TO761;Lyon;Prague;25-12;12:25
                """);

        List<Vol> vols = Compagnie.importFlights(csv);

        assertEquals(2, vols.size());                        // combien de vols ?
        assertEquals("TO350", vols.get(0).getNumeroVol());     // le 1er vol n'a pas été supprimé
    }
}
