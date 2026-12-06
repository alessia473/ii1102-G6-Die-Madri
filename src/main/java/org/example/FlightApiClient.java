package org.example;

import java.io.IOException;
import java.util.List;

public interface FlightApiClient {
    List<OffreVol> rechercherVols(String origine, String destination) throws IOException;
}
