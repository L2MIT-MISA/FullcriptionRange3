-- ------------------------------------------------------------------
-- Tables communes
-- ------------------------------------------------------------------

CREATE TABLE administrateur (
    id                BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    identifiant       VARCHAR(80)  NOT NULL UNIQUE,
    mot_de_passe_hash VARCHAR(255) NOT NULL,
    nom               VARCHAR(120) NOT NULL,
    mention           VARCHAR(120) NOT NULL,
    super_admin       BOOLEAN      NOT NULL DEFAULT FALSE,   -- TRUE = gère les comptes admin
    actif             BOOLEAN      NOT NULL DEFAULT TRUE,
    date_creation     TIMESTAMPTZ  NOT NULL DEFAULT now()
);

CREATE TABLE annee_universitaire (
    id             BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    libelle        VARCHAR(50) NOT NULL UNIQUE,   -- ex. "2025-2026"
    date_ouverture DATE NOT NULL,
    date_fermeture DATE NOT NULL,
    active         BOOLEAN NOT NULL DEFAULT FALSE,
    CONSTRAINT ck_annee_dates CHECK (date_fermeture >= date_ouverture)
);

CREATE TABLE formation (
    id                   BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    etablissement        VARCHAR(150) NOT NULL,
    mention              VARCHAR(120) NOT NULL,
    parcours             VARCHAR(120),
    niveau               VARCHAR(50)  NOT NULL,   -- ex. L1, M1
    serie_bac_compatible VARCHAR(50),             -- ex. "C, D" (NULL = toutes)
    active               BOOLEAN NOT NULL DEFAULT TRUE
);

-- ------------------------------------------------------------------
-- Tables préinscription
-- ------------------------------------------------------------------

CREATE TABLE candidat (
    id                     BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    numero_preinscription  VARCHAR(40) UNIQUE,    -- généré à la validation
    annee_universitaire_id BIGINT NOT NULL REFERENCES annee_universitaire(id),
    formation_id           BIGINT NOT NULL REFERENCES formation(id),
    statut                 VARCHAR(20) NOT NULL DEFAULT 'EN_ATTENTE',
    date_creation          TIMESTAMPTZ NOT NULL DEFAULT now(),
    date_traitement        TIMESTAMPTZ,
    CONSTRAINT ck_candidat_statut
        CHECK (statut IN ('EN_ATTENTE', 'VALIDE', 'CONSEILLE', 'REJETE'))
);

CREATE TABLE identite (
    id             BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    candidat_id    BIGINT NOT NULL UNIQUE REFERENCES candidat(id) ON DELETE CASCADE,
    nom            VARCHAR(100) NOT NULL,
    prenom         VARCHAR(150) NOT NULL,
    sexe           CHAR(1)      NOT NULL,
    nationalite    VARCHAR(80),
    adresse        TEXT,
    telephone      VARCHAR(30),
    email          VARCHAR(150),
    date_naissance DATE,
    lieu_naissance VARCHAR(120),
    CONSTRAINT ck_identite_sexe CHECK (sexe IN ('M', 'F'))
);

CREATE TABLE baccalaureat (
    id              BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    candidat_id     BIGINT NOT NULL UNIQUE REFERENCES candidat(id) ON DELETE CASCADE,
    serie           VARCHAR(10),
    numero_bac      VARCHAR(50),
    mention         VARCHAR(30),
    annee_obtention INT
);

CREATE TABLE conseil_formation (
    id           BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    candidat_id  BIGINT NOT NULL REFERENCES candidat(id) ON DELETE CASCADE,
    formation_id BIGINT NOT NULL REFERENCES formation(id),
    motif        TEXT,
    date_conseil TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT uq_conseil UNIQUE (candidat_id, formation_id)
);

CREATE TABLE paiement (
    id                  BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    candidat_id         BIGINT NOT NULL REFERENCES candidat(id) ON DELETE CASCADE,
    reference_banque    VARCHAR(80) NOT NULL UNIQUE,
    montant             NUMERIC(12,2) NOT NULL,
    devise              VARCHAR(10) NOT NULL DEFAULT 'MGA',
    date_paiement       DATE,
    statut_verification VARCHAR(20) NOT NULL DEFAULT 'EN_ATTENTE',
    date_verification   TIMESTAMPTZ,
    code_retour         VARCHAR(80),
    CONSTRAINT ck_paiement_statut
        CHECK (statut_verification IN ('EN_ATTENTE', 'VERIFIE', 'REFUSE'))
);

CREATE TABLE document (
    id                  BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    candidat_id         BIGINT NOT NULL REFERENCES candidat(id) ON DELETE CASCADE,
    type_document       VARCHAR(30) NOT NULL,
    chemin_fichier      VARCHAR(255) NOT NULL,
    statut_verification VARCHAR(20) NOT NULL DEFAULT 'EN_ATTENTE',
    date_upload         TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT ck_document_type
        CHECK (type_document IN ('CIN', 'ACTE_NAISSANCE', 'RELEVE_NOTES')),
    CONSTRAINT ck_document_statut
        CHECK (statut_verification IN ('EN_ATTENTE', 'VALIDE', 'REFUSE'))
);

-- ------------------------------------------------------------------
-- Tables réinscription
-- ------------------------------------------------------------------

-- Liste des mentions et parcours de la Faculté des Sciences
CREATE TABLE mention (
    id_mention INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nom_mention VARCHAR(120) NOT NULL UNIQUE
);

CREATE TABLE parcours (
    id_parcours INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nom_parcours VARCHAR(120) NOT NULL,
    niveau VARCHAR(2) NOT NULL,
    id_mention INT NOT NULL,

    FOREIGN KEY (id_mention) REFERENCES mention(id_mention),
    CONSTRAINT ck_parcours_niveau
        CHECK (niveau IN ('L1', 'L2', 'L3', 'M1', 'M2')),
    CONSTRAINT uq_parcours UNIQUE (nom_parcours, niveau, id_mention)
);


CREATE TABLE etudiant (
    id        BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    matricule VARCHAR(30)  NOT NULL UNIQUE,
    nom       VARCHAR(100) NOT NULL,
    prenom    VARCHAR(100) NOT NULL,
    sexe      CHAR(1)      NOT NULL,
    date_naissance DATE NOT NULL,
    lieu_naissance VARCHAR(120),
    cin       VARCHAR(20),
    email     VARCHAR(150),
    num_telephone VARCHAR(30),
    adresse   TEXT,
    annee     VARCHAR(20)  NOT NULL,
    decision  VARCHAR(20)  NOT NULL,
    niveau    VARCHAR(2)   NOT NULL DEFAULT 'L1',
    id_parcours INT NOT NULL,
    FOREIGN KEY (id_parcours) REFERENCES parcours(id_parcours),
    CONSTRAINT ck_etudiant_niveau
        CHECK (niveau IN ('L1', 'L2', 'L3', 'M1', 'M2')),
    CONSTRAINT ck_etudiant_sexe
        CHECK (sexe IN ('M', 'F')),
    CONSTRAINT ck_etudiant_decision
        CHECK (decision IN ('ADMIS', 'REDOUBLANT', 'EXCLU'))
);

-- Numéro d'inscription généré à la réinscription (séquence). Format : UAO0001-2026L2.
CREATE SEQUENCE seq_numero_reinscription;

CREATE TABLE reinscription (
    id                     BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    etudiant_id            BIGINT      NOT NULL REFERENCES etudiant(id),
    annee_universitaire_id BIGINT      NOT NULL REFERENCES annee_universitaire(id),
    niveau                 VARCHAR(2)  NOT NULL,
    numero_inscription     VARCHAR(30) NOT NULL UNIQUE,
    date_reinscription     TIMESTAMP   NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT ck_reinscription_niveau
        CHECK (niveau IN ('L1', 'L2', 'L3', 'M1', 'M2')),
    CONSTRAINT uq_reinscription UNIQUE (etudiant_id, annee_universitaire_id)
);

-- table de reference bancaire pour reinscription
CREATE TABLE reference_bancaire (
    code        VARCHAR(8) PRIMARY KEY,
    utilisee    BOOLEAN     NOT NULL DEFAULT FALSE,
    etudiant_id INT      REFERENCES etudiant(id),

    CONSTRAINT ck_reference_bancaire_code
        CHECK (char_length(code) > 0 AND code = upper(code) AND code !~ '[[:space:]]'),

    CONSTRAINT ck_reference_bancaire_coherence
        CHECK (utilisee = (etudiant_id IS NOT NULL))
);

-- ------------------------------------------------------------------
-- Index sur les clés étrangères et les filtres fréquents
-- ------------------------------------------------------------------

CREATE INDEX idx_candidat_annee     ON candidat(annee_universitaire_id);
CREATE INDEX idx_candidat_formation ON candidat(formation_id);
CREATE INDEX idx_candidat_statut    ON candidat(statut);
CREATE INDEX idx_conseil_candidat   ON conseil_formation(candidat_id);
CREATE INDEX idx_conseil_formation  ON conseil_formation(formation_id);
CREATE INDEX idx_paiement_candidat  ON paiement(candidat_id);
CREATE INDEX idx_document_candidat  ON document(candidat_id);
CREATE INDEX idx_resultat_etudiant  ON resultat_annuel(etudiant_id);
CREATE INDEX idx_reinscription_annee ON reinscription(annee_universitaire_id);
CREATE INDEX idx_reference_bancaire_etudiant ON reference_bancaire(etudiant_id);

-- ------------------------------------------------------------------
-- Données de référence (seeds)
-- ------------------------------------------------------------------

-- Le hash PBKDF2 doit être généré avant l'exécution.
-- Format : pbkdf2$<iterations>$<saltBase64>$<hashBase64>
-- Compte de démonstration : admin / admin1234
INSERT INTO administrateur (identifiant, mot_de_passe_hash, nom, mention, super_admin, actif)
VALUES ('admin', 'pbkdf2$210000$pC9A/bKeGinYG7vndvHq0A==$pSghy4DqjGarQ9mVcLoaaozfcImwikajTaV0Fifw65o=', 'Administrateur initial', 'Informatique', TRUE, TRUE);

INSERT INTO annee_universitaire (libelle, date_ouverture, date_fermeture, active)
VALUES ('2025-2026', DATE '2025-09-01', DATE '2026-08-31', TRUE);

INSERT INTO formation (etablissement, mention, parcours, niveau, serie_bac_compatible, active)
VALUES
    ('Université', 'Informatique', 'Génie logiciel',    'L1', 'C, D', TRUE),
    ('Université', 'Biologie',     'Biochimie',         'L1', 'C, D', TRUE),
    ('Université', 'Médecine',     'Médecine générale', 'L1', 'C, D', TRUE);
