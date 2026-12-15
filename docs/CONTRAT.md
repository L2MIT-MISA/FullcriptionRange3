# Contrat entre les équipes

Ce fichier fixe ce que plusieurs phases utilisent en commun.
Toute modification passe par une pull request dédiée, relue par une personne de chaque phase.

- Fonctionnement de l'administration (comptes, connexion) : [administration.md](administration.md)

## URLs

| Phase          | Servlet           | Pages JSP                |
| -------------- | ----------------- | ------------------------ |
| Accueil        | —                 | `/Admission.jsp`         |
| Administration | `/admin/login`, `/admin/logout`, `/admin/admins`, `/admin/liste-admis`, `/admin/etudiants`, `/admin/parametres` | `webapp/admin/` |
| Préinscription | `/preinscription` | `webapp/preinscription/` |
| Inscription    | `/inscription`    | `webapp/inscription/`    |
| Réinscription  | `/reinscription`  | `webapp/reinscription/`  |

## Session (validation du dossier → confirmation)

- `etudiant` : instance de `Etudiant` (matricule et niveau actuel renseignés).
- `validation` : `Boolean.TRUE` quand le dossier est validé, puis redirection vers `/reinscription/confirmation`.
- La confirmation génère le numéro d'inscription et enregistre la ligne dans `reinscription`.

## Tables

| Table                 | Contenu principal                          | Phase propriétaire |
| --------------------- | ------------------------------------------ | ------------------ |
| `administrateur`      | identifiant, hash, mention                 | commun             |
| `annee_universitaire` | libellé, dates d'ouverture, date limite de préinscription (`TIMESTAMPTZ`, NULL = aucune) | commun |
| `formation`           | établissement, mention, parcours, niveau   | commun             |
| `candidat`            | numéro, statut, année, formation choisie   | préinscription     |
| `identite`            | identité du candidat                       | préinscription     |
| `baccalaureat`        | série, numéro, mention, année              | préinscription     |
| `conseil_formation`   | filières alternatives proposées            | préinscription     |
| `paiement`            | référence bancaire, statut de vérification | commun             |
| `document`            | type, fichier, statut de vérification      | commun             |
| `inscription`         | étudiant, formation, année, type, statut   | inscription        |
| `etudiant`            | matricule, nom, prénom, niveau actuel      | réinscription      |
| `resultat_annuel`     | étudiant, année, décision du jury          | réinscription      |
| `reinscription`       | étudiant, année, niveau, numéro            | réinscription      |
| `reference_bancaire`  | code, status d'utilisation, etudiant_id    | réinscription      |

Le schéma minimal des trois tables nécessaires à cette vérification se trouve dans `sql/schema.sql`.

## Conventions de nommage

- Tables et colonnes : minuscules, `snake_case`, au singulier.
- Classes : français, `PascalCase` (`ReinscriptionServlet`, `EtudiantDao`).
- Statuts : valeurs en majuscules (`EN_ATTENTE`, `ACCEPTE`, `REJETE`, `INSCRIT`, `REINSCRIT`).
