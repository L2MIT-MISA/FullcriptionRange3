# Scolarité — socle du projet

Projet Maven multi-module pour les phases : **préinscription**, **inscription** et **réinscription** universitaires.

Le socle utilise Jakarta EE 10, Maven et Java 17. Il ne contient pas encore de logique métier.

## Modules

| Module | Rôle | Packaging | Dépendances |
|---|---|---|---|
| `common` | Éléments partagés : entités JPA, enums et exceptions | JAR | Aucune |
| `preinscription` | Première phase du parcours | JAR | `common` |
| `inscription` | Deuxième phase du parcours | JAR | `common` |
| `reinscription` | Troisième phase du parcours | JAR | `common` |
| `webapp` | Assemblage final déployable | WAR | Tous les modules |

Les modules métier ne dépendent jamais les uns des autres. Toute règle ou donnée réellement commune appartient à `common`.

## Namespace Java simplifié

Le chemin Java inutile `mg/univ/scolarite` a été supprimé. Le nouveau namespace racine est :

```text
mg.scolarite
```

Exemples :

```text
mg.scolarite.common.entity
mg.scolarite.preinscription.boundary
mg.scolarite.preinscription.control
mg.scolarite.preinscription.entity
mg.scolarite.inscription.boundary.dto
mg.scolarite.reinscription.control
mg.scolarite.webapp.config
```

Les identifiants Maven utilisent également `mg.scolarite` comme `groupId`.

## Arborescence

```text
Range3/
├── pom.xml
├── README.md
├── CONTRIBUTING.md
├── common/
│   └── src/main/java/mg/scolarite/
│       ├── entity/
│       ├── enums/
│       └── exception/
├── preinscription/
│   └── src/main/java/mg/scolarite/preinscription/
│       ├── boundary/
│       │   └── dto/
│       ├── control/
│       └── entity/
├── inscription/
│   └── src/main/java/mg/scolarite/inscription/
│       ├── boundary/
│       │   └── dto/
│       └── control/
├── reinscription/
│   └── src/main/java/mg/scolarite/reinscription/
│       ├── boundary/
│       │   └── dto/
│       ├── control/
│       └── entity/
└── webapp/
    └── src/main/
        ├── java/mg/scolarite/config/
        ├── resources/META-INF/
        └── webapp/
            ├── Admission.jsp
            ├── css/
            │   └── admission.css
            └── WEB-INF/web.xml
```

## Page d’accueil des admissions

`Admission.jsp` présente les trois parcours disponibles :

- Préinscription : nouvelle demande d’admission
- Inscription : finalisation d’une préinscription
- Réinscription : renouvellement d’une inscription

Le fichier `WEB-INF/web.xml` désigne `Admission.jsp` comme page d’accueil du WAR. Lors du déploiement, l’application est donc disponible à la racine du contexte, par exemple :

```text
http://localhost:8080/scolarite/
```

## Convention des packages métier

Chaque module peut suivre une organisation BCE courte :

- `boundary` : ressources JAX-RS et DTO ; traduction des requêtes et réponses
- `control` : logique métier et EJB `@Stateless`
- `entity` : entités JPA propres au module

Le package `boundary.dto` reste facultatif : il ne doit contenir que les objets de transport utilisés par les API.

## Organisation Git

- `main` : branche stable et protégée
- `develop` : branche d'intégration protégée
- `feature/<module>-<description>` : nouvelle fonctionnalité
- `hotfix/<description>` : correction urgente

Exemples :

```text
feature/preinscription-formulaire
feature/inscription-paiement
feature/reinscription-controle
feature/common-entites
feature/webapp-assemblage
```

Ne jamais committer directement sur `main` ou `develop`. Toute modification passe par une branche puis une pull request.

## Compilation

Depuis la racine du dépôt :

```bash
mvn validate
mvn compile
mvn package
```

Pour compiler uniquement un module :

```bash
mvn -pl preinscription -am compile
mvn -pl inscription -am compile
mvn -pl reinscription -am compile
mvn -pl webapp -am package
```

Voir [`CONTRIBUTING.md`](./CONTRIBUTING.md) pour les règles détaillées de travail en équipe.
