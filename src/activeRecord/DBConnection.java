package activeRecord;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static DBConnection instance;

    private Connection connection;

    private final String serveur = "127.0.0.1";
    private final String port = "3306";
    private final String utilisateur = "root";
    private final String motDePasse = "";
    private String nomDB = "testpersonne";

    private DBConnection() {
    }

    public static DBConnection getInstance() {
        if (instance == null) {
            instance = new DBConnection();
        }
        return instance;
    }

    public Connection getConnection() throws SQLException {

        if (connection == null || connection.isClosed()) {
            String url = "jdbc:mysql://" + serveur + ":" + port + "/" + nomDB;

            connection = DriverManager.getConnection(url, utilisateur, motDePasse);
        }

        return connection;
    }

    public void setNomDB(String nomDB) throws SQLException {

        if (connection != null && !connection.isClosed()) {
            connection.close();
        }

        connection = null;
        this.nomDB = nomDB;
    }
}
