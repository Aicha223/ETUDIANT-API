package sn.isepat.etudiant.exception;

/** Levée quand l'étudiant recherché n'existe pas -> HTTP 404 Not Found. */
public class EtudiantNotFoundException extends RuntimeException {

    public EtudiantNotFoundException(Long id) {
        super("Aucun étudiant trouvé avec l'id " + id);
    }

    public EtudiantNotFoundException(String matricule) {
        super("Aucun étudiant trouvé avec le matricule " + matricule);
    }

}
