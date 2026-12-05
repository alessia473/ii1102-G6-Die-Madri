package org.example;

import java.util.ArrayList;
import java.util.List;

public class Compagnie {
    private List<Vol> vols;
    private List<Passager> passagers;
    private List<Reservation> reservations;

    public Compagnie() {
        this.vols = new ArrayList<>();
        this.passagers = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }

    public void ajouterVol(Vol vol) {
        vols.add(vol);
    }

    public void ajouterPassager(Passager passager) {
        passagers.add(passager);
    }

    public void ajouterReservation(Reservation reservation) {
        reservations.add(reservation);
    }

    public List<Vol> getVols() {
        return vols;
    }

    public List<Passager> getPassagers() {
        return passagers;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }
}