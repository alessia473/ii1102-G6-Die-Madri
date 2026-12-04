package org.example;

public class Passager extends Personne {
    private String passeport;

    public Passager(String identifiant, String nom, String adresse, String contact, String passeport) {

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






