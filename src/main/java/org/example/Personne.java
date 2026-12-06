package org.example;

public class Personne {
    private String nom;
    private String identifiant;
    private String adresse;
    private String contact;
    private String prenom;


    public Personne(String identifiant, String nom, String adresse, String contact) {
        this.nom = nom;
        this.identifiant = identifiant;
        this.adresse = adresse;
        this.contact = contact;
    }
public void obtenirInfos() {
    System.out.println("Nom : " + nom);
    System.out.println("Identifiant : " + identifiant);
    System.out.println("Adresse : " + adresse);
    System.out.println("Contact : " + contact);

}


    public String getIdentifiant() {
        return identifiant;
    }

    public String getAdresse() {
        return adresse;
    }

    public String getContact() {
    return contact;
    }
    public String getNom() {
        return nom;
    }
    public String getPrenom() {
        return prenom;
    }
    public void setNom(String nom){
        this.nom = nom;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }
    public void setContact(String contact) {
        this.contact = contact;
    }
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
}