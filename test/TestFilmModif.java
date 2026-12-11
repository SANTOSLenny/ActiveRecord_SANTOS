import activeRecord.DBConnection;
import activeRecord.Film;
import activeRecord.Personne;
import activeRecord.RealisateurAbsentException;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

public class TestFilmModif {

    @BeforeEach
    public void setUp() throws SQLException {

        DBConnection.getInstance().setNomDB("testpersonne2");

        Film.deleteTable();
        Personne.deleteTable();

        Personne.createTable();
        Film.createTable();
    }

    @AfterEach
    public void tearDown() throws SQLException {

        Film.deleteTable();
        Personne.deleteTable();
    }

    @Test
    public void testCreationTable() throws SQLException {
        Film film = Film.findById(1);

        assertNull(film);
    }

    @Test
    public void testSaveNew() throws SQLException, RealisateurAbsentException {

        Personne realisateur = new Personne("Scott", "Ridley");
        realisateur.save();

        Film film = new Film("Alien", realisateur);
        film.save();

        assertNotEquals(-1, film.getId());

        Film filmBDD = Film.findById(film.getId());

        assertNotNull(filmBDD);
        assertEquals("Alien", filmBDD.getTitre());
        assertEquals(realisateur.getId(), filmBDD.getId_rea());
    }

    @Test
    public void testUpdate() throws SQLException, RealisateurAbsentException {

        Personne realisateur = new Personne("Scott", "Ridley");
        realisateur.save();

        Film film = new Film("Alien", realisateur);
        film.save();

        film.setTitre("Alien - Version modifiée");
        film.save();

        Film filmBDD = Film.findById(film.getId());

        assertNotNull(filmBDD);
        assertEquals("Alien - Version modifiée", filmBDD.getTitre());
    }

    @Test
    public void testDelete() throws SQLException, RealisateurAbsentException {

        Personne realisateur = new Personne("Spielberg", "Steven");
        realisateur.save();

        Film film = new Film("Jurassic Park", realisateur);
        film.save();

        int idFilm = film.getId();

        film.delete();

        assertEquals(-1, film.getId());
        assertNull(Film.findById(idFilm));
    }

    @Test
    public void testRealisateurAbsent() {

        Personne realisateur = new Personne("Nolan", "Christopher");

        Film film = new Film("Inception", realisateur);

        assertThrows(RealisateurAbsentException.class, film::save);
    }

    @Test
    public void testUpdateRealisateurAbsent()
            throws SQLException, RealisateurAbsentException {

        Personne realisateur = new Personne("Scott", "Ridley");
        realisateur.save();

        Film film = new Film("Alien", realisateur);
        film.save();

        Personne autreRealisateur = new Personne("Nolan", "Christopher");
        film.setRealisateur(autreRealisateur);

        assertThrows(RealisateurAbsentException.class, film::update);
    }

    @Test
    public void testFindByRealisateur()
            throws SQLException, RealisateurAbsentException {

        Personne realisateur = new Personne("Spielberg", "Steven");
        realisateur.save();

        Film film1 = new Film("Arche perdue", realisateur);
        film1.save();

        Film film2 = new Film("Temple Maudit", realisateur);
        film2.save();

        List<Film> films = Film.findByRealisateur(realisateur);

        assertEquals(2, films.size());
        assertEquals("Arche perdue", films.get(0).getTitre());
        assertEquals("Temple Maudit", films.get(1).getTitre());
    }

    @Test
    public void testFindByRealisateurSansFilm() throws SQLException {

        Personne realisateur = new Personne("Kubrick", "Stanley");
        realisateur.save();

        List<Film> films = Film.findByRealisateur(realisateur);

        assertTrue(films.isEmpty());
    }

    @Test
    public void testFilmAvecRealisateurNonEnregistre() throws SQLException {

        Personne realisateur = new Personne("Nolan", "Christopher");

        Film film = new Film("Inception", realisateur);

        assertEquals(-1, realisateur.getId());
        assertEquals(-1, film.getId_rea());

        assertThrows(RealisateurAbsentException.class, film::save);

        assertEquals(-1, film.getId());
    }

    @Test
    public void testFilmAvecRealisateurEnregistreApres()
            throws SQLException, RealisateurAbsentException {

        Personne realisateur = new Personne("Nolan", "Christopher");

        Film film = new Film("Inception", realisateur);
        realisateur.save();
        assertNotEquals(-1, realisateur.getId());
        assertEquals(-1, film.getId_rea());

        film.setRealisateur(realisateur);
        film.save();

        assertNotEquals(-1, film.getId());

        Film filmBDD = Film.findById(film.getId());
        assertNotNull(filmBDD);
        assertEquals(realisateur.getId(), filmBDD.getId_rea());

        Personne realisateurBDD = filmBDD.getRealisateur();

        assertNotNull(realisateurBDD);
        assertEquals("Nolan", realisateurBDD.getNom());
    }
}