-- Donnees fictives pour tester la phase de reinscription.
-- Pre-requis : sql/schema.sql a deja ete execute.
-- Execution : psql -h localhost -U scolarite -d scolarite -f sql/donnees_test.sql

BEGIN;

INSERT INTO etudiant (matricule, nom, prenom) VALUES
    ('TEST2026A01', 'RAKOTO', 'Jean'),
    ('TEST2026A02', 'RABE', 'Marie'),
    ('TEST2026A03', 'ANDRIA', 'Paul'),
    ('TEST2026A04', 'RASOA', 'Lina'),
    ('TEST2026A05', 'RANDRIA', 'Tiana'),
    ('TEST2026A06', 'RAZAFY', 'Hery'),
    ('TEST2026A07', 'RANAIVO', 'Mialy'),
    ('TEST2026A08', 'RABEARISOA', 'Tojo'),
    ('TEST2026A09', 'RAKOTOMALALA', 'Fara'),
    ('TEST2026A10', 'ANDRIAMAMPIANINA', 'Solo')
ON CONFLICT (matricule) DO NOTHING;

INSERT INTO annee_universitaire (libelle) VALUES
    ('2016-2017'),
    ('2017-2018'),
    ('2018-2019'),
    ('2019-2020'),
    ('2020-2021'),
    ('2021-2022'),
    ('2022-2023'),
    ('2023-2024'),
    ('2024-2025'),
    ('2025-2026')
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
