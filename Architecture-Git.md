# Architecture-Git — Squelette du dépôt « Inscription »

Ce document décrit **uniquement l'architecture** (dossiers + fichiers statiques et de
configuration) que l'équipe doit construire.

Les **fichiers de code Java (`.java`) et les pages JSP (`.jsp`) n'y figurent pas** : ils
seront poussés **progressivement** par les trois personnes (P1, P2, P3), chacun sur son
périmètre (voir §3). Le squelette Git ne contient donc que l'arborescence, les fichiers
statiques/config existants et des fichiers `.gitkeep` pour conserver les dossiers vides.

---

## 1. Arborescence cible

```
inscription/
├── .gitignore
├── pom.xml                              # build Maven (WAR)
├── README.md                            # documentation du projet
├── Partage.md                           # répartition du travail (3 personnes)
├── Architecture-Git.md                  # ce document
├── run.sh                               # compile, init BDD, déploie et démarre Tomcat
├── tomcat-setenv.sh.example             # modèle de variables d'environnement Tomcat
│
├── sql/
│   ├── 01_base_temporaire.sql           # base inscriptions_temp (tables source + temp)
│   ├── 02_base_officielle.sql           # base gestion_inscriptions (inscrits + pièces)
│   ├── 03_donnees_test.sql              # jeu de données de démonstration
│   └── 04_reference_bancaire.sql        # (à créer — P2) table temp de la section banque
│
├── tests/
│   └── .gitkeep                         # scénarios poussés progressivement
│
└── src/
    └── main/
        ├── java/
        │   └── mg/
        │       └── univ/
        │           └── inscription/
        │               ├── config/       # .gitkeep — constantes, règles, SQL, schéma
        │               ├── modele/       # .gitkeep — objets métier / transport
        │               ├── dao/          # .gitkeep — interfaces d'accès aux données
        │               │   └── jdbc/     # .gitkeep — implémentations JDBC
        │               ├── service/      # .gitkeep — règles métier
        │               ├── util/         # .gitkeep — validation, jetons CSRF
        │               └── web/          # .gitkeep — localisateur, flash
        │                   ├── listener/ # .gitkeep — initialisation au démarrage
        │                   ├── filtre/   # .gitkeep — encodage, auth, CSRF, en-têtes
        │                   └── servlet/  # .gitkeep — contrôleurs HTTP
        │
        └── webapp/
            ├── assets/
            │   └── inscription.css       # feuille de styles
            │
            └── WEB-INF/
                ├── web.xml               # filtres + encodage
                └── jsp/
                    ├── .gitkeep          # pages principales (poussées progressivement)
                    └── fragments/
                        ├── .gitkeep      # entête, bandeau, messages, barre-filières
                        └── onglets/
                            └── .gitkeep  # informations, paiement/banque, pièces, suivi
```

> Chaque dossier marqué `.gitkeep` est **vide au départ** (Git ne versionne pas les
> dossiers vides). Le `.gitkeep` sert uniquement à conserver la structure.

---

## 2. Fichiers statiques / configuration (présents dans le squelette)

| Fichier | Rôle |
|---------|------|
| `.gitignore` | ignore `target/`, `.env`, fichiers IDE |
| `pom.xml` | configuration Maven, packaging `war`, dépendances |
| `README.md` | description, prérequis, installation, routes |
| `Partage.md` | répartition du travail entre P1/P2/P3 |
| `Architecture-Git.md` | ce document (architecture cible) |
| `run.sh` | compilation, initialisation BDD, déploiement Tomcat |
| `tomcat-setenv.sh.example` | modèle des variables `INSC_*` pour Tomcat |
| `sql/01_base_temporaire.sql` | schéma des tables source + travail |
| `sql/02_base_officielle.sql` | schéma des tables officielles |
| `sql/03_donnees_test.sql` | données de test |
| `sql/04_reference_bancaire.sql` | *(à créer — P2)* table de la section banque |
| `src/main/webapp/assets/inscription.css` | styles de l'application |
| `src/main/webapp/WEB-INF/web.xml` | déclaration des filtres et de l'encodage |

---

## 3. Fichiers de code poussés progressivement

Les fichiers ci-dessous **ne sont pas dans le squelette initial**. Chaque personne les
ajoute au fur et à mesure, selon `Partage.md`.

### P1 — Connexion + affichage des résultats de préinscription

```
Java  : config/ConfigBd, Constantes, Messages
        util/Jetons
        web/Flash, Services, listener/InitialisationListener
        web/filtre/EncodageFiltre, AuthFiltre, CsrfFiltre, EnTetesSecuriteFiltre
        web/servlet/ConnexionServlet, DeconnexionServlet, EspaceServlet, Contexte
        service/FiliereService, FiliereServiceImpl
        dao/AdmisDao, dao/jdbc/AdmisDaoJdbc
        modele/Candidature, EntreeFiliere
JSP   : jsp/connexion.jsp, jsp/espace.jsp
        jsp/fragments/entete.jsp, bandeau.jsp, messages.jsp, barre-filieres.jsp
```

### P2 — Formulaires Informations personnelles + Banque

```
Java  : config/ReglesMetier, Sql, Schema
        util/Validateurs
        modele/Dossier, Champ, ChampVue
        dao/DossierDao, dao/jdbc/DossierDaoJdbc
        dao/CorrectionDao, dao/jdbc/CorrectionDaoJdbc
        dao/EspaceDao, dao/jdbc/EspaceDaoJdbc
        dao/jdbc/Connexions
        service/DossierService, DossierServiceImpl
        web/servlet/InformationsServlet
JSP   : jsp/fragments/onglets/informations.jsp, paiement.jsp
Banque: modele/ReferenceBancaire
        dao/ReferenceBancaireDao, dao/jdbc/ReferenceBancaireDaoJdbc
        service/ReferenceBancaireService, ReferenceBancaireServiceImpl
        web/servlet/ReferenceBancaireServlet
        jsp/fragments/onglets/reference-bancaire.jsp
```

### P3 — Suivi d'état + Formulaire pièces justificatives

```
Java  : modele/Etat, PieceDef, PieceVue, PieceContenu
        dao/PieceDao, dao/jdbc/PieceDaoJdbc
        dao/InscritDao, dao/jdbc/InscritDaoJdbc
        service/CompletudeService, CompletudeServiceImpl
        service/PieceService, PieceServiceImpl
        service/SoumissionService, SoumissionServiceImpl
        web/servlet/PiecesServlet, PieceFichierServlet, SoumissionServlet
JSP   : jsp/fragments/onglets/suivi.jsp, pieces.jsp
```

---

## 4. Prompt (à copier-coller)

```text
Tu es un assistant chargé de préparer le squelette Git d'un projet Java EE / Jakarta EE
nommé « inscription » (application web de suivi des dossiers d'inscription).

OBJECTIF
Créer UNIQUEMENT l'arborescence et les fichiers statiques/configuration du projet.
Ne créer AUCUN fichier de code Java (.java) et AUCUNE page JSP (.jsp) : ces fichiers
seront poussés progressivement plus tard par 3 personnes. Les dossiers destinés à
recevoir ces fichiers doivent exister et contenir un fichier .gitkeep.

ARBORESCENCE À CRÉER
inscription/
├── .gitignore
├── pom.xml
├── README.md
├── Partage.md
├── Architecture-Git.md
├── run.sh
├── tomcat-setenv.sh.example
├── sql/
│   ├── 01_base_temporaire.sql
│   ├── 02_base_officielle.sql
│   └── 03_donnees_test.sql
├── tests/.gitkeep
└── src/main/
    ├── java/mg/univ/inscription/
    │   ├── config/.gitkeep
    │   ├── modele/.gitkeep
    │   ├── dao/.gitkeep
    │   ├── dao/jdbc/.gitkeep
    │   ├── service/.gitkeep
    │   ├── util/.gitkeep
    │   ├── web/.gitkeep
    │   ├── web/listener/.gitkeep
    │   ├── web/filtre/.gitkeep
    │   └── web/servlet/.gitkeep
    └── webapp/
        ├── assets/inscription.css
        └── WEB-INF/
            ├── web.xml
            └── jsp/
                ├── .gitkeep
                └── fragments/
                    ├── .gitkeep
                    └── onglets/.gitkeep

RÈGLES
1. Crée tous les dossiers listés ci-dessus, y compris les dossiers vides.
2. Ajoute un fichier .gitkeep dans chaque dossier sans fichier réel (Java, JSP, tests).
3. Ne crée aucun fichier .java ni .jsp.
4. Fournis le contenu des fichiers statiques : .gitignore, pom.xml (WAR, Java 17,
   dépendances servlet/JSTL/PostgreSQL), README.md, Partage.md, Architecture-Git.md,
   run.sh, tomcat-setenv.sh.example, inscription.css, web.xml, et les scripts SQL.
5. Initialise un dépôt Git avec une branche `main` et crée les branches de travail
   `feat/p1`, `feat/p2`, `feat/p3`.
6. Fais un premier commit sur `main` : « chore: squelette du projet (architecture) ».

RÉPARTITION FUTURE (à documenter, pas à coder maintenant)
- P1 : connexion + affichage des résultats de préinscription (BDD source/préinscrits).
- P2 : formulaires Informations personnelles + section banque (BDD temp).
- P3 : suivi d'état + formulaire pièces justificatives (BDD officielle/inscrits).

SORTIE ATTENDUE
L'arborescence créée, la liste des fichiers statiques avec un court extrait, et les
commandes Git exécutées. Rappelle que les fichiers .java/.jsp seront ajoutés ensuite.
```
