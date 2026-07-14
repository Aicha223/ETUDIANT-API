package sn.isepat.etudiant.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI etudiantApiOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de gestion des étudiants - ISEP-AT")
                        .description("API REST CRUD permettant d'ajouter, modifier, supprimer, "
                                + "rechercher et lister les étudiants de l'ISEP-AT.")
                        .version("v1.0")
                        .contact(new Contact()
                                .name("Aicha sadio")
                                .email("asadio@ept.edu.sn")));
    }

}
