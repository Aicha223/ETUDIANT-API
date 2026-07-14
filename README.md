# API de gestion des étudiants – ISEP-AT

API REST CRUD développée avec **Spring Boot 3**, **Spring Data JPA**, **MySQL**, **Lombok** et
**Springdoc OpenAPI (Swagger)**, réalisée dans le cadre du TP « Développement d'API REST CRUD
avec Spring Boot » (Dr Samba SIDIBE).

## 1. Architecture

```
sn.isepat.etudiant
 ├── entity/        -> Etudiant (entité JPA)
 ├── repository/     -> EtudiantRepository (Spring Data JPA)
 ├── service/         -> EtudiantService (logique métier : unicité, existence)
 ├── controller/      -> EtudiantController (contrôles manuels + endpoints REST)
 ├── exception/       -> Exceptions métier + gestionnaire global (ApiError, 400/404/409)
 └── config/          -> OpenApiConfig (métadonnées Swagger)
```

## 2. Prérequis

- Java 17+
- Maven 3.9+
- Un serveur MySQL (ou adapter le driver dans `pom.xml` pour PostgreSQL)

## 3. Configuration des bases de données

Deux profils sont fournis :

| Profil | Fichier | Base de données |
|---|---|---|
| `dev` | `application-dev.properties` | `isepat_dev` (localhost) |
| `prod` | `application-prod.properties` | `isepat_cloud` (variables d'env `DB_HOST`, `DB_USERNAME`, `DB_PASSWORD`...) |

Le profil actif par défaut est `dev` (voir `application.properties`).
Pour lancer en profil prod :

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```

Créer au préalable la base `isepat_dev` dans MySQL (ou laisser
`createDatabaseIfNotExist=true` s'en charger en local) :

```sql
CREATE DATABASE IF NOT EXISTS isepat_dev;
```

## 4. Lancer le projet

```bash
mvn clean install
mvn spring-boot:run
```

L'API démarre sur `http://localhost:8080`.

## 5. Swagger UI

Une fois l'application démarrée :

- Documentation interactive : `http://localhost:8080/swagger-ui.html`
- Spécification OpenAPI JSON : `http://localhost:8080/api-docs`

## 6. Endpoints

| Méthode | URL | Description | Codes possibles |
|---|---|---|---|
| POST | `/etudiants` | Ajouter un étudiant | 201, 400, 409 |
| GET | `/etudiants` | Lister les étudiants (`?tri=nom` pour trier, bonus) | 200 |
| GET | `/etudiants/{id}` | Rechercher un étudiant par id | 200, 404 |
| GET | `/etudiants/matricule/{matricule}` | Rechercher par matricule (bonus) | 200, 404 |
| PUT | `/etudiants/{id}` | Modifier un étudiant | 200, 400, 404, 409 |
| DELETE | `/etudiants/{id}` | Supprimer un étudiant | 204, 404 |

Format d'erreur standard :
```json
{ "code": 400, "msg": "Le matricule est obligatoire." }
```

## 7. Scénarios de test (repris de l'énoncé)

**Test 1 – Ajout réussi**
```bash
curl -X POST http://localhost:8080/etudiants \
  -H "Content-Type: application/json" \
  -d '{
    "matricule": "ET001",
    "prenom": "Moussa",
    "nom": "Diallo",
    "email": "moussa@universite.sn",
    "dateNaissance": "2003-04-15",
    "lieuNaissance": "Thiès",
    "nationalite": "Sénégalaise"
  }'
```
→ `201 Created`

**Test 2 – Matricule déjà existant** : renvoyer la même requête avec un email différent
→ `409 Conflict`

**Test 3 – Email déjà existant** : renvoyer la même requête avec un matricule différent mais le même email
→ `409 Conflict`

**Test 4 – Champ obligatoire manquant** (ex. `"prenom": ""`)
→ `400 Bad Request`

**Test 5 – Recherche d'un étudiant inexistant**
```bash
curl http://localhost:8080/etudiants/100
```
→ `404 Not Found`

**Test 6 – Suppression réussie**
```bash
curl -X DELETE http://localhost:8080/etudiants/1
```
→ `204 No Content`

Toutes ces vérifications peuvent être exécutées directement via **Swagger UI**
(`http://localhost:8080/swagger-ui.html`), en s'y connectant et en cliquant sur
« Try it out » pour chaque endpoint.

## 8. Fonctionnalités bonus implémentées

- `GET /etudiants/matricule/{matricule}` : recherche d'un étudiant par matricule.
- `GET /etudiants?tri=nom` : liste des étudiants triée par nom en ordre alphabétique.

## 9. Tests unitaires

Un test unitaire du service (`EtudiantServiceTest`) est fourni, couvrant :
- l'ajout réussi,
- le rejet en cas de matricule déjà existant,
- le rejet en cas d'id introuvable.

```bash
mvn test
```
