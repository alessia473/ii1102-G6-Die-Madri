package org.example;

import java.util.ArrayList;
import java.time.LocalDateTime;
public class Avion {
    private String immatriculation;
    private String modele;
    private int capacite;

public Avion(String immatriculation, String modele, int capacite) {
    this.immatriculation = immatriculation;
    this.modele = modele;
    this.capacite = capacite;
    }
    public String getImmatriculation() {
        return immatriculation;
    }

    public void setImmatriculation(String immatriculation) {
        this.immatriculation = immatriculation;
    }

    public String getModele() {
        return modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public int getCapacite() {
        return capacite;
    }

    public void setCapacite(int capacite) {
        this.capacite = capacite;
    }
    private ArrayList<Vol> vols = new ArrayList<>();
    public boolean verifierDisponibilite(LocalDateTime depart, LocalDateTime arrivee) {
        for (Vol vol : vols) {
            if (depart.isBefore(vol.getDateHeureArrivee()) && arrivee.isAfter(vol.getDateHeureDepart())) {
                return false;
            }
        }
        return true;
    }
}