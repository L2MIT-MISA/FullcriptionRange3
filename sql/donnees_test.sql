-- Donnees fictives pour tester la phase de reinscription.
-- Pre-requis : sql/schema.sql a deja ete execute.
-- Execution : psql -h localhost -U scolarite -d scolarite -f sql/donnees_test.sql

BEGIN;

INSERT INTO etudiant (matricule, nom, prenom, sexe, date_naissance, lieu_naissance, cin, email, num_telephone, adresse, annee, decision, niveau, nom_mention, nom_parcours) VALUES
    ('TEST2026A01', 'RAKOTO', 'Jean', 'M', DATE '2004-01-15', 'Antananarivo', '101101200001', 'etudiant01@test.univ', '0321234501', 'Lot 1 Antananarivo', '2025-2026', 'ADMIS', 'L1', 'Informatique et Technologie', 'IT'),
    ('TEST2026A02', 'RABE', 'Marie', 'F', DATE '2004-01-15', 'Antananarivo', '101101200002', 'etudiant02@test.univ', '0321234502', 'Lot 2 Antananarivo', '2025-2026', 'REDOUBLANT', 'L2', 'Informatique et Technologie', 'IT'),
    ('TEST2026A03', 'ANDRIA', 'Paul', 'M', DATE '2004-01-15', 'Antananarivo', '101101200003', 'etudiant03@test.univ', '0321234503', 'Lot 3 Antananarivo', '2025-2026', 'EXCLU', 'L3', 'Informatique et Technologie', 'IT'),
    ('TEST2026A04', 'RASOA', 'Lina', 'F', DATE '2004-01-15', 'Antananarivo', '101101200004', 'etudiant04@test.univ', '0321234504', 'Lot 4 Antananarivo', '2025-2026', 'ADMIS', 'M1', 'Informatique et Technologie', 'IT'),
    ('TEST2026A05', 'RANDRIA', 'Tiana', 'F', DATE '2004-01-15', 'Antananarivo', '101101200005', 'etudiant05@test.univ', '0321234505', 'Lot 5 Antananarivo', '2025-2026', 'REDOUBLANT', 'L2', 'Informatique et Technologie', 'IT'),
    ('TEST2026A06', 'RAZAFY', 'Hery', 'M', DATE '2004-01-15', 'Antananarivo', '101101200006', 'etudiant06@test.univ', '0321234506', 'Lot 6 Antananarivo', '2025-2026', 'ADMIS', 'L1', 'Informatique et Technologie', 'IT'),
    ('TEST2026A07', 'RANAIVO', 'Mialy', 'F', DATE '2004-01-15', 'Antananarivo', '101101200007', 'etudiant07@test.univ', '0321234507', 'Lot 7 Antananarivo', '2025-2026', 'EXCLU', 'L3', 'Informatique et Technologie', 'IT'),
    ('TEST2026A08', 'RABEARISOA', 'Tojo', 'M', DATE '2004-01-15', 'Antananarivo', '101101200008', 'etudiant08@test.univ', '0321234508', 'Lot 8 Antananarivo', '2025-2026', 'ADMIS', 'M1', 'Informatique et Technologie', 'IT'),
    ('TEST2026A09', 'RAKOTOMALALA', 'Fara', 'F', DATE '2004-01-15', 'Antananarivo', '101101200009', 'etudiant09@test.univ', '0321234509', 'Lot 9 Antananarivo', '2025-2026', 'REDOUBLANT', 'M2', 'Informatique et Technologie', 'IT'),
    ('TEST2026A10', 'ANDRIAMAMPIANINA', 'Solo', 'M', DATE '2004-01-15', 'Antananarivo', '101101200010', 'etudiant10@test.univ', '0321234510', 'Lot 10 Antananarivo', '2025-2026', 'ADMIS', 'L2', 'Informatique et Technologie', 'MISA')
ON CONFLICT (matricule) DO NOTHING;

INSERT INTO annee_universitaire (libelle, date_ouverture, date_fermeture, active) VALUES
    ('2016-2017', DATE '2016-09-01', DATE '2017-08-31', FALSE),
    ('2017-2018', DATE '2017-09-01', DATE '2018-08-31', FALSE),
    ('2018-2019', DATE '2018-09-01', DATE '2019-08-31', FALSE),
    ('2019-2020', DATE '2019-09-01', DATE '2020-08-31', FALSE),
    ('2020-2021', DATE '2020-09-01', DATE '2021-08-31', FALSE),
    ('2021-2022', DATE '2021-09-01', DATE '2022-08-31', FALSE),
    ('2022-2023', DATE '2022-09-01', DATE '2023-08-31', FALSE),
    ('2023-2024', DATE '2023-09-01', DATE '2024-08-31', FALSE),
    ('2024-2025', DATE '2024-09-01', DATE '2025-08-31', FALSE),
    ('2025-2026', DATE '2025-09-01', DATE '2026-08-31', FALSE)
ON CONFLICT (libelle) DO NOTHING;

INSERT INTO resultat_annuel (etudiant_id, annee_universitaire_id, decision)
SELECT e.id, a.id, v.decision
FROM (VALUES
    ('TEST2026A01', 'ADMIS'),
    ('TEST2026A02', 'REDOUBLANT'),
    ('TEST2026A03', 'EXCLU'),
    ('TEST2026A04', 'ADMIS'),
    ('TEST2026A05', 'REDOUBLANT'),
    ('TEST2026A06', 'ADMIS'),
    ('TEST2026A07', 'EXCLU'),
    ('TEST2026A08', 'ADMIS'),
    ('TEST2026A09', 'REDOUBLANT'),
    ('TEST2026A10', 'ADMIS')
) AS v(matricule, decision)
JOIN etudiant e ON e.matricule = v.matricule
JOIN annee_universitaire a ON a.libelle = '2025-2026'
ON CONFLICT (etudiant_id, annee_universitaire_id)
DO UPDATE SET decision = EXCLUDED.decision;

COMMIT;

-- Resultats de test : A01/A02/A04/A05/A06/A08/A09/A10 doivent etre trouves,
-- A03 et A07 sont trouves mais refuses par la regle metier (EXCLU).
SELECT e.matricule, e.nom, e.prenom, a.libelle AS annee, r.decision
FROM resultat_annuel r
JOIN etudiant e ON e.id = r.etudiant_id
JOIN annee_universitaire a ON a.id = r.annee_universitaire_id
WHERE a.libelle = '2025-2026'
  AND e.matricule LIKE 'TEST2026A%'
ORDER BY e.matricule;
