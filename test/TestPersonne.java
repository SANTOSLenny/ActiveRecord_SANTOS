import activeRecord.DBConnection;
import activeRecord.Personne;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TestPersonne {


    @BeforeEach
    public void setUp() throws SQLException {

        DBConnection.getInstance().setNomDB("testpersonne2");

        Personne.deleteTable();
        Personne.createTable();

        new Personne("Spielberg", "Steven").save();
        new Personne("Scott", "Ridley").save();
        new Personne("Kubrick", "Stanley").save();
        new Personne("Fincher", "David").save();
    }

    @AfterEach
    public void tearDown() throws SQLException {
        Personne.deleteTable();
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

    @Test
    public void testSaveNew() throws SQLException {

        Personne p = new Personne("Nolan", "Christopher");

        assertEquals(-1, p.getId());

        p.save();

        assertEquals(5, p.getId());

        Personne resultat = Personne.findById(p.getId());

        assertNotNull(resultat);
        assertEquals("Nolan", resultat.getNom());
        assertEquals("Christopher", resultat.getPrenom());
    }

    @Test
    public void testUpdate() throws SQLException {

        Personne p = Personne.findById(1);

        assertNotNull(p);

        p.setNom("SpielbergModifie");
        p.setPrenom("StevenModifie");

        p.save();

        Personne resultat = Personne.findById(1);

        assertNotNull(resultat);
        assertEquals("SpielbergModifie", resultat.getNom());
        assertEquals("StevenModifie", resultat.getPrenom());
        assertEquals(1, resultat.getId());
    }

    @Test
    public void testDelete() throws SQLException {

        Personne p = Personne.findById(1);

        assertNotNull(p);

        p.delete();

        assertEquals(-1, p.getId());
        assertNull(Personne.findById(1));
        assertEquals(3, Personne.findAll().size());
    }

    @Test
    public void testSaveApresDelete() throws SQLException {

        Personne p = Personne.findById(1);

        assertNotNull(p);

        p.delete();
        assertEquals(-1, p.getId());

        p.save();

        assertEquals(5, p.getId());
        assertNotNull(Personne.findById(5));
    }
}
