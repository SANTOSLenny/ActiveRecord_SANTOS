package activeRecord;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Film {

    private int id;
    private String titre;
    private int id_rea;

    public Film(String titre, Personne realisateur) {
        this.id = -1;
        this.titre = titre;
        this.id_rea = realisateur.getId();
    }

    private Film(int id, String titre, int id_real) {
        this.id = id;
        this.titre = titre;
        this.id_rea = id_real;
    }

    public int getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public int getId_rea() {
        return id_rea;
    }


    public static Film findById(int id) throws SQLException {

        Connection connexion = DBConnection.getInstance().getConnection();

        String sql = "SELECT * FROM Film WHERE id = ?";

        try (PreparedStatement stmt = connexion.prepareStatement(sql)) {
            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    return new Film(
                            rs.getInt("id"),
                            rs.getString("titre"),
                            rs.getInt("id_rea")
                    );
                }
            }
        }

        return null;
    }

    public Personne getRealisateur() throws SQLException {
        return Personne.findById(this.id_rea);
    }

    public static void createTable() throws SQLException {

        Connection connexion = DBConnection.getInstance().getConnection();

        String sql = """
            CREATE TABLE Film (
                id INT NOT NULL AUTO_INCREMENT,
                titre VARCHAR(100),
                id_rea INT,
                PRIMARY KEY (id),
                FOREIGN KEY (id_rea) REFERENCES Personne(id)
            )
            """;

        try (PreparedStatement stmt = connexion.prepareStatement(sql)) {
            stmt.executeUpdate();
        }
    }

    public static void deleteTable() throws SQLException {

        Connection connexion = DBConnection.getInstance().getConnection();

        String sql = "DROP TABLE IF EXISTS Film";

        try (PreparedStatement stmt = connexion.prepareStatement(sql)) {
            stmt.executeUpdate();
        }
    }


    public void save() throws SQLException, RealisateurAbsentException {

        if (this.id_rea == -1) {
            throw new RealisateurAbsentException();
        }

        if (this.id == -1) {
            saveNew();
        } else {
            update();
        }
    }

    private void saveNew() throws SQLException, RealisateurAbsentException {

        if (this.id_rea == -1) {
            throw new RealisateurAbsentException();
        }

        Connection connexion = DBConnection.getInstance().getConnection();

        String sql = "INSERT INTO Film (titre, id_rea) VALUES (?, ?)";

        try (PreparedStatement stmt = connexion.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, this.titre);
            stmt.setInt(2, this.id_rea);

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    this.id = rs.getInt(1);
                }
            }
        }
    }

    public void update() throws SQLException, RealisateurAbsentException {

        if (this.id_rea == -1) {
            throw new RealisateurAbsentException();
        }

        Connection connexion = DBConnection.getInstance().getConnection();

        String sql = "UPDATE Film SET titre = ?, id_rea = ? WHERE id = ?";

        try (PreparedStatement stmt = connexion.prepareStatement(sql)) {

            stmt.setString(1, this.titre);
            stmt.setInt(2, this.id_rea);
            stmt.setInt(3, this.id);

            stmt.executeUpdate();
        }
    }

    public void delete() throws SQLException {

        Connection connexion = DBConnection.getInstance().getConnection();

        String sql = "DELETE FROM Film WHERE id = ?";

        try (PreparedStatement stmt = connexion.prepareStatement(sql)) {

            stmt.setInt(1, this.id);

            stmt.executeUpdate();
        }
        this.id = -1;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public void setRealisateur(Personne realisateur) {
        this.id_rea = realisateur.getId();
    }


    public static List<Film> findByRealisateur(Personne p) throws SQLException {

        List<Film> films = new ArrayList<>();

        Connection connexion = DBConnection.getInstance().getConnection();

        String sql = "SELECT * FROM Film WHERE id_rea = ?";

        try (PreparedStatement stmt = connexion.prepareStatement(sql)) {

            stmt.setInt(1, p.getId());

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    Film film = new Film(
                            rs.getInt("id"),
                            rs.getString("titre"),
                            rs.getInt("id_rea")
                    );
                    films.add(film);
                }
            }
        }
        return films;
    }

    @Override
    public String toString() {
        return "id=" + id + "| titre=" + titre + " | id_rea=" + id_rea;
    }
}
