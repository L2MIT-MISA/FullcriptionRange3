# Utilisation des services d'inscription

## 1. Acceder aux services

Pour pouvoir acceder  la base de donnes, utilise **ProviderService**. C'est le point d'entre pour recuperer les services necessaires.

- `InscritL1Service` : permet de recuperer le service pour les étudiants en L1 seulement.
- `InscritM1Service` : permet de recuperer le service pour les étudiants en M1 seulement.

Pour récupérer les services :

```java


InscritL1Service l1Service = ProviderService.getInscritL1Service();
InscritM1Service m1Service = ProviderService.getInscritM1Service();
```

## 2. Les méthodes disponibles actuellement

| Méthode | Type de retour | Rôle |
|---|---|---|
| `getAllInscrits()` | `List<Etudiant>` | Retourne tous les etudiants sans distinction. |
| `getInscritByMention(String mention)` | `List<Etudiant>` | Retourne tous les etudiants selon la mention. |
| `ajouterInscrit(Etudiant etudiant)` | `void` | Ajoute un étudiant dans la base de données. |

### Méthode unique pour M1

| Méethode | Type de retour | Role |
|---|---|---|
| `getInscritByParcours(String mention, String parcours)` | `List<Etudiant>` | Retourne tous les etudiants selon le parcours et la mention. |

## 3. Exemple d'utilisation

```java
import java.util.List;

import admin.model.Etudiant;
import admin.service.InscritL1Service;
import admin.service.InscritM1Service;
import admin.service.ProviderService;



InscritL1Service l1Service = ProviderService.getInscritL1Service();
InscritM1Service m1Service = ProviderService.getInscritM1Service();

// Recuperation de tous les étudiants L1
try 
{
    List<Etudiant> liste_1 = l1Service.getAllInscrits();
}
catch (InscritException e) 
{
    e.printStackTrace();
}

// Recuperation des étudiants M1 selon la mention et le parcours
try 
{
    List<Etudiant> liste_2 =
        m1Service.getInscritByParcours("Informatique", "Developpement");
}
catch (InscritException e) 
{
    e.printStackTrace();
}
```

