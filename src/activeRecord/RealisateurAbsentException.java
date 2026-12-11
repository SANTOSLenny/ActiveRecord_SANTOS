package activeRecord;

public class RealisateurAbsentException extends Exception {

    public RealisateurAbsentException() {
        super("Le réalisateur du film n'est pas enregistré");
    }
}
