package org.example;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;

public class Compagnie {
    private final FlightApiClient api;
    private final List<Vol> vols = new ArrayList<>();

    public Compagnie(FlightApiClient api) {
        this.api = api;
    }

    public List<Vol> getVols() {
        return vols;
    }

    public void importerVolsDepuisApi(String origine, String destination) {
        try {
            List<OffreVol> offres = api.rechercherVols(origine, destination);
            for (OffreVol offre : offres) {
                Vol vol = new Vol(
                        offre.code(),
                        offre.origine(),
                        offre.destination(),
                        "PREVU",
                        LocalDateTime.parse(offre.depart()),
                        null
                );
                vols.add(vol);
            }
        } catch (IOException e) {
            System.err.println("erreur lors de l'appel à l'api : " + e.getMessage());
        }
    }
}