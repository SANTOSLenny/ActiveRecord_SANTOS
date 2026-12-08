
package activeRecord;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Personne {

    private int id;
    private String nom;
    private String prenom;

    public Personne(String nom, String prenom) {
        this.id = -1;
        this.nom = nom;
        this.prenom = prenom;
    }

    private Personne(int id, String nom, String prenom) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public static List<Personne> findAll() throws SQLException {

        List<Personne> personnes = new ArrayList<>();

        Connection connexion = DBConnection.getInstance().getConnection();

        String sql = "SELECT * FROM Personne";

        try (PreparedStatement stmt = connexion.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Personne p = new Personne(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom")
                );

                personnes.add(p);
            }
        }

        return personnes;
    }

    public static Personne findById(int id) throws SQLException {

        Connection connexion = DBConnection.getInstance().getConnection();

        String sql = "SELECT * FROM Personne WHERE id = ?";

        try (PreparedStatement stmt = connexion.prepareStatement(sql)) {
            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Personne(
                            rs.getInt("id"),
                            rs.getString("nom"),
                            rs.getString("prenom")
                    );
                }
            }
        }

        return null;
    }

    public static List<Personne> findByName(String nom) throws SQLException {

        List<Personne> personnes = new ArrayList<>();

        Connection connexion = DBConnection.getInstance().getConnection();

        String sql = "SELECT * FROM Personne WHERE nom = ?";

        try (PreparedStatement stmt = connexion.prepareStatement(sql)) {
            stmt.setString(1, nom);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Personne p = new Personne(
                            rs.getInt("id"),
                            rs.getString("nom"),
                            rs.getString("prenom")
                    );

                    personnes.add(p);
                }
            }
        }
        return personnes;
    }
}
