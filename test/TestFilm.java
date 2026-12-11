import activeRecord.DBConnection;
import activeRecord.Film;
import activeRecord.Personne;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

public class TestFilm {

    @BeforeEach
    public void setUp() throws SQLException {
        DBConnection.getInstance().setNomDB("testpersonne");
    }

    @Test
    public void testFindById() throws SQLException {

        Film film = Film.findById(2);

        assertNotNull(film);
        assertEquals(2, film.getId());
        assertEquals("Alien", film.getTitre());
        assertEquals(2, film.getId_rea());
    }

    @Test
    public void testFindByIdInexistant() throws SQLException {

        Film film = Film.findById(999);

        assertNull(film);
    }

    @Test
    public void testGetRealisateur() throws SQLException {

        Film film = Film.findById(1);

        assertNotNull(film);

        Personne realisateur = film.getRealisateur();

        assertNotNull(realisateur);
        assertEquals(1, realisateur.getId());
        assertEquals("Spielberg", realisateur.getNom());
        assertEquals("Steven", realisateur.getPrenom());
    }

    @Test
    public void testMemeRealisateur() throws SQLException {

        Film film1 = Film.findById(1);
        Film film2 = Film.findById(3);

        assertNotNull(film1);
        assertNotNull(film2);

        Personne realisateur1 = film1.getRealisateur();
        Personne realisateur2 = film2.getRealisateur();

        assertNotNull(realisateur1);
        assertNotNull(realisateur2);
        assertEquals(realisateur1.getId(), realisateur2.getId());
        assertEquals("Spielberg", realisateur1.getNom());
    }
}