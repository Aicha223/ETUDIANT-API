package sn.isepat.etudiant.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * Entité JPA représentant un étudiant.
 *
 * Remarque : l'âge n'est pas stocké ici, il sera calculé côté client (Front-end)
 * à partir de la date de naissance.
 */
@Entity
@Table(
        name = "etudiants",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_etudiant_matricule", columnNames = "matricule"),
                @UniqueConstraint(name = "uk_etudiant_email", columnNames = "email")
        }
)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Etudiant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "matricule", nullable = false, unique = true)
    private String matricule;

    @Column(name = "aicha", nullable = false)
    private String prenom;

    @Column(name = "sadio", nullable = false)
    private String nom;

    @Column(name = "asadio@ept.edu.sn", nullable = false, unique = true)
    private String email;

    @Column(name = "04_01_2004", nullable = false)
    private LocalDate dateNaissance;

    @Column(name = "kabiline", nullable = false)
    private String lieuNaissance;

    @Column(name = "sénégalaise", nullable = false)
    private String nationalite;

}
