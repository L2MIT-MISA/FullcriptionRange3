# Comment contribuer sans provoquer de conflit

Cycle a suivre pour chaque tache, du debut a la fin.

## Etape 1 - Se mettre a jour

```bash
git checkout develop
git pull origin develop
```

## Etape 2 - Creer sa branche

```bash
git checkout -b feature/<module>-<courte-description>
```

Le nom du module en prefixe (`preinscription`, `inscription`,
`reinscription`, `common`, `webapp`) indique tout de suite, sans ouvrir la
branche, quel dossier elle va toucher.

## Etape 3 - Travailler dans son module uniquement

- On ne modifie que les fichiers de son module (`preinscription/`,
  `inscription/` ou `reinscription/`).
- Si une classe de `common/` manque (une entite, un enum), on ne l'ajoute
  pas soi-meme en douce : on le signale au/a la chef de projet ou on ouvre
  une pull request *separee*, uniquement sur ce fichier, avec un message
  clair - pour que la relecture reste simple et rapide.

## Etape 4 - Commits reguliers et petits

```bash
git add <fichiers precis, pas "git add .">
git commit -m "feat(preinscription): ajout du formulaire en ligne"
```

Prefixes de commit a utiliser :

| Prefixe | Usage |
|---|---|
| `feat` | nouvelle fonctionnalite |
| `fix` | correction de bug |
| `refactor` | reecriture sans changement de comportement |
| `chore` | configuration, dependances, pom.xml |
| `docs` | documentation |

## Etape 5 - Se resynchroniser avant de pousser

```bash
git fetch origin
git rebase origin/develop
```

(ou `git merge origin/develop` si l'equipe prefere eviter le rebase -
choisir une seule methode pour tout le monde et s'y tenir).

## Etape 6 - Pousser et ouvrir la pull request

```bash
git push origin feature/<module>-<courte-description>
```

Puis ouvrir une pull request **vers `develop`** (jamais vers `main`
directement), avec :

- un titre clair (`feat(inscription): confirmation et paiement`)
- la liste des fichiers/packages touches
- une case a cocher : "touche uniquement a mon module" oui/non

## Etape 7 - Revue

- Une PR qui ne touche qu'a un module metier (`preinscription`,
  `inscription`, `reinscription`) : une relecture rapide suffit.
- Une PR qui touche `common/` ou `webapp/` : relecture obligatoire par une
  autre personne que l'auteur avant fusion.

## Etape 8 - Fusion

- Fusion dans `develop` uniquement (via la pull request, jamais en local).
- Supprimer la branche `feature/...` une fois fusionnee.
- `main` n'est mise a jour qu'au moment d'un rendu, par une pull request
  `develop -> main` dediee.

---

## En cas de conflit malgre tout

1. Ne jamais resoudre un conflit sur un fichier de `common/` seul : appeler
   l'autre personne concernee.
2. Pour un conflit dans son propre module (rare, si deux personnes y ont
   touche en meme temps), se coordonner avant de choisir quelle version
   garder - ne jamais ecraser le travail de l'autre sans lui demander.
3. Si le conflit est uniquement du a des fins de ligne (CRLF/LF), verifier
   que `.gitattributes` est bien applique (`git add --renormalize .`).
