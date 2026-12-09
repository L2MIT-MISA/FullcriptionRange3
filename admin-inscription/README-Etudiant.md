# Utilisation du modele Etudiant

##  Role du modèle

La classe `Etudiant` represente un étudiant inscrit dans la base de données.

Elle regroupe toutes les informations concernant un étudiant.

Ce même modèle est utilisé pour les étudiants L1 et M1.

## Creation d'un étudiant

Pour creer un etudiant, utilise le constructeur `Etudiant` en lui transmettant les informations necessaires.

```java
Etudiant etudiant = new Etudiant(
    id,
    numeroInscription,
    nom,
    prenom,
    dateNaissance,
    lieuNaissance,
    nationalite,
    sexe,
    niveau,
    mention,
    parcours,
    anneeUniv,
    adresse,
    cin,
    email,
    telephone,
    numeroBacc,
    anneeBacc,
    statutInscription,
    licence,
    anneeLicence
);
```

## Les attributs disponibles

| Attribut | Type | Rôle |
|---|---|---|
| `id` | `int` | Identifiant de l'etudiant dans la base de donnes. |
| `numeroInscription` | `String` | Numero d'inscription de l'étudiant. |
| `nom` | `String` | Nom de l'etudiant. |
| `prenom` | `String` | Prénom de l'etudiant. |
| `dateNaissance` | `LocalDate` | Date de naissance. |
| `lieuNaissance` | `String` | Lieu de naissance. |
| `nationalite` | `String` | Nationalite de l'étudiant. |
| `sexe` | `String` | Sexe de l'etudiant. |
| `niveau` | `String` | Niveau d'étude (L1 ou M1). |
| `mention` | `String` | Mention choisie. |
| `parcours` | `String` | Parcours choisi. |
| `anneeUniv` | `String` | Annee universitaire. |
| `adresse` | `String` | Adresse de l'etudiant. |
| `cin` | `String` | Numero de la carte d'identite nationale. |
| `email` | `String` | Adresse e-mail. |
| `telephone` | `String` | Numero de telephone. |
| `numeroBacc` | `String` | Numero du Baccalaureat. |
| `anneeBacc` | `Short` | Annee d'obtention du Baccalaureat. |
| `statutInscription` | `String` | Statut de l'inscription. |
| `licence` | `String` | Licence obtenue (pour M1). |
| `anneeLicence` | `Short` | Annee d'obtention de la Licence (pour M1). |



- **L1 et M1 :** le meme modele `Etudiant` est utilise pour les deux niveaux.
- **Licence et annéeLicence :** ces informations concernent uniquement les étudiants M1. Elles ne sont pas necessaires pour les L1.
- **anneeBacc et anneeLicence :** elles sont de type `Short`, car elles représentent des années numériques et peuvent être nulles lorsqu'elles ne sont pas renseignees.
- **dateNaissance :** utilise `LocalDate` pour representer une date sans information d'heure.

##  Attention lors de l'ajout dans la base

Les champs `id` et `numeroInscription` sont generes automatiquement par PostgreSQL.

Et pour les L1 , renseigne comme null les infos non utilisees
