# Contrat entre les équipes

Ce fichier fixe ce que plusieurs phases utilisent en commun.
Toute modification passe par une pull request dédiée, relue par une personne de chaque phase.

## URLs

| Phase | Servlet | Pages JSP |
|---|---|---|
| Accueil | — | `/Admission.jsp` |
| Préinscription | `/preinscription` | `webapp/preinscription/` |
| Inscription | `/inscription` | `webapp/inscription/` |
| Réinscription | `/reinscription` | `webapp/reinscription/` |

<<<<<<< Updated upstream
Une équipe ne déclare que des URLs commençant par le nom de sa phase (ex. `/reinscription/paiement`).

## Attributs de session

| Nom | Type | Posé par | Contenu |
|---|---|---|---|
| `utilisateur` | à définir | `commun` | Utilisateur connecté |
| `matricule` | `String` | inscription | Matricule de l'étudiant |
| `numeroPreinscription` | `String` | préinscription | Numéro unique de préinscription |

## Tables

Proposition issue de `docs/specifications.md`, à valider en équipe avant d'écrire `sql/schema.sql`.
=======
La première étape de réinscription vérifie le matricule et le résultat de l'année précédente. Après validation, le matricule est stocké dans la session sous `matricule` puis l'application redirige vers `/reinscription/informations` (étape suivante à implémenter).

## Exemples de tables
>>>>>>> Stashed changes

| Table | Contenu principal | Phase propriétaire |
|---|---|---|
| `etudiant` | matricule, identité, contacts | commun |
| `formation` | établissement, mention, parcours, niveau | commun |
| `annee_universitaire` | libellé, dates d'ouverture | commun |
| `paiement` | montant, mode, référence, date | commun |
| `document` | type, fichier, statut de vérification | commun |
| `utilisateur` | identifiant, mot de passe haché, rôle | commun |
| `preinscription` | numéro, statut, date, bac | préinscription |
| `inscription` | étudiant, formation, année, type, statut | inscription |
| `resultat_annuel` | étudiant, année, décision du jury | réinscription |

Le schéma minimal des trois tables nécessaires à cette vérification se trouve dans `sql/schema.sql`.

## Conventions de nommage

- Tables et colonnes : minuscules, `snake_case`, au singulier.
- Classes : français, `PascalCase` (`ReinscriptionServlet`, `EtudiantDao`).
- Statuts : valeurs en majuscules (`EN_ATTENTE`, `ACCEPTE`, `REJETE`, `INSCRIT`, `REINSCRIT`).
