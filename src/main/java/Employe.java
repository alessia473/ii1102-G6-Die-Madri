package org.example;

import java.time.LocalDate;

public class Employe extends Personne {
    private String numeroEmploye;
    private LocalDate dateEmbauche;

    public Employe(String identifiant, String nom, String adresse, String contact, String numeroEmploye, LocalDate dateEmbauche) {

        super(identifiant, nom, adresse, contact);
        this.numeroEmploye = numeroEmploye;
        this.dateEmbauche = dateEmbauche;
    }

    public String getNumeroEmploye() {
        return numeroEmploye;
    }

    public LocalDate getDateEmbauche() {
        return dateEmbauche;
    }


}






