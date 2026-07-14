package sn.isepat.etudiant.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.isepat.etudiant.entity.Etudiant;

import java.util.List;
import java.util.Optional;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {

    /** Vérifie l'existence d'un matricule. */
    boolean existsByMatricule(String matricule);

    /** Vérifie l'existence d'un email. */
    boolean existsByEmail(String email);

    /** Bonus : recherche d'un étudiant par matricule. */
    Optional<Etudiant> findByMatricule(String matricule);

    /** Bonus : tri de la liste des étudiants par nom (ordre alphabétique). */
    List<Etudiant> findAllByOrderByNomAsc();

}
