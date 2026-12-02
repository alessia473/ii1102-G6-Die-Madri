package org.example;

public class Passenger extends Personne {
    private String passeport;

    public Passenger(String identifiant, String nom, String adresse, String contact, String passeport) {

        super(identifiant, nom, adresse, contact);
        this.passeport = passeport;
    }

    public String getPasseport() {
        return passeport;
    }

    public void setPasseport(String passeport) {
        this.passeport = passeport;
    }

}






