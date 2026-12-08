import activeRecord.DBConnection;
import org.junit.jupiter.api.Test;
import java.sql.Connection;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

public class TestDBConnection {

    @Test
    public void testSingleton() {
        DBConnection db1 = DBConnection.getInstance();
        DBConnection db2 = DBConnection.getInstance();

        assertSame(db1, db2);
    }

    @Test
    public void testConnexionUnique() throws SQLException {
        DBConnection db = DBConnection.getInstance();
        db.setNomDB("testpersonne");

        Connection c1 = db.getConnection();
        Connection c2 = db.getConnection();

        assertSame(c1, c2);
        assertFalse(c1.isClosed());
    }

    @Test
    public void testTypeConnexion() throws SQLException {
        DBConnection db = DBConnection.getInstance();
        db.setNomDB("testpersonne");

        Connection connexion = db.getConnection();

        assertNotNull(connexion);
        assertInstanceOf(Connection.class, connexion);
    }

    @Test
    public void testChangementBase() throws SQLException {
        DBConnection db = DBConnection.getInstance();

        db.setNomDB("testpersonne");
        Connection c1 = db.getConnection();

        assertEquals("testpersonne", c1.getCatalog());

        db.setNomDB("testpersonne2");
        Connection c2 = db.getConnection();

        assertNotSame(c1, c2);
        assertTrue(c1.isClosed());
        assertFalse(c2.isClosed());
        assertEquals("testpersonne2", c2.getCatalog());
    }
}
