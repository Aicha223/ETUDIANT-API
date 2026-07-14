package sn.isepat.etudiant.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.isepat.etudiant.entity.Etudiant;
import sn.isepat.etudiant.exception.ConflitException;
import sn.isepat.etudiant.exception.EtudiantNotFoundException;
import sn.isepat.etudiant.repository.EtudiantRepository;

import java.util.List;

/**
 * Service métier pour la gestion des étudiants.
 * Les contrôles de champs obligatoires sont réalisés dans le contrôleur (cf. énoncé).
 * Ce service se charge des règles métier liées à la persistance (unicité, existence).
 */
@Service
@RequiredArgsConstructor
public class EtudiantService {

    private final EtudiantRepository etudiantRepository;

    /** Ajoute un nouvel étudiant après vérification de l'unicité du matricule et de l'email. */
    public Etudiant ajouter(Etudiant etudiant) {
        if (etudiantRepository.existsByMatricule(etudiant.getMatricule())) {
            throw new ConflitException("Le matricule existe déjà.");
        }
        if (etudiantRepository.existsByEmail(etudiant.getEmail())) {
            throw new ConflitException("L'email existe déjà.");
        }
        return etudiantRepository.save(etudiant);
    }

    /** Modifie un étudiant existant. */
    public Etudiant modifier(Long id, Etudiant donnees) {
        Etudiant existant = rechercher(id);

        // Si le matricule change, vérifier qu'il n'est pas déjà utilisé par un autre étudiant.
        if (!existant.getMatricule().equals(donnees.getMatricule())
                && etudiantRepository.existsByMatricule(donnees.getMatricule())) {
            throw new ConflitException("Le matricule existe déjà.");
        }

        // Si l'email change, vérifier qu'il n'est pas déjà utilisé par un autre étudiant.
        if (!existant.getEmail().equals(donnees.getEmail())
                && etudiantRepository.existsByEmail(donnees.getEmail())) {
            throw new ConflitException("L'email existe déjà.");
        }

        existant.setMatricule(donnees.getMatricule());
        existant.setPrenom(donnees.getPrenom());
        existant.setNom(donnees.getNom());
        existant.setEmail(donnees.getEmail());
        existant.setDateNaissance(donnees.getDateNaissance());
        existant.setLieuNaissance(donnees.getLieuNaissance());
        existant.setNationalite(donnees.getNationalite());

        return etudiantRepository.save(existant);
    }

    /** Supprime un étudiant par son id. */
    public void supprimer(Long id) {
        Etudiant existant = rechercher(id);
        etudiantRepository.delete(existant);
    }

    /** Recherche un étudiant par son id, lève une exception 404 si introuvable. */
    public Etudiant rechercher(Long id) {
        return etudiantRepository.findById(id)
                .orElseThrow(() -> new EtudiantNotFoundException(id));
    }

    /** Bonus : recherche un étudiant par son matricule. */
    public Etudiant rechercherParMatricule(String matricule) {
        return etudiantRepository.findByMatricule(matricule)
                .orElseThrow(() -> new EtudiantNotFoundException(matricule));
    }

    /** Liste tous les étudiants. */
    public List<Etudiant> lister() {
        return etudiantRepository.findAll();
    }

    /** Bonus : liste les étudiants triés par nom (ordre alphabétique). */
    public List<Etudiant> listerTrieParNom() {
        return etudiantRepository.findAllByOrderByNomAsc();
    }

}
