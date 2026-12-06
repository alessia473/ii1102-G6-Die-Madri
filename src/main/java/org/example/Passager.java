package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Passager extends Personne {
    private String passeport;
    private List<Reservation> reservations;

    public Passager(String identifiant, String nom, String adresse, String contact, String passeport) {
        super(identifiant, nom, adresse, contact);
        this.passeport = passeport;
        this.reservations = new ArrayList<>();
    }

    public String getPasseport() {
        return passeport;
    }

    public void setPasseport(String passeport) {
        this.passeport = passeport;
    }

    public void ajouterReservation(Reservation reservation) {
        reservations.add(reservation);
    }

    public List<Reservation> obtenirReservations() {
        return Collections.unmodifiableList(reservations);
    }

    public Reservation obtenirReservations(int numeroReservation) {
        for (Reservation r : reservations) {
            if (r.getNumeroReservation() == numeroReservation) {                return r;
            }
        }
        return null;
    }

    public boolean annulerReservation(int numeroReservation) {
        for (Reservation r : reservations) {
            if (r.getNumeroReservation() == numeroReservation && !"ANNULEE".equals(r.getStatut())) {
                r.setStatut("ANNULEE");
                return true;
            }
        }
        return false;
    }
}