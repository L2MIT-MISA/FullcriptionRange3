# Résumé — administration

## Implémenté

- Connexion : `/admin/login`
- Déconnexion : `/admin/logout` (POST)
- Filtre d'authentification sur `/admin/*`
- Hachage PBKDF2 (sel aléatoire, 210 000 itérations)
- Lecture du compte dans PostgreSQL
- Redirection après connexion et déconnexion : `Admission.jsp`
- Gestion des comptes : `/admin/admins` (créer, activer, désactiver, réinitialiser un mot de passe), réservée au super admin
- Protection CSRF : jeton obligatoire sur chaque POST vers `/admin/*` (`AdminCsrfFilter` + `JetonCsrf`)
- Cookie de session `http-only` et `SameSite=Lax`

## Fichiers

- `commun/modele/Administrateur.java`
- `commun/util/MotDePasse.java`
- `commun/util/ConnexionBD.java`
- `commun/util/JetonCsrf.java`
- `commun/dao/AdministrateurDao.java`
- `commun/service/AdministrateurService.java`
- `commun/servlet/AdminLoginServlet.java`
- `commun/servlet/AdminLogoutServlet.java`
- `commun/servlet/AdminGestionServlet.java`
- `commun/filtre/AdminAuthFilter.java`
- `commun/filtre/AdminCsrfFilter.java`
- `webapp/admin/login.jsp`
- `webapp/admin/admins.jsp`
- `webapp/css/admin.css`
- `webapp/META-INF/context.xml`

## Compte initial

Le seed de `sql/schema.sql` ne contient **aucun mot de passe en clair** : le hash est à générer avant l'exécution (voir `docs/administration.md`).

## Non implémenté

- Tableau de bord et traitement des dossiers
- Changement de mot de passe par l'admin connecté
- Filtrage des dossiers par mention
- Protection contre les tentatives répétées de connexion

## Vérification

```bash
mvn -B -ntp -f webapp/pom.xml package
```