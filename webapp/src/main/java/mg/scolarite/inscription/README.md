# Architecture du module Inscription

Ce module transforme une préinscription acceptée en inscription universitaire. Il reste isolé dans le package `mg.scolarite.inscription`.

## Couches

- `modele/` : objets métier et données du module (par exemple `Inscription`, `Etudiant`, `Paiement`).
- `dao/` : accès JDBC aux données. Les requêtes SQL restent ici.
- `service/` : règles métier et validations, sans logique HTTP ni SQL direct.
- `servlet/` : contrôleurs HTTP ; ils valident la requête, appellent les services et choisissent la vue.

## Parcours

1. Rechercher une préinscription acceptée.
2. Vérifier ou compléter les données et les pièces requises.
3. Vérifier le paiement.
4. Créer l'inscription et attribuer le matricule selon les règles du projet.
5. Afficher la confirmation et, lorsque ces fonctions seront implémentées, fournir les documents associés.

## Règles de dépendance

`servlet` → `service` → `dao` → base de données. Les objets de `modele` sont partagés entre les couches. Les JSP ne contiennent pas de règles métier ni de requêtes SQL.

Les détails métier et les règles de base de données sont à confirmer avec les spécifications du projet avant leur implémentation.
