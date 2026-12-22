DELETE FROM inscrits_l1 WHERE numero_bacc LIKE 'FICTIF-%';
DELETE FROM inscrits_m1 WHERE numero_bacc LIKE 'FICTIF-%';

INSERT INTO inscrits_l1
    (nom, prenom, date_naissance, lieu_naissance, nationalite, sexe, niveau,
     mention, parcours, annee_univ, adresse, cin, email, telephone,
     numero_bacc, annee_bacc, statut_inscription)
VALUES
    ('RAKOTO', 'Jean', '2007-05-12', 'Antananarivo', 'Malagasy', 'Masculin', 'L1',
     'Informatique', 'Genie logiciel', '2026-2027', 'Lot II A 45', '101000000001',
     'jean.fictif@example.com', '0330000001', 'FICTIF-L1-001', 2026, 'Inscrit'),
    ('RASOA', 'Marie', '2007-08-20', 'Fianarantsoa', 'Malagasy', 'Feminin', 'L1',
     'Biologie', 'Biochimie', '2026-2027', 'Lot III B 12', '101000000002',
     'marie.fictive@example.com', '0330000002', 'FICTIF-L1-002', 2026, 'Inscrit'),
    ('RANAIVO', 'Paul', '2006-11-03', 'Toamasina', 'Malagasy', 'Masculin', 'L1',
     'Medecine', 'Medecine generale', '2026-2027', 'Quartier Sud 8', '101000000003',
     'paul.fictif@example.com', '0330000003', 'FICTIF-L1-003', 2025, 'En attente');

INSERT INTO inscrits_m1
    (nom, prenom, date_naissance, lieu_naissance, nationalite, sexe, niveau,
     mention, parcours, annee_univ, adresse, cin, email, telephone,
     numero_bacc, annee_bacc, statut_inscription, licence, annee_licence)
VALUES
    ('RANDRIA', 'Luc', '2002-04-18', 'Antananarivo', 'Malagasy', 'Masculin', 'M1',
     'Informatique', 'IA et Data', '2026-2027', 'Lot I A 22', '101000000004',
     'luc.fictif@example.com', '0320000004', 'FICTIF-M1-001', 2021, 'Inscrit',
     'Licence Informatique', 2025),
    ('RAKOTOMALALA', 'Sarah', '2003-02-09', 'Antsirabe', 'Malagasy', 'Feminin', 'M1',
     'Gestion', 'Comptabilite', '2026-2027', 'Lot IV C 09', '101000000005',
     'sarah.fictive@example.com', '0320000005', 'FICTIF-M1-002', 2022, 'Inscrit',
     'Licence Gestion', 2024);
