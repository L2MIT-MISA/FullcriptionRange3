-- ============================================================
-- Base de donnees : gestion_inscriptions
-- Tables : inscrits_l1 et inscrits_m1
-- PostgreSQL
--
-- Format automatique du numero d'inscription :
--   L1 : UAO0001-2027L1
--   M1 : UAO0001-2027M1
--
-- Le numero est genere a partir de la colonne id (SERIAL).
-- ============================================================

-- A executer avec un compte ayant le droit de creer une base.
CREATE DATABASE gestion_inscriptions;

-- Dans psql, se connecter ensuite avec :
-- \c gestion_inscriptions
-- Dans pgAdmin, ouvrir Query Tool sur gestion_inscriptions.

-- ============================================================
-- TABLE : inscrits_l1
-- ============================================================

CREATE TABLE inscrits_l1
(
    id SERIAL PRIMARY KEY,

    numero_inscription VARCHAR(30)
        GENERATED ALWAYS AS (
            'UAO' || LPAD(id::TEXT, 4, '0') || '-2027L1'
        ) STORED UNIQUE,

    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(150) NOT NULL,
    date_naissance DATE NOT NULL,
    lieu_naissance VARCHAR(100) NOT NULL,
    nationalite VARCHAR(100) NOT NULL,

    sexe VARCHAR(10)
        CHECK (sexe IN ('Masculin', 'Feminin')),

    niveau VARCHAR(10) NOT NULL DEFAULT 'L1'
        CHECK (niveau = 'L1'),

    mention VARCHAR(100) NOT NULL,
    parcours VARCHAR(150) NOT NULL,
    annee_univ VARCHAR(9) NOT NULL,

    adresse TEXT,
    cin VARCHAR(20),
    email VARCHAR(150),
    telephone VARCHAR(20),
    numero_bacc VARCHAR(50),

    annee_bacc SMALLINT
        CHECK (annee_bacc BETWEEN 1950 AND 2100),

    statut_inscription VARCHAR(30)
        CHECK (
            statut_inscription IN (
                'Inscrit',
                'En attente',
                'Annule',
                'Transfere'
            )
        )
);

-- ============================================================
-- TABLE : inscrits_m1
-- ============================================================

CREATE TABLE inscrits_m1
(
    id SERIAL PRIMARY KEY,

    numero_inscription VARCHAR(30)
        GENERATED ALWAYS AS (
            'UAO' || LPAD(id::TEXT, 4, '0') || '-2027M1'
        ) STORED UNIQUE,

    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(150) NOT NULL,
    date_naissance DATE NOT NULL,
    lieu_naissance VARCHAR(100) NOT NULL,
    nationalite VARCHAR(100) NOT NULL,


    sexe VARCHAR(10)
        CHECK (sexe IN ('Masculin', 'Feminin')),

    niveau VARCHAR(10) NOT NULL DEFAULT 'M1'
        CHECK (niveau = 'M1'),

    mention VARCHAR(100) NOT NULL,
    parcours VARCHAR(150) NOT NULL,
    annee_univ VARCHAR(9) NOT NULL,

    adresse TEXT,
    cin VARCHAR(20),
    email VARCHAR(150),
    telephone VARCHAR(20),
    numero_bacc VARCHAR(50),

    annee_bacc SMALLINT
        CHECK (annee_bacc BETWEEN 1950 AND 2100),

    licence VARCHAR(150) NOT NULL,

    annee_licence SMALLINT
        CHECK (annee_licence BETWEEN 1950 AND 2100),

    statut_inscription VARCHAR(30)
        CHECK (
            statut_inscription IN (
                'Inscrit',
                'En attente',
                'Annule',
                'Transfere'
            )
        )
);



-- ============================================================
-- VERIFICATION (decommenter pour executer)
-- ============================================================

-- SELECT * FROM inscrits_l1;
-- SELECT * FROM inscrits_m1;
-- SELECT COUNT(*) AS total_l1 FROM inscrits_l1;
-- SELECT COUNT(*) AS total_m1 FROM inscrits_m1;

-- Exemple : le numero d'inscription est genere automatiquement.
-- Ne pas fournir numero_inscription ni id lors d'un INSERT.
