- Charte graphique officielle : `Charte Graphique.pdf` (option « Encre & Safran », édition 2), déclinée dans `webapp/src/main/webapp/css/charte.css` et complétée par `css/admin-inscrits.css`.
# Vues d'administration des inscrits — changements et dépendances

## Objectif

Afficher dans `webapp/` les résultats fournis par le module `admin-inscription`
(liste officielle des étudiants L1/M1) : liste, filtres, fiche détail, ajout et suppression.

Le module `admin-inscription/` reste inchangé ; son modèle, ses DAO et ses services ont été
portés dans `webapp` sous le package `mg.scolarite.inscription.admin` pour être utilisables
par des servlets Java 17 / Servlet 6.

## Fichiers ajoutés dans `webapp`

| Fichier | Rôle |
|---|---|
| `src/main/java/mg/scolarite/inscription/admin/config/Configuration.java` | Lecture de `config.properties` (avec possibilité de surcharge par variables d'environnement). |
| `src/main/java/mg/scolarite/inscription/admin/config/DatabaseConnection.java` | Connexion JDBC PostgreSQL, sans identifiant codé en dur. |
| `src/main/java/mg/scolarite/inscription/admin/util/MotDePasse.java` | Vérification PBKDF2 du mot de passe administrateur. |
| `src/main/java/mg/scolarite/inscription/admin/modele/Etudiant.java` | Modèle L1/M1 (ajout de `getStatutInscription()`, `setEmail()` public). |
| `src/main/java/mg/scolarite/inscription/admin/modele/EtudiantException.java` | Exception conservée pour compatibilité. |
| `src/main/java/mg/scolarite/inscription/admin/dao/*.java` | Interfaces et implémentations JDBC ; connexion ouverte et fermée **par opération** ; `getById`, `getMentions`, `rechercheParNom` et `supprimer` implémentés. |
| `src/main/java/mg/scolarite/inscription/admin/service/*.java` | Services L1/M1, interface commune `ServiceInscrit`, `ProviderService`. |
| `src/main/java/mg/scolarite/inscription/admin/filtre/AdminAuthFilter.java` | Protection de `/admin/*` (session `admin`). |
| `src/main/java/mg/scolarite/inscription/admin/servlet/AdminLoginServlet.java` | Connexion administrateur (CSRF + PBKDF2). |
| `src/main/java/mg/scolarite/inscription/admin/servlet/AdminLogoutServlet.java` | Déconnexion. |
| `src/main/java/mg/scolarite/inscription/admin/servlet/AdminInscriptionServlet.java` | Liste, filtres, détail, ajout, suppression. |
| `src/main/webapp/admin/{inscrits,detail,ajouter,login}.jsp` | Vues JSTL, sans SQL ni règle métier. |
| `src/main/webapp/css/charte.css` et `src/main/webapp/css/admin-inscrits.css` | Styles des vues. |
| `src/main/resources/config.properties.example` | Modèle de configuration (à copier vers `config.properties`). |
| `src/test/java/mg/scolarite/inscription/admin/**` | Tests modèle, services (Mockito) et hachage. |

## Fichiers modifiés

| Fichier | Changement |
|---|---|
| `webapp/pom.xml` | Ajout du pilote PostgreSQL, de Mockito, montée de JUnit et Surefire. |
| `webapp/src/main/webapp/WEB-INF/web.xml` | Session de 30 minutes, cookie `HttpOnly`. |
| `webapp/src/main/webapp/Admission.jsp` | Lien vers l'administration des inscrits. |

## Dépendances ajoutées / modifiées

| Dépendance | Avant | Après | Raison |
|---|---|---|---|
| `org.postgresql:postgresql` | absente | `42.7.7` (compile) | Requêtes JDBC vers `gestion_inscriptions`. |
| `org.mockito:mockito-junit-jupiter` | absente | `5.14.2` (test) | Tests des services sans base de données. |
| `org.junit.jupiter:junit-jupiter` | `5.10.2` | `5.11.4` | Alignement sur la version déjà utilisée par `admin-inscription`. |
| `maven-surefire-plugin` | `3.2.5` | `3.5.2` | Exécution des tests JUnit 5. |

Aucune dépendance applicative n'a été ajoutée côté JSP : JSTL et l'API Servlet fournie par
Tomcat restent inchangées. La compilation reste en **Java 17 / Servlet 6.0 / Tomcat 10.1**.

## Configuration

1. Copier `webapp/src/main/resources/config.properties.example` vers
   `webapp/src/main/resources/config.properties`.
2. Renseigner `db.url`, `db.utilisateur`, `db.motdepasse` (base `gestion_inscriptions`,
   script `Liste-Officiel-Inscrits.sql`).
3. Le compte d'administration est défini par `admin.identifiant` et
   `admin.mot_de_passe_hash` (hash PBKDF2 de `admin1234` fourni en exemple).
   Les variables d'environnement `DB_URL`, `DB_UTILISATEUR`, `DB_MOTDEPASSE`,
   `ADMIN_IDENTIFIANT` et `ADMIN_MOT_DE_PASSE_HASH` surchargent le fichier.
4. `config.properties` est ignoré par Git : ne jamais le committer.

## Routes HTTP

| Méthode | URL | Résultat |
|---|---|---|
| GET | `/admin/login` | Formulaire de connexion. |
| POST | `/admin/login` | Vérification CSRF + PBKDF2, session `admin`. |
| POST | `/admin/logout` | Invalidation de la session. |
| GET | `/admin/inscrits?niveau=L1\|M1&mention=...&parcours=...` | Liste filtrée. |
| GET | `/admin/inscrits?action=detail&niveau=...&id=...` | Fiche détail. |
| GET | `/admin/inscrits?action=ajouter&niveau=...` | Formulaire d'ajout. |
| POST | `/admin/inscrits` (`action=ajouter`) | Ajout d'un étudiant. |
| POST | `/admin/inscrits` (`action=supprimer`) | Suppression d'un étudiant. |

Toutes les routes `/admin/*` sauf `login` et `logout` exigent la session `admin`.
Chaque POST vérifie le jeton CSRF stocké en session.

## Tests

```bash
mvn -B -ntp -f webapp/pom.xml test
mvn -B -ntp -f webapp/pom.xml package
```

Les tests unitaires n'ont **pas besoin de base de données** : les DAO sont simulés avec
Mockito. Les tests d'intégration de l'ancien module `admin-inscription` n'ont pas été repris,
car ils utilisaient des identifiants en dur et une connexion non isolée (les insertions
restaient en base malgré le `rollback`).

Pour tester dans le navigateur : créer la base avec `Liste-Officiel-Inscrits.sql`, remplir
`config.properties`, déployer `webapp/target/scolarite.war` sur Tomcat 10.1, ouvrir
`http://localhost:8080/scolarite/admin/login` (`admin` / `admin1234`), puis consulter
`/admin/inscrits`.

## Limites connues

- Les statuts SQL restent `Inscrit`, `En attente`, `Annule`, `Transfere` (format initial du
  module) et non les majuscules imposées par `docs/CONTRAT.md`.
- `rechercheParNom` est câblé dans le DAO mais aucune vue ne l'expose encore.
- Aucune pagination : toutes les lignes sont chargées et affichées.
- La charte graphique est reprise de la branche `inscription` (`css/charte.css`) et complétée par `css/admin-inscrits.css`.
- Le mot de passe administrateur est configuré dans `config.properties` et non dans une
  table `administrateur` : l'intégration avec le module admin de `develop` reste à faire.

## Modification d’un inscrit

Le service `modifierInscrit`, porté du module `admin-inscription`, met à jour un étudiant identifié par son `numero_inscription` via `EtudiantL1Dao.modifierEtudiant` / `EtudiantM1Dao.modifierEtudiant`. La vue `inscription/admin/modifier.jsp` préremplit tous les champs ; `AdminInscriptionServlet` gère `action=modifier` en GET (chargement) et POST (enregistrement), avec jeton CSRF et redirection `flash=modifie`.

## Donnees de demonstration

Le script `sql/donnees_fictives.sql` insere trois etudiants L1 et deux M1 dont le numero de baccalaureat commence par `FICTIF-`. Il est idempotent : il supprime d’abord les anciennes lignes fictives. Les memes exemples peuvent etre charges depuis la liste avec le bouton « Charger les exemples ».

Le bouton « Reinitialiser les donnees fictives » ouvre une page de confirmation affichant le nombre de lignes concernees, puis supprime uniquement les lignes `FICTIF-` des deux niveaux. Les inscriptions reelles ne sont jamais touchees.

Scenarios de test rapides :
1. Charger les exemples, verifier 3 lignes L1 et 2 lignes M1.
2. Filtrer par mention « Informatique » puis par parcours « Dev Web ».
3. Modifier un etudiant fictif (le numero d’inscription reste fixe).
4. Reinitialiser : la liste revient a zero, puis recharger les exemples.
