import activeRecord.DBConnection;
import activeRecord.Personne;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TestPersonne {

    @BeforeEach
    public void setUp() throws SQLException {
        DBConnection.getInstance().setNomDB("testpersonne");
    }

    @Test
    public void testFindAll() throws SQLException {

        List<Personne> personnes = Personne.findAll();

        assertEquals(4, personnes.size());
    }

    @Test
    public void testFindById() throws SQLException {

        Personne p = Personne.findById(1);

        assertNotNull(p);
        assertEquals(1, p.getId());
        assertEquals("Spielberg", p.getNom());
        assertEquals("Steven", p.getPrenom());
    }

    @Test
    public void testFindByIdInexistant() throws SQLException {

        Personne p = Personne.findById(999);

        assertNull(p);
    }

    @Test
    public void testFindByName() throws SQLException {

        List<Personne> personnes = Personne.findByName("Scott");

        assertEquals(1, personnes.size());
        assertEquals("Ridley", personnes.get(0).getPrenom());
        assertEquals(2, personnes.get(0).getId());
    }

    @Test
    public void testFindByNameInexistant() throws SQLException {

        List<Personne> personnes = Personne.findByName("Inconnu");

        assertTrue(personnes.isEmpty());
    }
}
