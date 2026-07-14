package sn.isepat.etudiant.exception;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Format standard des messages d'erreur renvoyés par l'API.
 * Exemple : {"code": 400, "msg": "Le matricule est obligatoire."}
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Corps de réponse standard en cas d'erreur")
public class ApiError {

    @Schema(description = "Code HTTP de l'erreur", example = "400")
    private int code;

    @Schema(description = "Message explicite de l'erreur", example = "Le matricule est obligatoire.")
    private String msg;

}
