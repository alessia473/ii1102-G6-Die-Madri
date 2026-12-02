package org.example;

import java.time.LocalDate;

public class Pilote extends Employe {
    private String licence;
    private double heuresDeVol;

    public Pilote(String identifiant, String nom, String adresse, String contact,
                  String numeroEmploye, LocalDate dateEmbauche,  String licence, double heuresDeVol) {
        super(identifiant, nom, adresse, contact, numeroEmploye, dateEmbauche);
        this.licence = licence;
        this.heuresDeVol = heuresDeVol;
    }

    public String getLicence() {
        return licence;
    }

    public double getHeuresDeVol() {           
        return heuresDeVol;
    }

    public void setHeuresDeVol(double heuresDeVol) {
        this.heuresDeVol = heuresDeVol;
    }
}



