# FullcriptionRange3 — Scolarité

Application web de **préinscription**, **inscription** et **réinscription** universitaires.

- Spécifications fonctionnelles : [docs/specifications.md](docs/specifications.md)
- Règles partagées entre les équipes (tables, URLs, session) : [docs/CONTRAT.md](docs/CONTRAT.md)
- Fonctionnement de l'administration (comptes, connexion) : [docs/administration.md](docs/administration.md)
- Règles de travail Git : [CONTRIBUTING.md](CONTRIBUTING.md)
- Vues d’administration des inscrits : [docs/vues-admin-inscription.md](docs/vues-admin-inscription.md)
- Charte graphique officielle : [Charte Graphique.pdf](Charte%20Graphique.pdf)

## Technologies

| Élément | Version |
|---|---|
| Java | 17 |
| Serveur | Apache Tomcat **10.1** (10.0 et 9 ne sont pas compatibles) |
| Web | Servlet 6.0, JSP 3.1, JSTL 3.0 |
| Base de données | PostgreSQL (JDBC) |
| Build | Maven 3.9 |

Tomcat ne fournit ni EJB, ni JPA, ni JAX-RS, ni CDI : ne pas les utiliser.

## Arborescence

```text
FullcriptionRange3/
|-- README.md
|-- CONTRIBUTING.md
|-- config.exemple.properties
|-- docs/
|   |-- specifications.md
|   `-- CONTRAT.md
|-- sql/
|   `-- schema.sql
`-- webapp/
    |-- pom.xml
    `-- src/main/
        |-- java/mg/scolarite/
        |   |-- commun/
        |   |-- preinscription/   servlet, service, dao, modele
        |   |-- inscription/      servlet, service, dao, modele
        |   `-- reinscription/    servlet, service, dao, modele
        |-- resources/
        `-- webapp/
            |-- WEB-INF/web.xml
            |-- Admission.jsp
            |-- preinscription/  inscription/  reinscription/
            `-- css/  js/
```

## Rôle des packages

| Package | Contenu |
|---|---|
| `commun` | Connexion à la base, session, exceptions, éléments utilisés par plusieurs phases |
| `<phase>.servlet` | Servlets `@WebServlet` : lecture de la requête, appel du service, renvoi vers la JSP |
| `<phase>.service` | Règles métier (classes Java simples) |
| `<phase>.dao` | Accès à la base en JDBC, uniquement avec `PreparedStatement` |
| `<phase>.modele` | Classes Java simples correspondant aux tables |

Règle : une phase n'importe jamais une classe d'une autre phase. Ce qui est partagé va dans `commun`.

## Installation

1. Créer la base, puis exécuter `sql/schema.sql`.
2. Copier `config.exemple.properties` vers `webapp/src/main/resources/config.properties` et le remplir.
   Ce fichier est ignoré par Git : il contient vos identifiants.

La phase réinscription propose actuellement la vérification du matricule et de la décision du jury (`ADMIS` ou `REDOUBLANT`) pour l'année de résultat configurée dans `ReinscriptionService`. La suite du parcours dépend encore de l'écran `/reinscription/informations`.

## Compiler et déployer

```bash
cd webapp
mvn package
```

Copier `webapp/target/scolarite.war` dans le dossier `webapps/` de Tomcat, démarrer Tomcat, puis ouvrir :

```text
http://localhost:8080/scolarite/
```

En cas d'erreur : consulter `logs/catalina.<date>.log` de Tomcat.
