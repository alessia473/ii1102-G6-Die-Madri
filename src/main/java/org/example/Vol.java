package org.example;

import java.time.LocalDateTime;
public class Vol {
    private String numeroVol;
    private String origine;
    private String destination;
    private String etat;
    private LocalDateTime dateHeureDepart;
    private LocalDateTime dateHeureArrivee;
    private double prix;

    public Vol(String numeroVol, String origine, String destination, String etat, LocalDateTime dateHeureDepart, LocalDateTime dateHeureArrivee, double prix) {
        this.numeroVol = numeroVol;
        this.origine = origine;
        this.destination = destination;
        this.dateHeureDepart = dateHeureDepart;
        this.dateHeureArrivee = dateHeureArrivee;
        this.etat = etat;
        this.prix = prix;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }
    public void setDateHeureDepart(LocalDateTime dateHeureDepart) {
        this.dateHeureDepart = dateHeureDepart;
    }
    public void setDateHeureArrivee(LocalDateTime dateHeureArrivee) {
        this.dateHeureArrivee = dateHeureArrivee;
    }
    public void setPrix(double prix) { this.prix = prix; }

    public LocalDateTime getDateHeureDepart() {
        return dateHeureDepart;
    }
    public LocalDateTime getDateHeureArrivee() {
        return dateHeureArrivee;
    }
    public String getNumeroVol() { return numeroVol; }
    public String getOrigine() { return origine; }
    public String getDestination() { return destination; }
    public String getEtat() { return etat; }
    public double getPrix() { return prix; }
}