package sn.isepat.etudiant.exception;

/** Levée quand un champ obligatoire est manquant -> HTTP 400 Bad Request. */
public class ChampObligatoireException extends RuntimeException {

    public ChampObligatoireException(String message) {
        super(message);
    }

}
