package org.example;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Bonus séance 2 : sauvegarde et lecture des vols et des passagers dans une base de données (JDBC).
 * Le code est le même pour H2 et MySQL : seule l'URL de connexion change.
 */
public class BaseDeDonnees {

    /** Adresse de la base utilisée par l'application : un fichier H2 dans le dossier data/. */
    public static final String URL_PAR_DEFAUT = "jdbc:h2:./data/compagnie";

    // ===== Connexion =====

    /** Ouvre une connexion à la base et crée les tables si elles n'existent pas encore (schema.sql). */
    public static Connection connectDB(String url) throws SQLException {
        Connection connexion = DriverManager.getConnection(url);
        creerTables(connexion);
        return connexion;
    }

    /** Exécute une à une les instructions du fichier src/main/resources/schema.sql. */
    private static void creerTables(Connection connexion) throws SQLException {
        String script;
        try (InputStream entree = BaseDeDonnees.class.getResourceAsStream("/schema.sql")) {
            if (entree == null) {
                throw new SQLException("schema.sql introuvable dans src/main/resources");
            }
            script = new String(entree.readAllBytes(), StandardCharsets.UTF_8).replace("\uFEFF", "");
        } catch (IOException e) {
            throw new SQLException("lecture de schema.sql impossible", e);
        }
        try (Statement instruction = connexion.createStatement()) {
            for (String requete : script.split(";")) {
                if (!requete.isBlank()) {
                    instruction.execute(requete);
                }
            }
        }
    }

    // ===== Vols =====

    /** Enregistre les vols dans la table vols : ajout d'un nouveau vol, mise à jour d'un vol déjà présent. */
    public static void exportFlights(Connection connexion, List<Vol> vols) throws SQLException {
        String miseAJour = "UPDATE vols SET origine = ?, destination = ?, etat = ?, date_heure_depart = ?, "
                + "date_heure_arrivee = ?, prix = ? WHERE numero_vol = ?";
        String ajout = "INSERT INTO vols (origine, destination, etat, date_heure_depart, "
                + "date_heure_arrivee, prix, numero_vol) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement update = connexion.prepareStatement(miseAJour);
             PreparedStatement insert = connexion.prepareStatement(ajout)) {
            for (Vol vol : vols) {
                remplirVol(update, vol);
                if (update.executeUpdate() == 0) { // aucun vol avec ce numéro : on l'ajoute
                    remplirVol(insert, vol);
                    insert.executeUpdate();
                }
            }
        }
    }

    /** Remplit les 7 « ? » d'une requête sur les vols, dans l'ordre des colonnes ci-dessus. */
    private static void remplirVol(PreparedStatement requete, Vol vol) throws SQLException {
        requete.setString(1, vol.getOrigine());
        requete.setString(2, vol.getDestination());
        requete.setString(3, vol.getEtat());
        requete.setTimestamp(4, Timestamp.valueOf(vol.getDateHeureDepart()));
        requete.setTimestamp(5, vol.getDateHeureArrivee() == null ? null : Timestamp.valueOf(vol.getDateHeureArrivee()));
        requete.setDouble(6, vol.getPrix());
        requete.setString(7, vol.getNumeroVol());
    }

    /** Lit tous les vols de la table vols, triés par numéro. */
    public static List<Vol> importFlightsDB(Connection connexion) throws SQLException {
        List<Vol> vols = new ArrayList<>();
        String requete = "SELECT * FROM vols ORDER BY numero_vol";
        try (Statement instruction = connexion.createStatement();
             ResultSet resultat = instruction.executeQuery(requete)) {
            while (resultat.next()) {
                Timestamp arrivee = resultat.getTimestamp("date_heure_arrivee");
                LocalDateTime dateArrivee = arrivee == null ? null : arrivee.toLocalDateTime();
                vols.add(new Vol(
                        resultat.getString("numero_vol"),
                        resultat.getString("origine"),
                        resultat.getString("destination"),
                        resultat.getString("etat"),
                        resultat.getTimestamp("date_heure_depart").toLocalDateTime(),
                        dateArrivee,
                        resultat.getDouble("prix")));
            }
        }
        return vols;
    }

    // ===== Passagers =====

    /** Enregistre les passagers dans la table passagers : ajout ou mise à jour selon le passeport. */
    public static void saveListPassengers(Connection connexion, List<Passager> passagers) throws SQLException {
        String miseAJour = "UPDATE passagers SET identifiant = ?, nom = ?, prenom = ?, adresse = ?, contact = ? "
                + "WHERE passeport = ?";
        String ajout = "INSERT INTO passagers (identifiant, nom, prenom, adresse, contact, passeport) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement update = connexion.prepareStatement(miseAJour);
             PreparedStatement insert = connexion.prepareStatement(ajout)) {
            for (Passager passager : passagers) {
                remplirPassager(update, passager);
                if (update.executeUpdate() == 0) {
                    remplirPassager(insert, passager);
                    insert.executeUpdate();
                }
            }
        }
    }

    /** Remplit les 6 « ? » d'une requête sur les passagers. Le prénom peut être null (colonne facultative). */
    private static void remplirPassager(PreparedStatement requete, Passager passager) throws SQLException {
        requete.setString(1, passager.getIdentifiant());
        requete.setString(2, passager.getNom());
        requete.setString(3, passager.getPrenom());
        requete.setString(4, passager.getAdresse());
        requete.setString(5, passager.getContact());
        requete.setString(6, passager.getPasseport());
    }

    /** Lit tous les passagers de la table passagers, triés par passeport. */
    public static List<Passager> importPassengersDB(Connection connexion) throws SQLException {
        List<Passager> passagers = new ArrayList<>();
        String requete = "SELECT * FROM passagers ORDER BY passeport";
        try (Statement instruction = connexion.createStatement();
             ResultSet resultat = instruction.executeQuery(requete)) {
            while (resultat.next()) {
                Passager passager = new Passager(
                        resultat.getString("identifiant"),
                        resultat.getString("nom"),
                        resultat.getString("adresse"),
                        resultat.getString("contact"),
                        resultat.getString("passeport"));
                passager.setPrenom(resultat.getString("prenom"));
                passagers.add(passager);
            }
        }
        return passagers;
    }
}