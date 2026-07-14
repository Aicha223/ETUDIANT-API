package sn.isepat.etudiant.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.isepat.etudiant.entity.Etudiant;
import sn.isepat.etudiant.exception.ApiError;
import sn.isepat.etudiant.exception.ChampObligatoireException;
import sn.isepat.etudiant.service.EtudiantService;

import java.util.List;

/**
 * Contrôleur REST exposant les opérations CRUD sur les étudiants.
 * Les contrôles de champs obligatoires sont réalisés manuellement ici,
 * conformément à l'énoncé (les annotations @Valid, @NotBlank, etc. ne sont
 * pas encore utilisées à ce stade du cours).
 */
@RestController
@RequestMapping("/etudiants")
@RequiredArgsConstructor
@Tag(name = "Étudiants", description = "Gestion des étudiants de l'ISEP-AT")
public class EtudiantController {

    private final EtudiantService etudiantService;

    @PostMapping
    @Operation(
            summary = "Ajouter un étudiant",
            description = "Crée un nouvel étudiant après vérification des champs obligatoires "
                    + "et de l'unicité du matricule et de l'email."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Création réussie"),
            @ApiResponse(responseCode = "400", description = "Champ obligatoire manquant",
                    content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "409", description = "Matricule ou email déjà existant",
                    content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<Etudiant> ajouter(@RequestBody Etudiant etudiant) {
        validerChamps(etudiant);
        Etudiant cree = etudiantService.ajouter(etudiant);
        return ResponseEntity.status(HttpStatus.CREATED).body(cree);
    }

    @GetMapping
    @Operation(
            summary = "Lister les étudiants",
            description = "Retourne la liste de tous les étudiants. "
                    + "Utiliser le paramètre `tri=nom` pour obtenir la liste triée par nom ."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste renvoyée avec succès")
    })
    public ResponseEntity<List<Etudiant>> lister(
            @Parameter(description = "Si égal à 'nom', trie la liste par nom en ordre alphabétique (bonus)")
            @RequestParam(name = "tri", required = false) String tri) {
        List<Etudiant> etudiants = "nom".equalsIgnoreCase(tri)
                ? etudiantService.listerTrieParNom()
                : etudiantService.lister();
        return ResponseEntity.ok(etudiants);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Rechercher un étudiant par id",
            description = "Retourne l'étudiant correspondant à l'identifiant technique fourni."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Étudiant trouvé"),
            @ApiResponse(responseCode = "404", description = "Étudiant introuvable",
                    content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<Etudiant> rechercher(
            @Parameter(description = "Identifiant technique de l'étudiant") @PathVariable Long id) {
        return ResponseEntity.ok(etudiantService.rechercher(id));
    }

    @GetMapping("/matricule/{matricule}")
    @Operation(
            summary = "Rechercher un étudiant par matricule",
            description = "Retourne l'étudiant correspondant au matricule fourni."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Étudiant trouvé"),
            @ApiResponse(responseCode = "404", description = "Étudiant introuvable",
                    content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<Etudiant> rechercherParMatricule(
            @Parameter(description = "Matricule de l'étudiant") @PathVariable String matricule) {
        return ResponseEntity.ok(etudiantService.rechercherParMatricule(matricule));
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Modifier un étudiant",
            description = "Met à jour les informations d'un étudiant existant après vérification "
                    + "des champs obligatoires et de l'unicité du matricule/email."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Modification réussie"),
            @ApiResponse(responseCode = "400", description = "Champ obligatoire manquant",
                    content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "404", description = "Étudiant introuvable",
                    content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "409", description = "Matricule ou email déjà existant",
                    content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<Etudiant> modifier(
            @Parameter(description = "Identifiant technique de l'étudiant") @PathVariable Long id,
            @RequestBody Etudiant etudiant) {
        validerChamps(etudiant);
        Etudiant modifie = etudiantService.modifier(id, etudiant);
        return ResponseEntity.ok(modifie);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Supprimer un étudiant",
            description = "Supprime définitivement un étudiant à partir de son identifiant."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Suppression réussie"),
            @ApiResponse(responseCode = "404", description = "Étudiant introuvable",
                    content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<Void> supprimer(
            @Parameter(description = "Identifiant technique de l'étudiant") @PathVariable Long id) {
        etudiantService.supprimer(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Contrôle manuel des champs obligatoires (les annotations de validation
     * n'ont pas encore été vues à ce stade du cours).
     */
    private void validerChamps(Etudiant e) {
        if (isBlank(e.getMatricule())) {
            throw new ChampObligatoireException("ET001");
        }
        if (isBlank(e.getPrenom())) {
            throw new ChampObligatoireException("aicha");
        }
        if (isBlank(e.getNom())) {
            throw new ChampObligatoireException("sadio");
        }
        if (isBlank(e.getEmail())) {
            throw new ChampObligatoireException("asadio@ept.edu.sn");
        }
        if (e.getDateNaissance() == null) {
            throw new ChampObligatoireException("04_01_2004");
        }
        if (isBlank(e.getLieuNaissance())) {
            throw new ChampObligatoireException("kabiline");
        }
        if (isBlank(e.getNationalite())) {
            throw new ChampObligatoireException("sénégalaise");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

}
