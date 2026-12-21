-- =====================================================================
-- Jeu de données de test : Faculté des Sciences - Université d'Antananarivo
-- Tables attendues : mention, parcours, etudiant
-- 14 mentions ; 97 combinaisons parcours/niveau ; 10 étudiants
-- par combinaison parcours/niveau, soit 970 étudiants générés.
--
-- À exécuter après la création des tables :
-- psql -h localhost -U scolarite -d scolarite -f sql/donnees_test_facsciences.sql
--
-- Les parcours génériques sont fictifs et servent uniquement aux tests.
-- Année universitaire de test : 2025-2026.

-- IMPORTANT :
--      Veillez supprimer les anciennes données de test avant d'exécuter ce script. ( TRUNCATE TABLE mention, parcours, etudiant CASCADE; )
-- =====================================================================

BEGIN;

-- ---------------------------------------------------------------------
-- 1. Mentions
-- ---------------------------------------------------------------------
INSERT INTO mention (nom_mention)
VALUES
    ('Anthropologie et Développement Durable'),
    ('Bassins sédimentaires – Évolution – Conservation'),
    ('Biochimie Fondamentale et Appliquée'),
    ('Biologie et Écologie Végétale'),
    ('Chimie'),
    ('Entomologie – Culture – Élevage – Santé'),
    ('Géologie appliquée au Développement et à l''Environnement'),
    ('Informatique et Technologie'),
    ('Mathématique et Informatique'),
    ('Physiologie Animale, Pharmacologie et Cosmétologie'),
    ('Physique et Applications'),
    ('Procédés et Écologie Industrielle'),
    ('Sciences de la Terre et de l''Environnement'),
    ('Zoologie et Biodiversité Animale')
ON CONFLICT (nom_mention) DO NOTHING;

-- ---------------------------------------------------------------------
-- 2. Parcours et niveaux
-- Chaque ligne représente un couple mention / parcours / niveau.
-- ---------------------------------------------------------------------
INSERT INTO parcours (nom_parcours, niveau, id_mention)
SELECT v.nom_parcours, v.niveau, m.id_mention
FROM (VALUES
    ('Anthropologie et Développement Durable', 'Tronc commun', 'L1'),
    ('Anthropologie et Développement Durable', 'Tronc commun', 'L2'),
    ('Anthropologie et Développement Durable', 'Anthropologie', 'L3'),
    ('Anthropologie et Développement Durable', 'Développement durable', 'M1'),
    ('Anthropologie et Développement Durable', 'Développement durable', 'M2'),
    ('Bassins sédimentaires – Évolution – Conservation', 'Tronc commun', 'L1'),
    ('Bassins sédimentaires – Évolution – Conservation', 'Tronc commun', 'L2'),
    ('Bassins sédimentaires – Évolution – Conservation', 'Bassins sédimentaires', 'L3'),
    ('Bassins sédimentaires – Évolution – Conservation', 'Évolution et conservation', 'M1'),
    ('Bassins sédimentaires – Évolution – Conservation', 'Évolution et conservation', 'M2'),
    ('Biochimie Fondamentale et Appliquée', 'Tronc commun', 'L1'),
    ('Biochimie Fondamentale et Appliquée', 'Tronc commun', 'L2'),
    ('Biochimie Fondamentale et Appliquée', 'Biochimie fondamentale', 'L3'),
    ('Biochimie Fondamentale et Appliquée', 'Biotechnologies', 'M1'),
    ('Biochimie Fondamentale et Appliquée', 'Biotechnologies', 'M2'),
    ('Biologie et Écologie Végétale', 'Tronc commun', 'L1'),
    ('Biologie et Écologie Végétale', 'Tronc commun', 'L2'),
    ('Biologie et Écologie Végétale', 'Biologie végétale', 'L3'),
    ('Biologie et Écologie Végétale', 'Écologie végétale', 'M1'),
    ('Biologie et Écologie Végétale', 'Écologie végétale', 'M2'),
    ('Chimie', 'Tronc commun', 'L1'),
    ('Chimie', 'Tronc commun', 'L2'),
    ('Chimie', 'Chimie générale', 'L3'),
    ('Chimie', 'Chimie moléculaire', 'M1'),
    ('Chimie', 'Chimie moléculaire', 'M2'),
    ('Chimie', 'LISTE', 'M1'),
    ('Chimie', 'ACP', 'M1'),
    ('Entomologie – Culture – Élevage – Santé', 'Tronc commun', 'L1'),
    ('Entomologie – Culture – Élevage – Santé', 'Tronc commun', 'L2'),
    ('Entomologie – Culture – Élevage – Santé', 'Entomologie', 'L3'),
    ('Entomologie – Culture – Élevage – Santé', 'Culture et élevage', 'M1'),
    ('Entomologie – Culture – Élevage – Santé', 'Santé et entomologie', 'M2'),
    ('Géologie appliquée au Développement et à l''Environnement', 'Tronc commun', 'L1'),
    ('Géologie appliquée au Développement et à l''Environnement', 'Tronc commun', 'L2'),
    ('Géologie appliquée au Développement et à l''Environnement', 'Géologie appliquée', 'L3'),
    ('Géologie appliquée au Développement et à l''Environnement', 'Géologie et environnement', 'M1'),
    ('Géologie appliquée au Développement et à l''Environnement', 'Géologie et environnement', 'M2'),
    ('Informatique et Technologie', 'Tronc commun', 'L1'),
    ('Informatique et Technologie', 'Tronc commun', 'L2'),
    ('Informatique et Technologie', 'MISA – Mathématique, Informatique et Statistiques Appliqués', 'M1'),
    ('Informatique et Technologie', 'MISA – Mathématique, Informatique et Statistiques Appliqués', 'M2'),
    ('Informatique et Technologie', 'INT – Innovation et Technologie', 'M1'),
    ('Informatique et Technologie', 'INT – Innovation et Technologie', 'M2'),
    ('Mathématique et Informatique', 'Tronc commun', 'L1'),
    ('Mathématique et Informatique', 'Mathématiques communes', 'L2'),
    ('Mathématique et Informatique', 'Mathématiques appliquées', 'L3'),
    ('Mathématique et Informatique', 'Calcul numérique', 'M1'),
    ('Mathématique et Informatique', 'Algèbre appliquée', 'M2'),
    ('Mathématique et Informatique', 'MAFI', 'M1'),
    ('Mathématique et Informatique', 'MAFI', 'M2'),
    ('Physiologie Animale, Pharmacologie et Cosmétologie', 'Tronc commun', 'L1'),
    ('Physiologie Animale, Pharmacologie et Cosmétologie', 'Tronc commun', 'L2'),
    ('Physiologie Animale, Pharmacologie et Cosmétologie', 'Physiologie animale', 'L3'),
    ('Physiologie Animale, Pharmacologie et Cosmétologie', 'Pharmacologie', 'M1'),
    ('Physiologie Animale, Pharmacologie et Cosmétologie', 'Pharmacologie', 'M2'),
    ('Physiologie Animale, Pharmacologie et Cosmétologie', 'Cosmétologie', 'M1'),
    ('Physiologie Animale, Pharmacologie et Cosmétologie', 'Cosmétologie', 'M2'),
    ('Physique et Applications', 'Tronc commun', 'L1'),
    ('Physique et Applications', 'Tronc commun', 'L2'),
    ('Physique et Applications', 'Physique', 'L3'),
    ('Physique et Applications', 'Physique', 'M1'),
    ('Physique et Applications', 'Physique', 'M2'),
    ('Physique et Applications', 'LIPSS', 'M1'),
    ('Physique et Applications', 'LIER', 'M1'),
    ('Physique et Applications', 'TND', 'M1'),
    ('Physique et Applications', 'LIGCRR', 'M1'),
    ('Procédés et Écologie Industrielle', 'Tronc commun', 'L1'),
    ('Procédés et Écologie Industrielle', 'Tronc commun', 'L2'),
    ('Procédés et Écologie Industrielle', 'Procédés industriels', 'L3'),
    ('Procédés et Écologie Industrielle', 'Gestion de Diagnostic et Traitement des Eaux', 'M1'),
    ('Procédés et Écologie Industrielle', 'Gestion de Diagnostic et Traitement des Eaux', 'M2'),
    ('Sciences de la Terre et de l''Environnement', 'Sciences de la Terre', 'L2'),
    ('Sciences de la Terre et de l''Environnement', 'Sciences de la Terre', 'L3'),
    ('Sciences de la Terre et de l''Environnement', 'Ressources Minérales et Environnement (RME)', 'M1'),
    ('Sciences de la Terre et de l''Environnement', 'Ressources Minérales et Environnement (RME)', 'M2'),
    ('Sciences de la Terre et de l''Environnement', 'Gestion des Ressources en Eau dans son Environnement Naturel (GREEN)', 'M1'),
    ('Sciences de la Terre et de l''Environnement', 'Gestion des Ressources en Eau dans son Environnement Naturel (GREEN)', 'M2'),
    ('Sciences de la Terre et de l''Environnement', 'Géotechnique', 'L1'),
    ('Sciences de la Terre et de l''Environnement', 'Géotechnique', 'L2'),
    ('Sciences de la Terre et de l''Environnement', 'Géotechnique', 'L3'),
    ('Sciences de la Terre et de l''Environnement', 'Géotechnique', 'M1'),
    ('Sciences de la Terre et de l''Environnement', 'Géotechnique', 'M2'),
    ('Sciences de la Terre et de l''Environnement', 'Mines et Environnement', 'L1'),
    ('Sciences de la Terre et de l''Environnement', 'Mines et Environnement', 'L2'),
    ('Sciences de la Terre et de l''Environnement', 'Mines et Environnement', 'L3'),
    ('Sciences de la Terre et de l''Environnement', 'Hydrogéologie', 'L1'),
    ('Sciences de la Terre et de l''Environnement', 'Hydrogéologie', 'L2'),
    ('Sciences de la Terre et de l''Environnement', 'Hydrogéologie', 'L3'),
    ('Sciences de la Terre et de l''Environnement', 'Gestion des Ressources Minérales et Environnement (GRME)', 'M1'),
    ('Sciences de la Terre et de l''Environnement', 'Gestion des Ressources Minérales et Environnement (GRME)', 'M2'),
    ('Sciences de la Terre et de l''Environnement', 'Hydrogéologie et Assainissement (HydroAss)', 'M1'),
    ('Sciences de la Terre et de l''Environnement', 'Hydrogéologie et Assainissement (HydroAss)', 'M2'),
    ('Zoologie et Biodiversité Animale', 'Tronc commun', 'L1'),
    ('Zoologie et Biodiversité Animale', 'Tronc commun', 'L2'),
    ('Zoologie et Biodiversité Animale', 'Zoologie', 'L3'),
    ('Zoologie et Biodiversité Animale', 'Biodiversité animale', 'M1'),
    ('Zoologie et Biodiversité Animale', 'Biodiversité animale', 'M2')
) AS v(nom_mention, nom_parcours, niveau)
JOIN mention m ON m.nom_mention = v.nom_mention
ON CONFLICT (nom_parcours, niveau, id_mention) DO NOTHING;

-- ---------------------------------------------------------------------
-- 3. Dix étudiants fictifs par couple parcours/niveau
-- Les matricules commencent par TEST2026.
-- Les données sont déterministes et peuvent être réinsérées sans doublons.
-- ---------------------------------------------------------------------
WITH prenoms AS (
    SELECT ARRAY[
        'Aina', 'Miora', 'Toky', 'Fara', 'Hery',
        'Voahirana', 'Tiana', 'Mamy', 'Nantenaina', 'Fanja'
    ]::VARCHAR[] AS valeurs
),
noms AS (
    SELECT ARRAY[
        'Rakoto', 'Rasoa', 'Andrianina', 'Raveloson', 'Randria',
        'Ranaivo', 'Razafindrakoto', 'Rasolofoniaina', 'Andriamihaja', 'Razanakoto'
    ]::VARCHAR[] AS valeurs
),
etudiants_a_inserer AS (
    SELECT
        p.id_parcours,
        p.niveau,
        g.numero,
        pr.valeurs[g.numero] AS prenom,
        no.valeurs[((g.numero + p.id_parcours - 2) % 10) + 1] AS nom
    FROM parcours p
    CROSS JOIN generate_series(1, 10) AS g(numero)
    CROSS JOIN prenoms pr
    CROSS JOIN noms no
    WHERE EXISTS (
        SELECT 1
        FROM mention m
        WHERE m.id_mention = p.id_mention
    )
)
INSERT INTO etudiant (
    matricule,
    nom,
    prenom,
    sexe,
    date_naissance,
    lieu_naissance,
    cin,
    email,
    num_telephone,
    adresse,
    annee,
    decision,
    niveau,
    id_parcours
)
SELECT
    'TEST2026-' || LPAD(e.id_parcours::TEXT, 4, '0') || '-' || LPAD(e.numero::TEXT, 2, '0'),
    e.nom,
    e.prenom,
    CASE WHEN e.numero % 2 = 0 THEN 'F' ELSE 'M' END,
    DATE '2000-01-01' + ((e.id_parcours * 13 + e.numero * 37) % 2500),
    CASE (e.numero % 5)
        WHEN 0 THEN 'Antananarivo'
        WHEN 1 THEN 'Antsirabe'
        WHEN 2 THEN 'Toamasina'
        WHEN 3 THEN 'Fianarantsoa'
        ELSE 'Mahajanga'
    END,
    NULL,
    LOWER(e.prenom || '.' || e.nom || '.' || e.id_parcours || '.' || e.numero || '@test.univ.mg'),
    '034' || LPAD((e.id_parcours * 100 + e.numero)::TEXT, 7, '0'),
    CASE (e.numero % 4)
        WHEN 0 THEN 'Analamahitsy, Antananarivo'
        WHEN 1 THEN 'Ankatso, Antananarivo'
        WHEN 2 THEN 'Ambohijatovo, Antananarivo'
        ELSE 'Ankadifotsy, Antananarivo'
    END,
    '2025-2026',
    CASE
        WHEN e.numero IN (1, 2, 3, 4, 5, 6, 7) THEN 'ADMIS'
        WHEN e.numero IN (8, 9) THEN 'REDOUBLANT'
        ELSE 'EXCLU'
    END,
    e.niveau,
    e.id_parcours
FROM etudiants_a_inserer e
ON CONFLICT (matricule) DO NOTHING;

COMMIT;

-- ---------------------------------------------------------------------
-- 4. Contrôles après insertion
-- ---------------------------------------------------------------------

-- Nombre de parcours par mention
SELECT m.nom_mention, COUNT(p.id_parcours) AS nombre_parcours_niveau
FROM mention m
LEFT JOIN parcours p ON p.id_mention = m.id_mention
GROUP BY m.id_mention, m.nom_mention
ORDER BY m.nom_mention;

-- Nombre d'étudiants par mention, parcours et niveau
SELECT
    m.nom_mention,
    p.nom_parcours,
    p.niveau,
    COUNT(e.id) AS nombre_etudiants
FROM parcours p
JOIN mention m ON m.id_mention = p.id_mention
LEFT JOIN etudiant e ON e.id_parcours = p.id_parcours
GROUP BY m.nom_mention, p.nom_parcours, p.niveau
ORDER BY m.nom_mention, p.niveau, p.nom_parcours;
