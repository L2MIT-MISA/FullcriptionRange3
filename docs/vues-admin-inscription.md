# Espace administration — liste officielle des inscrits

## Présentation

Cette branche réunit :
- l'administration complète issue de `origin/admin` (comptes, liste des admis, paramètres, consultation des étudiants, filtres CSRF et authentification par la table `administrateur`) ;
- notre écran `/admin/inscrits` dédié à la **gestion opérationnelle de la liste officielle L1/M1**, conçu pour être plus complet et plus intuitif que le simple écran de consultation de `origin/admin`.

## Cohérence visuelle

Tout l'espace partage le **bleu et blanc d'origine** d'`Admission.jsp` (`css/admission.css` : `--bleu: #173c72`, `--bleu-clair: #eff5ff`) :
- `css/admin-inscrits.css` importe `admission.css` et définit les composants de nos vues (barre supérieure avec blason, cartes, tableaux, badges, boutons, stepper, fiche latérale) ;
- `css/admin.css` (écrans de `origin/admin`) utilise les mêmes variables ;
- `Admission.jsp` a un point d'entrée unique vers `/admin/login` ;
- la navigation est bidirectionnelle entre `/admin/inscrits` et les écrans de `origin/admin` (`/admin/liste-admis`, `/admin/etudiants`, `/admin/admins`, `/admin/parametres`).

## Fonctionnalités de `/admin/inscrits`

| Action | Description |
|---|---|
| Liste L1 / M1 | Onglets de niveau, badges de statut, répartition par mention et compteurs globaux. |
| Filtres | Recherche texte (nom, prénom, numéro d'inscription, numéro de bac), mention, parcours, tri (nom / numéro / année). |
| Consultation | Fiche détail complète (état civil, scolarité, contact) en section « Fiche récapitulative ». |
| Ajout / Modification | Formulaires structurés en fieldsets, validation serveur complète, numéro d'inscription immuable en modification. |
| Suppression | **Confirmation obligatoire** (`confirmer-suppression.jsp`) avant suppression définitive. |
| Export CSV | Exporte exactement les lignes filtrées (`action=exporter`). |
| Exemples | « Charger les exemples » (3 L1 + 2 M1, `FICTIF-*`) et « Réinitialiser les données fictives » avec confirmation et décompte. |

Toutes les actions POST vérifient le jeton CSRF de `AdminCsrfFilter` et les réponses utilisent le pattern redirect-after-POST.

## Configuration

1. Copier `webapp/src/main/resources/config.properties.example` vers `config.properties` et renseigner `db.url`, `db.utilisateur`, `db.motdepasse` (base `scolarite`).
2. Appliquer `sql/schema.sql`, `sql/inscription_source.sql`, `sql/inscription_temp.sql`, `sql/inscription_officiel.sql`, puis les jeux de test souhaités (`sql/inscription_donnees_test.sql`, `sql/donnees_test.sql`, `sql/donnees_fictives.sql`).
3. Le compte administrateur est dans la table `administrateur` (initial : `admin` / `admin1234`).

## Tests

```bash
mvn -B -ntp -f webapp/pom.xml clean package
```

Tests unitaires (37) : modèles, services (Mockito), PBKDF2 et CSRF, sans base de données. Pour le rendu navigateur : déployer `scolarite.war` sur Tomcat 10.1 et ouvrir `/admin/login`.
