# Portail d'administration unifié

L'espace administrateur a été entièrement réécrit sous le nom **Portail d'administration** (`mg.scolarite.inscription.servlet.AdminPortailServlet`), dans le même style bleu et blanc que `Admission.jsp` (`css/admission.css`, `css/admin-inscrits.css`).

## Écrans

| Route | Vue | Fonction |
|---|---|---|
| `/admin/login` | `admin/login.jsp` | Connexion (PBKDF2 + CSRF), blason et étapes. |
| `/admin` | `admin/tableau-de-bord.jsp` | Tableau de bord : compteurs et accès rapides. |
| `/admin/inscrits` | `inscription/admin/*.jsp` | Liste officielle L1/M1 : recherche, filtres, tri, ajout, modification, suppression confirmée, export CSV, exemples. |
| `/admin/liste-admis` | `admin/admis.jsp` | Autoriser / refuser / basculer / supprimer un candidat. |
| `/admin/etudiants` | `admin/etudiants.jsp` | Consultation des dossiers d'inscription et de réinscription. |
| `/admin/admins` | `admin/comptes.jsp` | Création et activation des comptes (super admin). |
| `/admin/parametres` | `admin/parametres.jsp` | Année active et date limite de préinscription (super admin). |

Toutes les pages partagent un en-tête commun (`admin/fragments/entete.jsp`), une fiche récapitulative latérale et une navigation cohérente. Les POST sont protégés par `AdminCsrfFilter` et `/admin/*` par `AdminAuthFilter`.

## Compte initial

`admin` / `admin1234` (hash PBKDF2 dans la table `administrateur`).

## Couche de données conservée

Les services et DAO partagés (`ConnexionBD`, `CampagneService`, `AdministrateurService`, `ListeAdmisService`, `EtudiantAdminService`, `JetonCsrf`, `MotDePasse`) restent utilisés par les autres phases (préinscription, inscription, réinscription) et par le portail.
