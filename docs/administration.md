# Administration

Ce document décrit le fonctionnement réel de l'administration : comptes, connexion, et fonctionnalités livrées.

---

## 1. Rôles et permissions

Il existe **deux types de comptes** :

| Type | Permissions |
|---|---|
| **Super admin** | Accès complet : gestion des comptes (`/admin/admins`), paramètres et date limite de préinscription (`/admin/parametres`), gestion de la liste des étudiants autorisés pour toutes les mentions (`/admin/liste-admis`), consultation et suppression des étudiants d'inscription et de réinscription (`/admin/etudiants`). |
| **Admin (normal)** | Rattaché à une **mention** : il consulte, ajoute, supprime et autorise/interdit uniquement les étudiants autorisés de sa mention (`/admin/liste-admis`), et consulte/supprime uniquement les étudiants inscrits de sa mention (`/admin/etudiants`). Les paramètres et la gestion des comptes lui sont interdits (403), ainsi que la liste des étudiants de réinscription. |

> Une **mention** est une spécialité (ex. « Informatique »). Le champ `mention` du compte admin est saisi à la création du compte. Si un admin normal tente d'agir sur une autre mention, l'opération est refusée côté serveur.

---

## 2. Comptes administrateurs

### a) Le super admin initial

Créé une fois par `sql/schema.sql` (section seeds), avec `super_admin = TRUE`.

Le fichier livré contient un hash **à remplacer** (`pbkdf2$REMPLACER$REMPLACER$REMPLACER`) : aucun mot de passe n'est versionné. Avant d'exécuter le script, générer l'empreinte :

```
java -cp <classes-compilées> mg.scolarite.commun.util.MotDePasse <motdepasse>
```

Tant que le hash n'est pas remplacé, la connexion est impossible.

### b) Les admins suivants

Créés **par le super admin uniquement** depuis `/admin/admins` : identifiant, mot de passe (8 caractères minimum), nom, mention, case « super admin ». Le mot de passe est enregistré haché (PBKDF2), le compte est créé `actif = true`. Un identifiant déjà utilisé est refusé.

Actions disponibles : activer/désactiver un compte (impossible de désactiver son propre compte), réinitialiser le mot de passe.

### Table `administrateur`

| Colonne | Rôle |
|---|---|
| `id` | Identifiant technique. |
| `identifiant` | Nom de connexion (unique). |
| `mot_de_passe_hash` | Empreinte PBKDF2 (jamais le mot de passe). |
| `nom` | Nom affiché. |
| `mention` | Mention rattachée à l'admin. |
| `super_admin` | `true` = super admin ; `false` = admin normal. |
| `actif` | `true` = peut se connecter, `false` = bloqué. |
| `date_creation` | Date de création. |

---

## 3. Connexion et déconnexion

- `GET /admin/login` : affiche le formulaire ; si une session admin existe, redirige vers l'accueil (`/admin/admins` pour un super admin, `/admin/liste-admis` pour un admin normal).
- `POST /admin/login` : vérifie identifiant, compte actif et mot de passe (PBKDF2), détruit l'ancienne session puis en ouvre une nouvelle avec l'administrateur (hash effacé).
- `POST /admin/logout` : invalide la session et redirige vers `Admission.jsp`.
- **Erreur de connexion** : message générique « Identifiant ou mot de passe incorrect. ».

### Filtres

- **`AdminAuthFilter`** sur `/admin/*` : exige une session `admin` (sauf `/admin/login` et `/admin/logout`), ajoute `Cache-Control: no-store` et `Pragma: no-cache`. Les chemins `/admin/admins*` et `/admin/parametres*` sont réservés au super admin (403 sinon).
- **`AdminCsrfFilter`** sur `/admin/*` : génère un jeton CSRF par session, l'expose aux JSP via `${csrf}`, et exige un jeton valide sur chaque POST (comparaison en temps constant). Absent ou invalide → 403.

### Session

- `session-timeout` de 30 minutes (`WEB-INF/web.xml`).
- Cookie `http-only` et `SameSite=Lax` (`META-INF/context.xml`).
- **Sécurité** : utiliser HTTPS en production.

---

## 4. Fonctionnalités livrées

### 4.1 Liste des étudiants autorisés pour l'inscription — `/admin/liste-admis`

Gère la table `liste_admis` utilisée par le module `inscription` pour autoriser la connexion d'un candidat (numéro de bac + niveau) et ses filières (`admis = true`).

- **Consulter** : liste avec filtres niveau (L1/M1), mention (super admin), parcours et recherche (numéro de bac, nom, prénom).
- **Ajouter** : `numero_bacc`, `niveau`, `nom`, `prenom`, `mention`, `parcours`, case `admis`.
- **Autoriser / interdire** : bascule `admis`.
- **Supprimer** : suppression de la ligne.

Un admin normal ne voit et ne modifie que les lignes de sa mention ; la mention de ses ajouts est forcée à la sienne. Le super admin agit sur toutes les mentions.

### 4.2 Consultation et suppression des étudiants — `/admin/etudiants`

Trois sources :

| Onglet | Table | Filtres | Accès |
|---|---|---|---|
| Inscription L1 | `inscrits_l1` | mention (super admin), recherche | super admin et admin normal (sa mention) |
| Inscription M1 | `inscrits_m1` | mention (super admin), recherche | super admin et admin normal (sa mention) |
| Réinscription | `etudiant` | recherche (matricule, nom, prénom) | **super admin uniquement** |

- **Lire** : liste filtrée et fiche détail (`action=detail&id=...`).
- **Supprimer** (POST, CSRF) :
  - `inscrits_l1` / `inscrits_m1` : suppression des pièces liées dans `pieces_inscrits` puis de la ligne, dans une transaction ;
  - `etudiant` : mise à jour des `reference_bancaire` liées (`etudiant_id = NULL`, `utilisee = FALSE`), suppression de `resultat_annuel`, `reinscription`, puis de l'étudiant, dans une transaction.

La table `etudiant` ne portant pas de mention, cet onglet est réservé au super admin.

### 4.3 Date et heure limites de préinscription — `/admin/parametres`

Réservé au super admin.

- Colonne `annee_universitaire.date_limite_preinscription` (`TIMESTAMPTZ`, `NULL` = aucune limite), ajoutée dans `sql/schema.sql`.
- Page : affiche l'année active (`active = TRUE`) et la date limite courante, formulaire `datetime-local` pour la fixer/modifier (vide = retirer la limite).
- La saisie est interprétée dans le fuseau horaire du serveur (`ZoneId.systemDefault()`), stockée en `TIMESTAMPTZ` et comparée à l'instant courant.
- **Application** : `FormulairePreinscriptionServlet` appelle `CampagneService.estPreinscriptionOuverte()`. Si la date limite est dépassée, l'accès au formulaire affiche « La période de préinscription est clôturée. » et la soumission POST est refusée. La date limite est affichée sur le formulaire lorsqu'elle est définie.

---

## 5. URLs d'administration

| Méthode | URL | Accès |
|---|---|---|
| GET/POST | `/admin/login` | public |
| POST | `/admin/logout` | session requise (CSRF) |
| GET/POST | `/admin/admins` | super admin |
| GET/POST | `/admin/liste-admis` | admin connecté (portée mention) |
| GET/POST | `/admin/etudiants` | admin connecté (inscription : sa mention ; réinscription : super admin) |
| GET/POST | `/admin/parametres` | super admin |

---

## 6. Où se trouve le code

| Élément | Emplacement |
|---|---|
| Modèles admin / campagne | `commun/modele/Administrateur.java`, `AnneeUniversitaire.java`, `EtudiantAutorise.java`, `EtudiantInscrit.java`, `EtudiantReinscription.java` |
| DAO | `commun/dao/AdministrateurDao.java`, `ListeAdmisDao.java`, `EtudiantAdminDao.java`, `AnneeDao.java` |
| Services | `commun/service/AdministrateurService.java`, `ListeAdmisService.java`, `EtudiantAdminService.java`, `CampagneService.java` |
| Hachage / CSRF | `commun/util/MotDePasse.java`, `JetonCsrf.java`, `ConnexionBD.java` |
| Servlets | `commun/servlet/AdminLoginServlet.java`, `AdminLogoutServlet.java`, `AdminGestionServlet.java`, `AdminListeAdmisServlet.java`, `AdminEtudiantsServlet.java`, `AdminParametresServlet.java` |
| Filtres | `commun/filtre/AdminAuthFilter.java`, `AdminCsrfFilter.java` |
| Pages | `webapp/admin/login.jsp`, `admins.jsp`, `liste-admis.jsp`, `etudiants.jsp`, `etudiant-detail.jsp`, `parametres.jsp`, `fragments/navigation.jsp` |
| Styles | `webapp/css/admin.css` |
| Contrôle deadline | `preinscription/servlet/FormulairePreinscriptionServlet.java` + `preinscription/FormulairePreinscription.jsp` |

> **Fichiers partagés** : `commun/`, `sql/schema.sql`, `docs/CONTRAT.md`, `web.xml`, `pom.xml`. Toute modification passe par une pull request dédiée (voir `CONTRIBUTING.md`).

---

## 7. Non implémenté

- Traitement des dossiers de préinscription (valider / conseiller / rejeter, liste des validés, notifications).
- Vérification automatique des paiements par fichier de rapprochement bancaire.
- Vérification des documents.
- Changement de mot de passe par l'admin connecté.
- Limitation des tentatives de connexion / journal d'audit.
- Invalidation immédiate des sessions lors d'une désactivation ou réinitialisation de mot de passe.

---

## 8. Questions fréquentes

- **J'ai oublié mon mot de passe.** Le super admin le réinitialise depuis `/admin/admins`.
- **« Identifiant ou mot de passe incorrect ».** Vérifier la casse et que le compte n'est pas passé à `actif = false`.
- **Je suis admin normal et je vois « Action réservée au super administrateur ».** Les paramètres, la gestion des comptes et l'onglet Réinscription des étudiants sont réservés au super admin.
- **La préinscription affiche « La période de préinscription est clôturée ».** La date limite de l'année active est dépassée ; le super admin peut la modifier dans `/admin/parametres`.
