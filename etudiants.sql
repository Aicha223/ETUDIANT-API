CREATE DATABASE IF NOT EXISTS isepat_dev
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE isepat_dev;


CREATE TABLE IF NOT EXISTS etudiants (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    matricule       VARCHAR(255) NOT NULL,
    prenom          VARCHAR(255) NOT NULL,
    nom             VARCHAR(255) NOT NULL,
    email           VARCHAR(255) NOT NULL,
    date_naissance  DATE NOT NULL,
    lieu_naissance  VARCHAR(255) NOT NULL,
    nationalite     VARCHAR(255) NOT NULL,
    CONSTRAINT uk_etudiant_matricule UNIQUE (matricule),
    CONSTRAINT uk_etudiant_email UNIQUE (email)
    
);


INSERT INTO etudiants
    (matricule, prenom, nom, email, date_naissance, lieu_naissance, nationalite)
VALUES
    ('ET001', 'samba', 'Diong', 'samba@universite.sn', '2001-04-15', 'Thiès', 'Sénégalaise'),
    ('ET002', 'Aicha', 'sadio', 'asadio@universite.sn', '2004-01-04', 'kabiline', 'Sénégalaise'),
    ('ET003', 'Mamadou', 'Sow', 'mamadou.sow@universite.sn', '2004-01-20', 'Saint-Louis', 'Sénégalaise');


CREATE DATABASE IF NOT EXISTS isepat_cloud
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;