# CONTEXTE : validation des dossiers de réinscription

_Dernière mise à jour : 13/12/2026_

## Périmètre
Feno s'occupe **uniquement de la validation des dossiers** (étudiants passants ou redoublants) dans le projet d'équipe :
- Dépôt : https://github.com/L2MIT-MISA/FullcriptionRange3
- Branche de Feno : `feature/reinscription` (je n'ai qu'un accès en lecture : je livre des fichiers, Feno les commit)
- Règles d'équipe : `CONTRIBUTING.md` (modules séparés, fichiers partagés modifiés par PR dédiée relue par une autre personne), `docs/CONTRAT.md`, `README.md`

## Environnement (réponse à la question de compatibilité)
| | Projet (pom, README, CI) | Machine de Feno |
|---|---|---|
| Java | 17 (`maven.compiler.release=17`, CI Temurin 17) | 26 |
| Tomcat | 10.1 (README : « 10.0 et 9 ne sont pas compatibles ») | 11 |
| API | `jakarta.servlet` 6.0, JSP 3.1, JSTL 3.0 (déjà dans le pom, embarquée dans le WAR) | |
| Build | Maven 3.9, `mvn -B -ntp -f webapp/pom.xml package` (compile **et** exécute les tests) | |

- Source : page de migration Tomcat 11 : Tomcat 11 = Java 17 minimum, Servlet 6.1, JSP 4.0, EL 6.0 ; tout ce qui était déprécié en JSP 3.1 et EL 5.0 est supprimé ; `getParameter` peut lever une exception si l'analyse échoue ; une conversion octets→caractères en échec lève une exception.
- Même espace de noms `jakarta.*` : pas de rupture javax/jakarta (elle date de Tomcat 9 → 10).
- `release 17` plafonne l'API et le bytecode à Java 17 même avec un JDK 26 : le code reste valide pour Java 17.
- Risque réel : un comportement différent à l'exécution (Tomcat 11 plus strict), invisible à la compilation. Non vérifié : le comportement de Java 26 avec Tess4J (JNA natif) et avec les plugins Maven du pom.
- **Décision recommandée** : tests finaux sur Tomcat 10.1 + Java 17 (par exemple l'image Docker `tomcat:10.1-jdk17`). La CI vérifie déjà Java 17.
- Limite de mon côté : Maven Central inaccessible depuis mon environnement, je n'ai donc pas pu compiler le projet. Mes constats viennent de la lecture du code.

## Constats sur le dépôt (lus dans la branche feature/reinscription)
### Numéro d'inscription : réponse de Feno (13/12) = attribué côté inscription, à valider avec cette équipe
- `ConfirmationService.enregistrer(matricule, numeroInscription, niveau)` est documenté « **appelé à la fin de la validation du dossier** », « avec le numéro fourni par l'étape de validation du dossier », « ce service ne choisit ni numéro ni niveau ». Le commentaire de `reinscription` dans `schema.sql` dit aussi : « Le numéro d'inscription est attribué par l'étape de validation du dossier ». `ConfirmationServlet` est en lecture seule.
- Feno a dit : « la page ou le servlet suivant donne le nouveau numéro, je valide juste ».
- Le code écrit par l'équipe dit donc l'inverse : c'est la validation qui calcule numéro et niveau puis appelle `enregistrer`.
- **`UAO0001` n'est pas le matricule** : `ConfirmationService` impose `UAO` + compteur (4 chiffres minimum) + `-` + année + niveau, « même format que les autres phases ». Dans `develop`, `inscription_officiel.sql` génère `'UAO' || LPAD(id, 4, '0') || '-2027L1'` à partir de l'identifiant d'inscription. Mon hypothèse précédente (matricule dans le numéro) est donc **abandonnée**. Source du compteur pour une réinscription : inconnue.
- **Réponse de Feno** : le numéro est attribué côté inscription (à valider avec eux) ; sur sa branche, la validation n'utilise que le matricule. Conséquence : le commentaire de `ConfirmationService` (« appelé à la fin de la validation du dossier ») ne décrit plus le flux voulu ; l'équipe inscription doit être prévenue que la validation transmet seulement le matricule (et le parcours choisi).

### Problèmes qui empêcheraient l'exécution
1. `Validation.java` : aucune ligne `package` (classe dans le package par défaut), classe vide, imports inutilisés. Mappée sur `/validation-dossier`, alors que le contrat et les autres servlets utilisent le préfixe `/reinscription` (`/reinscription/confirmation`, `/reinscription/informations`).
2. `getDocument.jsp` : `action="/validation-dossier"` sans chemin de contexte (l'application est déployée sous `/scolarite/`, la requête partirait vers une autre application : erreur 404). Les liens CSS et JS sont en chemins relatifs `../` : fragiles selon l'URL d'arrivée.
3. `getDocument.jsp` lit `sessionScope.etudiant` et `.getMention()`. La session ne contient en réalité que `matricule` (texte, posé par `ReinscriptionServlet`), jamais un `Etudiant`. `getMention()` n'existe pas : erreur EL dès qu'un `Etudiant` serait présent. Mes valeurs de secours de test (TEST-0001, MIT) ont disparu de la version du dépôt.
4. `EtudiantDao` sélectionne `num_tel`, la colonne s'appelle `num_telephone` : erreur SQL au premier appel.
5. `reference_bancaire.code` est en `VARCHAR(8)` dans la branche (le champ de la JSP accepte 40 caractères) : le format réel semble donc être de 8 caractères maximum. `etudiant_id` est en `INT` alors que `etudiant.id` est `BIGINT` (accepté par PostgreSQL, incohérent).

### Règles d'équipe concernées
- `schema.sql` est un fichier **partagé** : l'ajout de `reference_bancaire` a été fait directement dans la branche. `CONTRIBUTING.md` demande une PR séparée, relue par une autre personne. Même règle pour ma migration (`etudiant.mention`, `reinscription.formation_id`), pour `pom.xml` (nouvelle dépendance éventuelle), pour `docs/CONTRAT.md` (URL).
- Une phase n'importe jamais une classe d'une autre phase : le `OcrService` existant est dans `preinscription` (images seulement, pas de PDF, chemin Tesseract codé en dur `/usr/share/tesseract-ocr/5/tessdata`). Pour la réinscription, il doit être déplacé dans `commun` (PR dédiée) ou ne pas être réutilisé.
- `UploadServlet` (préinscription) accepte 10 Mo : notre limite est de 5 Mo.
- `docs/CONTRAT.md` renvoie vers `reinscription.md`, qui n'existe ni dans la branche ni dans `develop`.

### Autres observations
- `ReinscriptionService` : `ANNEE_RESULTAT` et `ANNEE_REINSCRIPTION` valent toutes deux « 2025-2026 » (à confirmer : résultat et réinscription pour la même année ?). L'année est écrite en dur.
- `sql/donnees_test.sql` du dépôt (matricules `TEST2026A01` à `A10`, sans CIN, sans mention, sans historique de réinscription) ne couvre pas notre cas : mes données (`donnees_test_reinscription.sql`) doivent être alignées dessus.
- **Le niveau actuel n'est stocké nulle part** dans les données de test : mon calcul « dernière réinscription + décision » ne fonctionne que si une ligne `reinscription` ou `inscription` passée existe. Où vit le niveau actuel de l'étudiant ? (voir questions)
- Tess4J est déjà dans le pom (il embarque probablement PDFBox : à vérifier avec `mvn dependency:tree`). Tesseract est installé dans mon environnement de test.
- `ConnexionBD.getConnexion()` (package `mg.scolarite.commun.util`) ouvre une connexion par appel : une transaction qui doit couvrir plusieurs écritures exige de réutiliser **la même** connexion, ce que les DAO actuels (une connexion par méthode) ne permettent pas sans ajout.
- `ReinscriptionServlet` renouvelle l'identifiant de session et pose `matricule` ; la suite `/reinscription/informations` n'existe pas encore.

## Décisions confirmées par Feno
- `Etudiant.decision` jamais modifiée (ADMIS / REDOUBLANT / EXCLU)
- Colonne `etudiant.mention` et colonne `reinscription.formation_id` à ajouter (migration à passer en PR partagée)
- Niveau visé = dernier niveau + décision : ADMIS → niveau suivant, REDOUBLANT → même niveau (**à reconfirmer** : l'emplacement du niveau actuel est inconnu)
- Tesseract installable sur le serveur ; document illisible = rejet avec message
- Table `reference_bancaire` limitée à code, utilisee, etudiant_id
- Code livré **partie par partie**, jamais en un bloc
- Servlet : `ValidationDossierServlet`, URL `/reinscription/validation` (validé ; à inscrire dans `docs/CONTRAT.md` par PR dédiée)
- Résultat et réinscription portent sur la même année « 2025-2026 » (confirmé)
- Format de la référence bancaire : 8 caractères (`VARCHAR(8)`) ; CIN : 12 chiffres (confirmés)
- Le niveau actuel de l'étudiant n'est stocké nulle part pour l'instant (confirmé)
- Le numéro d'inscription n'est pas calculé par la validation (voir plus haut)

## Ma recommandation sur l'architecture (à valider)
- La session ne contient que le `matricule` : le servlet recharge l'`Etudiant` avec `EtudiantDao.search` (déjà écrit, à corriger) au lieu de s'appuyer sur un objet en session. Aucun besoin que `Etudiant` soit sérialisable.
- Nom : `ValidationDossierServlet` dans `mg.scolarite.reinscription.servlet`, URL `/reinscription/validation` (cohérente avec le préfixe existant).
- La logique métier va dans un `ValidationDossierService` (règle du dépôt : le servlet lit la requête, le service applique les règles, le DAO parle à la base). Un servlet ne contient pas les règles.
- Écritures finales (référence consommée + réinscription) dans **une seule transaction** sur une seule connexion, pour éviter une référence « brûlée » sans réinscription.

## Plan par parties (une seule à la fois)
- **Partie 1 (LIVRÉE le 13/12)** : `ValidationDossierServlet` (GET : contrôles puis formulaire ; refus = message en session + redirection vers `/reinscription`), `ValidationDossierService` (session expirée, décision du jury, déjà réinscrit, étudiant rechargé), correction de `EtudiantDao` (`num_telephone`), lecture unique du message dans `ReinscriptionServlet`, 7 tests unitaires. Ancien `Validation.java` supprimé.
- **Partie 2** : réception multipart (limites, champs présents), parcours valide pour la mention
- **Partie 3** : type réel par les premiers octets, lisibilité PDF et image, bornes
- **Partie 4** : référence bancaire (lecture seule), lecture du document (texte PDF, OCR), comparaison avec la base
- **Partie 5** : archivage, transaction finale, appel à `ConfirmationService.enregistrer` si l'équipe confirme que la validation le fait, redirection
- **Partie 6** : adaptation de la JSP et du JS (parcours issus de la table `formation`, chemin de contexte, longueur du code), tests

## Exercice de l'étape de type réel (corrigé)
- Fichier X (`photo.png` annoncé image/png, octets `4D 5A` = « MZ », signature d'un exécutable Windows) : refusé, car ni PNG, ni JPEG.
- Fichier Y (`scan.pdf`, octets `25 50 44 46 2D` = « %PDF- ») : **la signature est valide** pour un PDF. Il passe l'étape du type pour le champ pièce d'identité (refusé pour la photo, où le PDF n'est pas autorisé). C'est l'étape de lisibilité qui décide s'il est accepté.

## Données de test à prévoir
Voir `donnees_test_reinscription.sql` : à réécrire pour utiliser les matricules `TEST2026A01…A10` du dépôt (au lieu de `UAO9xxx`) et pour ajouter CIN, mention et historique. Ordre des scripts : `schema.sql` → `reference_bancaire` (déjà dans la branche) → migration → données de test.
À prévoir aussi : documents de test (PDF avec texte, scan, PDF sans la CIN, `.exe` renommé `.pdf`, fichier de plus de 5 Mo, PDF protégé, photo PNG) et un moyen de poser un `matricule` en session sans passer par le formulaire.

## Ordre des contrôles du servlet (inchangé sur le fond)
Lecture seule d'abord, moins coûteux d'abord, écritures en dernier ; arrêt à la première erreur ; messages fixes (jamais de texte saisi par l'utilisateur).
Étudiant (session) → non exclu → pas déjà réinscrit → niveau visé calculable → champs présents et taille ≤ 5 Mo → parcours valide (formation active, de la mention et du niveau visé) → type réel par les premiers octets → lisibilité (PDF non chiffré de 1 à 5 pages ; image : dimensions lues **avant** décodage) → référence (existe, libre ou déjà liée au même étudiant) → lecture du document → comparaison avec la base → archivage → transaction → redirection.

## Questions en attente
1. **Niveau actuel absent** : la partie 2 filtre les parcours par mention et formation active seulement. Recommandation : ajouter `etudiant.niveau` (niveau auquel s'applique la décision) dans la même PR partagée que `mention`, pour contrôler ADMIS → niveau suivant et REDOUBLANT → même niveau.
2. **Erreurs corrigeables** (mauvaise référence, photo illisible) : retour au formulaire avec le message, ou retour à la page de début comme pour les erreurs bloquantes ? Recommandation : formulaire pour les erreurs corrigeables, début pour les erreurs bloquantes (session expirée, refusé par le jury, déjà réinscrit). À décider avant la partie 2.
3. **Deux sources de décision** : `etudiant.decision` et `resultat_annuel.decision`. La validation utilise `resultat_annuel` (comme l'étape du matricule). Confirmer.
4. Si la phase inscription crée aussi une ligne `reinscription` pour 2025-2026, la validation refusera ces étudiants comme « déjà réinscrits » : à vérifier avec eux.
5. Prévenir l'équipe inscription : la validation transmet le matricule (et le parcours), sans numéro.
6. **PR partagée** à ouvrir (par Feno ou le chef de projet) : `schema.sql` (`reference_bancaire` déjà ajoutée dans la branche, `mention`, `niveau`, `formation_id`), `docs/CONTRAT.md` (URL), éventuellement `pom.xml`.
7. Partie 6 : la JSP lit encore `sessionScope.etudiant` et `getMention()` ; elle devra lire l'attribut de requête `etudiant`, utiliser le chemin de contexte (action du formulaire, CSS, JS), limiter la référence à 8 caractères et ne plus afficher `erreurDossier` (les refus passent par la page de début).

## Vérifications faites sur la partie 1
- Compilation en release 17 avec l'API Servlet 6.0 officielle (sources de Tomcat 10.1.x) : 14 classes, 0 erreur.
- 14 tests (7 nouveaux + 7 de `ConfirmationServiceTest`) exécutés avec un exécuteur minimal : JUnit 5 n'est pas disponible hors ligne. À confirmer par `mvn package` ou la CI.
- 15 vérifications du comportement des servlets avec de fausses requêtes (redirection, message lu une seule fois, étudiant transmis, aucun détail technique affiché).
- Requête SQL de `EtudiantDao` testée sur PostgreSQL 16 avec `schema.sql` et `donnees_test.sql` du dépôt (avant correction : colonne inexistante ; après : ligne renvoyée).
- **Non vérifié** : exécution réelle sous Tomcat 10.1 (JSP comprise), Maven, JUnit réel.

## Limites assumées
La vérification prouve la **cohérence** du document avec la base (il contient bien la CIN de l'étudiant), pas son **authenticité** : un faux soigné ou le cachet de légalisation ne sont pas détectables automatiquement.
