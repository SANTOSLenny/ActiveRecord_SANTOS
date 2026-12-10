package activeRecord;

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
}
