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
}