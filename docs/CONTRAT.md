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

## Exemples de tables

| Table | Contenu principal | Phase propriétaire |
|---|---|---|
| `etudiant` | matricule, identité, contacts | commun |
| `formation` | établissement, mention, parcours, niveau | commun |
| `annee_universitaire` | libellé, dates d'ouverture | commun |
| `preinscription` | numéro, statut, date, bac | préinscription |
| `inscription` | étudiant, formation, année, type, statut | inscription |
| `resultat_annuel` | étudiant, année, décision du jury | réinscription |

## Conventions de nommage

- Tables et colonnes : minuscules, `snake_case`, au singulier.
- Classes : français, `PascalCase` (`ReinscriptionServlet`, `EtudiantDao`).
- Statuts : valeurs en majuscules (`EN_ATTENTE`, `ACCEPTE`, `REJETE`, `INSCRIT`, `REINSCRIT`).
