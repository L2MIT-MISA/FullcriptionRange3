# Contrat entre les équipes

Ce fichier fixe ce que plusieurs phases utilisent en commun.
Toute modification passe par une pull request dédiée, relue par une personne de chaque phase.

- Fonctionnement de l'administration (comptes, connexion) : [administration.md](administration.md)

## URLs

| Phase | Servlet | Pages JSP |
|---|---|---|
| Accueil | — | `/Admission.jsp` |
| Préinscription | `/preinscription` | `webapp/preinscription/` |
| Inscription | `/inscription` | `webapp/inscription/` |
| Réinscription | `/reinscription` | `webapp/reinscription/` |

Une équipe ne déclare que des URLs commençant par le nom de sa phase (ex. `/reinscription/paiement`).

La première étape de réinscription vérifie le matricule et le résultat de l'année précédente. Après validation, le matricule est stocké dans la session sous `matricule` puis l'application redirige vers `/reinscription/informations` (étape suivante à implémenter).

## Tables

| Table | Contenu principal | Phase propriétaire |
|---|---|---|
| `administrateur` | identifiant, hash, mention | commun |
| `annee_universitaire` | libellé, dates d'ouverture | commun |
| `formation` | établissement, mention, parcours, niveau | commun |
| `candidat` | numéro, statut, année, formation choisie | préinscription |
| `identite` | identité du candidat | préinscription |
| `baccalaureat` | série, numéro, mention, année | préinscription |
| `conseil_formation` | filières alternatives proposées | préinscription |
| `paiement` | référence bancaire, statut de vérification | commun |
| `document` | type, fichier, statut de vérification | commun |
| `inscription` | étudiant, formation, année, type, statut | inscription |
| `etudiant` | matricule, nom, prénom | réinscription |
| `resultat_annuel` | étudiant, année, décision du jury | réinscription |

Le schéma minimal des trois tables nécessaires à cette vérification se trouve dans `sql/schema.sql`.

## Conventions de nommage

- Tables et colonnes : minuscules, `snake_case`, au singulier.
- Classes : français, `PascalCase` (`ReinscriptionServlet`, `EtudiantDao`).
- Statuts : valeurs en majuscules (`EN_ATTENTE`, `ACCEPTE`, `REJETE`, `INSCRIT`, `REINSCRIT`).
