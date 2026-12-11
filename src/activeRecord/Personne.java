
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

    public static ArrayList<Personne> findAll() throws SQLException {

        ArrayList<Personne> personnes = new ArrayList<>();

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

    public static ArrayList<Personne> findByName(String nom) throws SQLException {

        ArrayList<Personne> personnes = new ArrayList<>();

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

    public static void createTable() throws SQLException {
        Connection connexion = DBConnection.getInstance().getConnection();

        String sql = """
            CREATE TABLE Personne (
                id INTEGER AUTO_INCREMENT,
                nom VARCHAR(40) NOT NULL,
                prenom VARCHAR(40) NOT NULL,
                PRIMARY KEY (id)
            )
            """;

        try (Statement stmt = connexion.createStatement()) {
            stmt.executeUpdate(sql);
        }
    }

    public static void deleteTable() throws SQLException {
        Connection connexion = DBConnection.getInstance().getConnection();

        String sql = "DROP TABLE IF EXISTS Personne";

        try (Statement stmt = connexion.createStatement()) {
            stmt.executeUpdate(sql);
        }
    }

    public void delete() throws SQLException {

        if (this.id == -1) {
            return;
        }

        Connection connexion = DBConnection.getInstance().getConnection();

        String sql = "DELETE FROM Personne WHERE id = ?";

        try (PreparedStatement stmt = connexion.prepareStatement(sql)) {
            stmt.setInt(1, this.id);
            stmt.executeUpdate();
        }

        this.id = -1;
    }


    public void save() throws SQLException {
        if (this.id == -1) {
            saveNew();
        } else {
            update();
        }
    }

    private void saveNew() throws SQLException {

        Connection connexion = DBConnection.getInstance().getConnection();

        String sql = "INSERT INTO Personne (nom, prenom) VALUES (?, ?)";

        try (PreparedStatement stmt = connexion.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, this.nom);
            stmt.setString(2, this.prenom);

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    this.id = rs.getInt(1);
                } else {
                    throw new SQLException("ID généré introuvable");
                }
            }
        }
    }

    private void update() throws SQLException {

        Connection connexion = DBConnection.getInstance().getConnection();

        String sql = "UPDATE Personne SET nom = ?, prenom = ? WHERE id = ?";

        try (PreparedStatement stmt = connexion.prepareStatement(sql)) {

            stmt.setString(1, this.nom);
            stmt.setString(2, this.prenom);
            stmt.setInt(3, this.id);

            stmt.executeUpdate();
        }
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    @Override
    public String toString() {
        return "id=" + id + "| nom=" + nom + " | prenom=" + prenom;
    }
}
