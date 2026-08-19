-- ============================================================
-- POULAILLER
-- Base MySQL / MariaDB
-- ============================================================

DROP DATABASE IF EXISTS poulailler;
CREATE DATABASE poulailler
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE poulailler;

-- ============================================================
-- 1. STATUT LOT
-- ============================================================

CREATE TABLE statutLot (
    id              INT AUTO_INCREMENT PRIMARY KEY,
    libelle             VARCHAR(120) NOT NULL
);


-- ============================================================
-- 2. LOT
-- ============================================================

CREATE TABLE lot (
    id              INT AUTO_INCREMENT PRIMARY KEY,
    nom             VARCHAR(120) NOT NULL,
    dateDebut       DATETIME NOT NULL,
    effectifInitial INT NOT NULL,
    effectifActuel  INT NOT NULL,
    idStatut        INT NOT NULL,
    prixAchat       DECIMAL(12,2) NOT NULL,
    fournisseur     VARCHAR(160),
    notes           TEXT,
    createdAt       TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updatedAt       TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP
                    ON UPDATE CURRENT_TIMESTAMP,

    FOREIGN KEY (idStatut) REFERENCES statutLot(id)
);

-- ============================================================
-- 18. OBSERVATIONLOT
-- ============================================================

CREATE TABLE observationLot (
    id             INT AUTO_INCREMENT PRIMARY KEY,
    idLot           INT NOT NULL,
    observation          VARCHAR(255) NOT NULL,
    date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (idLot) REFERENCES lot(id)
);

-- ============================================================
-- 3. CATEGORIES DE NOURRITURE
-- ============================================================

CREATE TABLE categorieNourriture (
    id             INT AUTO_INCREMENT PRIMARY KEY,
    nom            VARCHAR(120) NOT NULL,
    utiliseStades  BOOLEAN NOT NULL DEFAULT FALSE
);


-- ============================================================
-- 4. STADES DE NOURRITURE
-- ============================================================

CREATE TABLE stadeNourriture (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    idCategorie  INT NOT NULL,
    nom          VARCHAR(120) NOT NULL,

    FOREIGN KEY (idCategorie) REFERENCES categorieNourriture(id)
);


-- ============================================================
-- 19. UNITE
-- ============================================================

CREATE TABLE unite (
    id             INT AUTO_INCREMENT PRIMARY KEY,
    libelle            VARCHAR(120) NOT NULL
);


-- ============================================================
-- 5. TYPES DE NOURRITURE
-- ============================================================

CREATE TABLE typeNourriture (
    id             INT AUTO_INCREMENT PRIMARY KEY,
    nom            VARCHAR(120) NOT NULL,
    idCategorie    INT NOT NULL,
    idStade        INT,
    idUnite INT NOT NULL,

    FOREIGN KEY (idCategorie) REFERENCES categorieNourriture(id),
    FOREIGN KEY (idUnite) REFERENCES unite(id),
    FOREIGN KEY (idStade) REFERENCES stadeNourriture(id)
);


-- ============================================================
-- 6. HISTORIQUE DES PRIX DE NOURRITURE
-- ============================================================

CREATE TABLE prixNourriture (
    id                INT AUTO_INCREMENT PRIMARY KEY,
    idTypeNourriture  INT NOT NULL,
    prixkg            DECIMAL(12,2) NOT NULL,
    dateEffet         DATETIME NOT NULL,

    FOREIGN KEY (idTypeNourriture)  REFERENCES typeNourriture(id)
);


-- ============================================================
-- 7. STOCK NOURRITURE
-- ============================================================

CREATE TABLE stockNourriture (
    id                INT AUTO_INCREMENT PRIMARY KEY,
    idTypeNourriture  INT NOT NULL,
    quantiteActuelle  DECIMAL(12,2) NOT NULL DEFAULT 0,

    FOREIGN KEY (idTypeNourriture) REFERENCES typeNourriture(id)
);


-- ============================================================
-- 8. TYPES DE MOUVEMENTS DE STOCK
-- ============================================================

CREATE TABLE typeMouvementStock (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    libelle  VARCHAR(120) NOT NULL
);


-- ============================================================
-- 9. MOUVEMENTS DE STOCK
-- ============================================================

CREATE TABLE mouvementStock (
    id                              INT AUTO_INCREMENT PRIMARY KEY,
    idTypeNourriture                INT NOT NULL,
    date                        DATETIME NOT NULL,
    quantite                    DECIMAL(12,2) NOT NULL,
    idTypeMouvementStock        INT NOT NULL,
    prixAchat                   DECIMAL(12,2),

    FOREIGN KEY (idTypeNourriture) REFERENCES typeNourriture(id),
    FOREIGN KEY (idTypeMouvementStock) REFERENCES typeMouvementStock(id)
);


-- ============================================================
-- 10. CONSOMMATION JOURNALIERE
-- ============================================================

CREATE TABLE consommationJournaliere (
    id                INT AUTO_INCREMENT PRIMARY KEY,
    idLot             INT NOT NULL,
    date              DATETIME NOT NULL,
    idTypeNourriture  INT NOT NULL,
    quantite          DECIMAL(10,2) NOT NULL,

    FOREIGN KEY (idLot) REFERENCES lot(id)
);


-- ============================================================
-- 11. PESEE
-- ============================================================

CREATE TABLE pesee (
    id                INT AUTO_INCREMENT PRIMARY KEY,
    idLot             INT NOT NULL,
    date              DATETIME NOT NULL,
    poidsmoyen        DECIMAL(8,3) NULL,
    poidstotal        DECIMAL(10,2) NULL,
    nombreSujetsPeses INT NOT NULL,

    FOREIGN KEY (idLot) REFERENCES lot(id)
);


-- ============================================================
-- 12. TYPES DE VACCINS / TRAITEMENTS
-- ============================================================

CREATE TABLE typeVaccintraitement (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    libelle  VARCHAR(120) NOT NULL
);


-- ============================================================
-- 13. TYPE VACCIN
-- ============================================================

CREATE TABLE statutVaccinTraitement (
    id              INT AUTO_INCREMENT PRIMARY KEY,
    libelle         VARCHAR(120) NOT NULL
);

-- ============================================================
-- 14. VACCINS / TRAITEMENTS
-- ============================================================

CREATE TABLE vaccinTraitement (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    idLot    INT NOT NULL,
    date     DATETIME NOT NULL,
    idTypeVaccinTraitement   INT NOT NULL,
    produit  VARCHAR(222) NULL,
    cout     DECIMAL(12,2) NOT NULL,
    idStatut INT NOT NULL,
    notes    TEXT NULL,

    FOREIGN KEY (idLot) REFERENCES lot(id),
    FOREIGN KEY (idTypeVaccinTraitement) REFERENCES typeVaccintraitement(id),
    FOREIGN KEY (idStatut) REFERENCES statutVaccinTraitement(id)
);


-- ============================================================
-- 15. CAUSE MORTALITE
-- ============================================================

CREATE TABLE causeMortalite (
    id              INT AUTO_INCREMENT PRIMARY KEY,
    libelle             VARCHAR(120) NOT NULL
);


-- ============================================================
-- 16. MORTALITE
-- ============================================================

CREATE TABLE mortalite (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    idLot    INT NOT NULL,
    date     DATETIME NOT NULL,
    nombre   INT NOT NULL,
    idCause   INT NOT NULL,
    notes    TEXT NULL,

    FOREIGN KEY (idLot) REFERENCES lot(id),
    FOREIGN KEY (idCause) REFERENCES causeMortalite(id)
);

-- ============================================================
-- 17. VENTES
-- ============================================================

CREATE TABLE vente (
    id             INT AUTO_INCREMENT PRIMARY KEY,
    idLot          INT NOT NULL,
    date           DATETIME NOT NULL,
    quantiteVendue INT NOT NULL,
    poidsTotal     DECIMAL(10,2) NULL,
    prixTotal      DECIMAL(12,2) NOT NULL,
    acheteur       VARCHAR(160) NULL,

    FOREIGN KEY (idLot) REFERENCES lot(id)
);


-- ============================================================
-- DONNEES DE BASE
-- ============================================================

-- ------------------------------------------------------------
-- Statut des lots
-- ------------------------------------------------------------

INSERT INTO statutLot (libelle) VALUES 
('En cours'),
('Cloture');

-- ------------------------------------------------------------
-- Statut des vaccins et traitements
-- ------------------------------------------------------------

INSERT INTO statutVaccinTraitement (libelle) VALUES 
('A venir'),
('En cours'),
('Termine');

-- ------------------------------------------------------------
-- Cause de la mortalité
-- ------------------------------------------------------------

INSERT INTO causeMortalite (libelle) VALUES
('maladie'),
('froid'),
('predateur'),
('cause inconue'),
('autre');

-- ------------------------------------------------------------
-- Categories
-- ------------------------------------------------------------

INSERT INTO categorieNourriture (nom, utiliseStades) VALUES
('Provende', TRUE),
('Complément', FALSE);


-- ------------------------------------------------------------
-- Stades de la provende
-- ------------------------------------------------------------

INSERT INTO stadeNourriture (idCategorie, nom) VALUES
(1, 'Démarrage'),
(1, 'Croissance'),
(1, 'Développement');

INSERT INTO unite (libelle ) VALUES 
("kg"),
("tas");
-- ------------------------------------------------------------
-- Types de nourriture
-- ------------------------------------------------------------

INSERT INTO typeNourriture (nom, idCategorie, idStade, idUnite) VALUES
('Provende démarrage', 1, 1, 1),
('Provende croissance', 1, 2, 1),
('Provende développement', 1, 3, 1),
('Anana', 2, NULL, 2),
('Cresson', 2, NULL, 2),
('Choux-Fleur', 2, NULL, 2);


-- ------------------------------------------------------------
-- Prix initiaux
-- ------------------------------------------------------------

INSERT INTO prixNourriture (idTypeNourriture, prixkg, dateEffet) VALUES
(1, 4500.00, '2026-07-18'),
(2, 3800.00, '2026-07-18'),
(3, 4500.00, '2026-07-18'),
(4, 4500.00, '2026-07-18'),
(5, 4500.00, '2026-07-18'),
(6, 4500.00, '2026-07-18');


-- ------------------------------------------------------------
-- Stocks initiaux
-- ------------------------------------------------------------

INSERT INTO stockNourriture (idTypeNourriture, quantiteActuelle) VALUES
(1, 0),
(2, 9),
(3, 0),
(4, 0),
(5, 0),
(6, 0);


-- ------------------------------------------------------------
-- Types de mouvements
-- ------------------------------------------------------------

INSERT INTO typeMouvementStock
    (libelle)
VALUES
    ('Achat'),
    ('Consommation');


-- ------------------------------------------------------------
-- Types vaccin / traitement
-- ------------------------------------------------------------

INSERT INTO typeVaccintraitement
    (libelle)
VALUES
    ('Vaccin'),
    ('Traitement');


-- ============================================================
-- 17. LOT DE TEST
-- ============================================================

INSERT INTO lot (nom, dateDebut, effectifInitial, effectifActuel, idStatut, prixAchat, fournisseur, notes) VALUES
('Lot n°1', '2026-07-18', 60, 59, 1, 40000.00, "Direction de l'elevage", 'Premier lot, sert de référence pour évaluer la rentabilité.'),
('Lot n°2', '2026-07-18', 100, 100, 1, 40000.00, "Direction de l'elevage", 'Premier lot, sert de référence pour évaluer la rentabilité.');

INSERT INTO mortalite (idLot, date, nombre, idCause, notes) VALUES
(1, '2026-07-20', 1, 3, null);

INSERT INTO consommationJournaliere (idLot, date, idTypeNourriture, quantite) VALUES 
(1, '2026-07-19 07:30:00', 1, 2.00),
(1, '2026-07-25 07:30:00', 1, 2.50),
(1, '2026-08-05 07:30:00', 2, 2.50),
(1, '2026-08-12 07:30:00', 4, 4),
(2, '2026-08-01 07:00:00', 1, 2.50),
(2, '2026-08-08 07:00:00', 1, 2.00),
(2, '2026-08-14 07:00:00', 5, 3); -- Cresson (complément)
-- -- ============================================================
-- -- 18. TRIGGER MORTALITE
-- -- ============================================================

-- DELIMITER $$

-- CREATE TRIGGER trg_mortalite_after_insert
-- AFTER INSERT ON mortalite
-- FOR EACH ROW
-- BEGIN

--     UPDATE lot
--     SET
--         effectifActuel = GREATEST(effectifActuel - NEW.nombre, 0),
--         statut =
--             CASE
--                 WHEN GREATEST(effectifActuel - NEW.nombre, 0) = 0
--                 THEN 'CLOTURE'
--                 ELSE statut
--             END
--     WHERE id = NEW.idLot;

-- END$$


-- -- ============================================================
-- -- 19. TRIGGER VENTE
-- -- ============================================================

-- CREATE TRIGGER trg_vente_after_insert
-- AFTER INSERT ON vente
-- FOR EACH ROW
-- BEGIN

--     UPDATE lot
--     SET
--         effectifActuel = GREATEST(effectifActuel - NEW.quantiteVendue, 0),
--         statut =
--             CASE
--                 WHEN GREATEST(effectifActuel - NEW.quantiteVendue, 0) = 0
--                 THEN 'CLOTURE'
--                 ELSE statut
--             END
--     WHERE id = NEW.idLot;

-- END$$

-- DELIMITER ;


-- -- ============================================================
-- -- 20. VUES UTILES POUR LES PAGES
-- -- ============================================================

-- -- Vue permettant d'afficher un type de nourriture avec
-- -- sa catégorie et son stade.

-- CREATE OR REPLACE VIEW vueTypeNourriture AS
-- SELECT
--     tn.id,
--     tn.nom,
--     tn.idCategorie,
--     c.nom AS categorie,
--     c.utiliseStades,
--     tn.idStade,
--     s.nom AS stade
-- FROM typeNourriture tn
-- JOIN categorieNourriture c
--     ON c.id = tn.idCategorie
-- LEFT JOIN stadeNourriture s
--     ON s.id = tn.idStade;


-- -- ------------------------------------------------------------
-- -- Prix actuel de chaque nourriture
-- -- ------------------------------------------------------------

-- CREATE OR REPLACE VIEW vuePrixActuelNourriture AS
-- SELECT
--     tn.id AS idTypeNourriture,
--     tn.nom,
--     c.nom AS categorie,
--     s.nom AS stade,
--     p.prixkg,
--     p.dateEffet
-- FROM typeNourriture tn
-- JOIN categorieNourriture c
--     ON c.id = tn.idCategorie
-- LEFT JOIN stadeNourriture s
--     ON s.id = tn.idStade
-- LEFT JOIN prixNourriture p
--     ON p.idTypeNourriture = tn.id
--    AND p.dateEffet = (
--        SELECT MAX(p2.dateEffet)
--        FROM prixNourriture p2
--        WHERE p2.idTypeNourriture = tn.id
--    );


-- -- ------------------------------------------------------------
-- -- Stock avec catégorie et stade
-- -- ------------------------------------------------------------

-- CREATE OR REPLACE VIEW vueStockNourriture AS
-- SELECT
--     sn.id,
--     sn.idTypeNourriture,
--     tn.nom AS typeNourriture,
--     c.nom AS categorie,
--     s.nom AS stade,
--     sn.quantiteActuelle
-- FROM stockNourriture sn
-- JOIN typeNourriture tn
--     ON tn.id = sn.idTypeNourriture
-- JOIN categorieNourriture c
--     ON c.id = tn.idCategorie
-- LEFT JOIN stadeNourriture s
--     ON s.id = tn.idStade;


-- -- ============================================================
-- -- FIN DU SCRIPT
-- -- ============================================================

