# Administration

Ce document explique **comment fonctionne l'administrateur** : à quoi il sert, comment on crée son compte, comment il se connecte, et ce qu'il peut faire. Il est écrit pour être compris même sans être expert : chaque mot technique est expliqué simplement.

---

## 0. Les mots compliqués, expliqués simplement

Avant tout, quelques mots que tu vas voir partout :

| Mot | Ce que ça veut dire, simplement |
|---|---|
| **Base de données** | Un grand classeur rangé dans l'ordinateur, avec des tableaux (les **tables**). |
| **Table** | Un tableau à colonnes (ex. la table `administrateur`). Chaque **ligne** = un enregistrement (ex. un admin). |
| **Hash (empreinte)** | Le mot de passe n'est **jamais** rangé en clair. On range une « empreinte » (une suite de lettres/chiffres) calculée à partir du mot de passe. On ne peut pas remonter au mot de passe à partir de l'empreinte. |
| **PBKDF2** | La recette utilisée pour calculer cette empreinte. On ajoute du « sel » (des données au hasard) pour que deux mots de passe identiques donnent deux empreintes différentes. |
| **Session** | Un **badge temporaire** donné à l'admin quand il se connecte. Tant qu'il a le badge, il reste connecté. Se déconnecter = rendre le badge. |
| **Servlet** | Un petit programme Java côté serveur qui réagit à une action (ex. cliquer « Se connecter »). |
| **Filtre (filter)** | Un **portier** devant les pages admin : il vérifie que tu as bien le badge avant de te laisser entrer. |
| **JSP** | Une page web (HTML) fabriquée par le serveur, qui peut afficher des données. |

---

## 1. À quoi sert un administrateur ?

Il existe **deux sortes de comptes**, qui ne font pas la même chose :

| Type | Ce qu'il peut faire |
|---|---|
| **Super admin** | Gère **les comptes** : créer, désactiver, réinitialiser le mot de passe des admins. Peut aussi traiter les dossiers. |
| **Admin (normal)** | Gère **uniquement les dossiers de préinscription de sa mention** (valider / conseiller / rejeter). |

> Une **mention** = une grande spécialité (ex. « Informatique », « Biologie », « Médecine »).
> Un admin de la mention « Informatique » **ne voit et ne traite que** les dossiers d'Informatique.

**Ce que l'admin (normal) fait :**

- **Valider** un dossier : le candidat est accepté, il passe dans la « liste des validés » et reçoit un numéro de préinscription.
- **Conseiller vers une autre filière** : si le candidat n'est pas admis dans son choix, on lui propose d'autres mentions (enregistrées dans `conseil_formation`).
- **Rejeter** un dossier : le candidat n'est pas retenu.

**Ce qu'aucun admin ne fait :**

- Il **ne vérifie pas le paiement**. La vérification de la référence bancaire est **automatique** (le programme lit le fichier de rapprochement de la banque tout seul).
- Il ne crée pas de compte étudiant/candidat : il n'y a **pas de compte candidat** dans le projet. Seuls les admins ont un compte.

---

## 2. Comment un compte admin est créé ?

Il n'y a **pas d'inscription libre** (n'importe qui ne peut pas se créer un compte admin). Il y a deux façons :

### a) Le super admin initial (le tout premier)

Il est créé **une fois**, directement dans la base, par le fichier `sql/schema.sql` (la partie « seeds »). C'est le **super admin** de départ (`super_admin = TRUE`).

Le fichier livré dans le dépôt contient un hash **à remplacer** (`pbkdf2$REMPLACER$REMPLACER$REMPLACER`) : aucun mot de passe d'exemple n'est versionné. Avant d'exécuter le script, il faut donc générer l'empreinte et remplacer cette valeur :

```
java -cp <classes-compilées> mg.scolarite.commun.util.MotDePasse <motdepasse>
```

Tant que le hash n'est pas remplacé, la connexion est impossible (l'empreinte ne correspond à aucun mot de passe valide).

### b) Les admins suivants

Ils sont créés **par le super admin uniquement**, depuis la page **« Gestion des administrateurs »**. On remplit : identifiant, mot de passe, nom, mention (et éventuellement la case « super admin »). Le programme calcule l'empreinte et l'enregistre.

> **Désactiver** un admin au lieu de le supprimer : on met `actif = false`. Il existe toujours mais ne peut plus se connecter. C'est plus propre que supprimer (on garde l'historique).

### Les informations stockées (table `administrateur`)

| Colonne | Rôle |
|---|---|
| `id` | Numéro unique automatique. |
| `identifiant` | Le nom de connexion (unique). |
| `mot_de_passe_hash` | L'empreinte du mot de passe (jamais le mot de passe). |
| `nom` | Le nom affiché de l'admin. |
| `mention` | La mention dont il s'occupe. |
| `super_admin` | `true` = super admin (gère les comptes) ; `false` = admin normal. |
| `actif` | `true` = peut se connecter, `false` = bloqué. |
| `date_creation` | Quand le compte a été créé. |

---

## 3. Comment l'admin se connecte ?

Voici le chemin complet, étape par étape, **vu de l'utilisateur** :

1. L'admin ouvre la page de connexion : `webapp/admin/login.jsp`.
2. Il tape son **identifiant** et son **mot de passe**, puis clique sur « Se connecter ».
3. Le programme (la servlet `AdminLoginServlet`) :
   - cherche l'admin dans la base grâce à son identifiant ;
   - vérifie que son compte est **actif** ;
   - recalcule l'empreinte du mot de passe tapé et la **compare** à celle de la base.
4. Si tout est bon : le programme lui donne son **badge** (la session) et l'envoie sur son **tableau de bord** (`/admin/dashboard`).
5. S'il se trompe : un message « identifiant ou mot de passe incorrect » s'affiche, et il reste sur la page de connexion.

**En coulisses** :

```
login.jsp  ──(identifiant + mot de passe)──►  AdminLoginServlet
                                                   │
                                                   ▼
                                        AdministrateurDao.findByLogin(...)
                                                   │
                                                   ▼
                                        MotDePasse.verifier(...)   ──► ok ?
                                                   │
                                     ┌─────────────┴─────────────┐
                                  oui│                          │non
                                     ▼                          ▼
                        session "admin" + dashboard      message d'erreur
```

**Le portier (filtre `AdminAuthFilter`)** : toutes les pages `/admin/*` sont protégées. À chaque visite, le filtre vérifie la présence du **badge** (session `admin`). Pas de badge → retour à la page de connexion. Impossible donc d'ouvrir une page admin en tapant l'adresse directement.

**Se déconnecter** : `AdminLogoutServlet` **rend le badge** (on détruit la session). L'admin doit se reconnecter pour revenir.

---

## 4. Une fois connecté : que voit l'admin ?

Sur le **tableau de bord**, l'admin voit **uniquement sa mention** :

- les dossiers **en attente** de sa mention ;
- la possibilité de **valider**, **conseiller** ou **rejeter** chaque dossier ;
- la « liste des validés » de sa mention (`WHERE statut = 'VALIDE'`).

> Le filtrage par mention est **automatique** : un admin d'Informatique ne verra jamais un dossier de Médecine.
> Le **super admin** est celui qui gère les comptes ; il reste lui aussi rattaché à une mention pour le traitement des dossiers.

---

## 5. La sécurité, expliquée simplement

- **Le mot de passe n'est jamais stocké en clair.** On garde seulement une empreinte (hash PBKDF2 avec sel). Même quelqu'un qui lirait la base ne pourrait pas retrouver le mot de passe.
- **Compte `actif = false`** : l'admin ne peut plus entrer (comme une carte désactivée).
- **Session** : elle expire automatiquement après un moment d'inactivité (`session-timeout`), pour éviter qu'un badge reste valable indéfiniment.
- **Portier (filtre)** : aucune page admin accessible sans badge.
- **Cookie de session** : `http-only` (le javascript de la page ne peut pas le lire) et `SameSite=Lax` (le navigateur ne l'envoie pas sur une requête venant d'un autre site).
- **Filtre CSRF** (`AdminCsrfFilter`) : chaque formulaire POST vers `/admin/*` porte un jeton secret tiré au hasard, conservé dans la session du visiteur et comparé en temps constant. Sans le jeton, la requête est refusée (403). Une page malveillante ne peut donc pas faire agir un admin connecté à son insu.
- **(Conseillé)** Utiliser **HTTPS** : le mot de passe ne circule alors pas en clair sur le réseau, et le cookie de session est automatiquement marqué `Secure` par Tomcat.

---

## 6. Mode d'emploi — pas à pas

### Créer un nouvel admin

1. Se connecter avec le **super admin**.
2. Aller sur la page « Gestion des administrateurs ».
3. Remplir : **identifiant**, **mot de passe**, **nom**, **mention** (cocher « super admin » seulement si nécessaire).
4. Valider : le compte est créé, `actif = true`, le mot de passe est enregistré **haché**.

### Se connecter

1. Ouvrir `login.jsp`.
2. Saisir identifiant + mot de passe.
3. Cliquer « Se connecter ».
4. Arriver sur le tableau de bord de sa mention.

### Traiter un dossier

1. Ouvrir un dossier de sa mention.
2. Choisir :
   - **Valider** → statut `VALIDE` + numéro de préinscription généré ;
   - **Conseiller** → statut `CONSEILLE` + filières alternatives enregistrées dans `conseil_formation` ;
   - **Rejeter** → statut `REJETE`.

### Désactiver un admin

1. Se connecter avec le **super admin**.
2. Page « Gestion des administrateurs ».
3. Mettre `actif = false` pour la personne concernée.
4. Elle ne peut plus se connecter.

---

## 7. Où se trouve le code (pour les développeurs)

| Élément | Emplacement |
|---|---|
| Modèle | `commun/modele/Administrateur.java` |
| Accès base (DAO) | `commun/dao/AdministrateurDao.java` |
| Hachage / vérification | `commun/util/MotDePasse.java` |
| Connexion / déconnexion | `commun/servlet/AdminLoginServlet.java`, `AdminLogoutServlet.java` |
| Gestion des admins (super admin seulement) | `commun/servlet/AdminGestionServlet.java` |
| Portier | `commun/filtre/AdminAuthFilter.java` |
| Pages web | `webapp/admin/login.jsp`, `dashboard.jsp`, `admins.jsp` |

> ⚠️ **Fichiers partagés** : `commun/`, `sql/schema.sql`, `docs/CONTRAT.md`, `web.xml`, `pom.xml`. Toute modification passe par une **pull request dédiée**, relue par une personne de chaque phase (voir `CONTRIBUTING.md`).

---

## 8. Questions fréquentes

- **J'ai oublié mon mot de passe.** Il n'y a pas de « mot de passe oublié » pour le moment : le **super admin** le réinitialise depuis la page de gestion (nouveau mot de passe → nouvelle empreinte).
- **Je me connecte mais je ne vois aucun dossier.** Normalement tu ne vois que ta mention ; vérifie que ton champ `mention` correspond bien aux dossiers.
- **« Identifiant ou mot de passe incorrect ».** Vérifie la casse, et que ton compte n'est pas passé à `actif = false`.
- **On m'a dit que le paiement était « vérifié ».** C'est le programme qui le fait tout seul en lisant le fichier de rapprochement de la banque ; l'admin n'intervient pas.
