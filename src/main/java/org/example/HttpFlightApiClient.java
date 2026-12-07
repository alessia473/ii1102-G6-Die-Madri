package org.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class HttpFlightApiClient implements FlightApiClient {
    private static final String BASE_URL = System.getenv()
            .getOrDefault("FLIGHT_API_URL", "http://localhost:8000");
    private static final String API_KEY = System.getenv("FLIGHT_API_KEY");

    private final OkHttpClient client = new OkHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public List<OffreVol> rechercherVols(String origine, String destination) throws IOException {
        Request.Builder rb = new Request.Builder()
                .url(BASE_URL + "/flight-offers.json");
        if (API_KEY != null) {
            rb.addHeader("Authorization", "Bearer " + API_KEY);
        }

        try (Response response = client.newCall(rb.build()).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Erreur HTTP " + response.code());
            }
            OffreVol[] offres = mapper.readValue(response.body().string(), OffreVol[].class);
            return Arrays.stream(offres)
                    .filter(o -> o.origine().equals(origine)
                            && o.destination().equals(destination))
                    .toList();
        }
    }
}