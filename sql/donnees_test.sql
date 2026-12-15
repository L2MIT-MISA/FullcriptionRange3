-- Donnees fictives pour tester la phase de reinscription.
-- Pre-requis : sql/schema.sql a deja ete execute.
-- Execution : psql -h localhost -U scolarite -d scolarite -f sql/donnees_test.sql

BEGIN;

INSERT INTO etudiant (matricule, nom, prenom, sexe, date_naissance, annee, decision, niveau) VALUES
    ('TEST2026A01', 'RAKOTO', 'Jean', 'M', DATE '2004-01-15', '2025-2026', 'ADMIS', 'L1'),
    ('TEST2026A02', 'RABE', 'Marie', 'F', DATE '2004-01-15', '2025-2026', 'REDOUBLANT', 'L2'),
    ('TEST2026A03', 'ANDRIA', 'Paul', 'M', DATE '2004-01-15', '2025-2026', 'EXCLU', 'L3'),
    ('TEST2026A04', 'RASOA', 'Lina', 'F', DATE '2004-01-15', '2025-2026', 'ADMIS', 'M1'),
    ('TEST2026A05', 'RANDRIA', 'Tiana', 'F', DATE '2004-01-15', '2025-2026', 'REDOUBLANT', 'L2'),
    ('TEST2026A06', 'RAZAFY', 'Hery', 'M', DATE '2004-01-15', '2025-2026', 'ADMIS', 'L1'),
    ('TEST2026A07', 'RANAIVO', 'Mialy', 'F', DATE '2004-01-15', '2025-2026', 'EXCLU', 'L3'),
    ('TEST2026A08', 'RABEARISOA', 'Tojo', 'M', DATE '2004-01-15', '2025-2026', 'ADMIS', 'M1'),
    ('TEST2026A09', 'RAKOTOMALALA', 'Fara', 'F', DATE '2004-01-15', '2025-2026', 'REDOUBLANT', 'M2'),
    ('TEST2026A10', 'ANDRIAMAMPIANINA', 'Solo', 'M', DATE '2004-01-15', '2025-2026', 'ADMIS', 'L2')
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
