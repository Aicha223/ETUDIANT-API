package sn.isepat.etudiant.exception;

/** Levée en cas de matricule ou email déjà existant -> HTTP 409 Conflict. */
public class ConflitException extends RuntimeException {

    public ConflitException(String message) {
        super(message);
    }

}
