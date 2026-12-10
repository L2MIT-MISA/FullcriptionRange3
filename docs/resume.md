# Résumé — administration

## Implémenté

- Connexion : `/admin/login`
- Déconnexion : `/admin/logout` (POST)
- Filtre d'authentification sur `/admin/*`
- Hachage PBKDF2 (sel aléatoire, 210 000 itérations)
- Lecture du compte dans PostgreSQL
- Compte de démonstration : `admin` / `admin1234`
- Redirection après connexion et déconnexion : `Admission.jsp`

## Fichiers

- `commun/modele/Administrateur.java`
- `commun/util/MotDePasse.java`
- `commun/util/ConnexionBD.java`
- `commun/dao/AdministrateurDao.java`
- `commun/service/AdministrateurService.java`
- `commun/servlet/AdminLoginServlet.java`
- `commun/servlet/AdminLogoutServlet.java`
- `commun/filtre/AdminAuthFilter.java`
- `webapp/admin/login.jsp`
- `webapp/css/admin.css`

## Non implémenté

- Gestion des administrateurs
- Tableau de bord et traitement des dossiers
- Changement de mot de passe
- Protection CSRF

## Vérification

```bash
mvn -B -ntp -f webapp/pom.xml package
```
