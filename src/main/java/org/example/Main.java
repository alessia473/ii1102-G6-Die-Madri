package org.example;

public class Main {
    public static void main(String[] args) {
        Compagnie compagnie = new Compagnie(new HttpFlightApiClient());
        compagnie.importerVolsDepuisApi("CDG", "FCO");
        System.out.println(compagnie.getVols().size() + " vol(s) importé(s)");
    }
}