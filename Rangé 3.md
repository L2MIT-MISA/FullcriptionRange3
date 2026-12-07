# **Compte rendu de réunion**

**Date : 4 décembre 2026**

**Projet 3 : Préinscription – Inscription – Réinscription universitaire**

# **1\. Architecture Préinscription**

| Données | Résultat du baccalauréat, pour vérification Dossiers à entrer *(à revoir)* |
| :---- | :---- |

## **Flux**

| Sélection de données avec validation des dossiers | → | Admission manuelle ou automatique | → | Liste des validés alerte pour les validés \+ proposition d'autres mentions en cas de non-admission | → | Inscription |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: |

* Sélection de données, avec validation des dossiers.

* Une fois admis (validation manuelle ou automatique), le candidat passe sur la liste des validés à l'inscription.

* Alerte envoyée aux candidats validés.

* En cas de non-admission : proposition d'autres mentions.

# **2\. Architecture Inscription**

| Données | Quittance bancaire Données à entrer *(à revoir)* |
| :---- | :---- |
| **Output** | Identification d'inscription, sous n'importe quelle forme (carte, etc.) |

# **3\. Architecture Réinscription**

| Données | Résultat de l'ancienne année universitaire Numéro d’Incription de L’ancienne Année Universitaire Quittance bancaire Résultat d'examen Données à entrer *(à revoir)* |
| :---- | :---- |
| **Output** | Numéro d'inscription, sous n'importe quelle forme |

# **4\. Points à revoir**

* Préinscription : dossiers à entrer.

* Inscription : données à entrer.

* Réinscription : données à entrer.

# **Selon Claude et les 3 vidéos,**  **Architecture du système de Préinscription – Inscription – Réinscription**

# **1\. Vue d'ensemble du flux**

| Étape | Phase | Acteur principal | Résultat principal | Vidéo |
| :---- | :---- | :---- | :---- | :---- |
| 1 | Préinscription (en ligne) | Candidat / nouveau bachelier | Fiche de préinscription \+ numéro unique | Video 1 |
| 2 | Inscription (validation et paiement) | Étudiant, scolarité, caisse | Matricule, carte d'étudiant, certificat de scolarité | Video 2 |
| 3 | Réinscription (années suivantes) | Étudiant déjà inscrit, scolarité | Statut réinscrit, certificat de scolarité de l'année | Video 3 |

Enchaînement : Préinscription → (dossier accepté) → Inscription → (année validée par le jury) → Réinscription → inscription de l'année suivante, avec reprise du cycle de réinscription chaque année.

# **2\. Phase 1 – Préinscription (selon vidéo V1)**

À valider selon la vidéo V1 de Préinscription : étapes affichées, champs du formulaire, pièces demandées, document final délivré.

| Objectif | Enregistrer en ligne la demande d'un candidat avant tout dépôt physique de dossier. |
| :---- | :---- |
| **Acteurs** | Candidat (nouveau bachelier ou transfert) Service de scolarité (contrôle) |
| **Données à traiter** | Identité : nom, prénoms, date et lieu de naissance, sexe, nationalité Contact : adresse, téléphone, e-mail N° de CIN ou de l'acte de naissance Baccalauréat : série, année, mention, matricule, centre d'examen Choix académique : établissement, mention, parcours, niveau Parents ou tuteur : nom, profession, contact |
| **Input (saisie du candidat)** | Création du compte (e-mail, mot de passe) Remplissage du formulaire en ligne par rubriques (état civil, adresse, cursus, contact) Choix de la formation Envoi des pièces numérisées Paiement des frais de préinscription si applicable |
| **Dossiers à fournir** | Copie du diplôme ou attestation du baccalauréat Relevé de notes du baccalauréat Copie de l'acte de naissance Copie de la CIN Photo d'identité Formulaire de préinscription dûment rempli et signé Quittance de paiement des frais, si exigée |
| **Traitement** | Contrôle de complétude des champs et des pièces Vérification de la compatibilité série du bac / mention choisie Génération du numéro de préinscription Application des critères ou du concours pour les filières sélectives |
| **Output** | Fiche de préinscription (PDF) avec numéro unique Notification (e-mail ou SMS) Statut du dossier : en attente, accepté, à compléter, rejeté Convocation ou date de dépôt du dossier |

# **3\. Phase 2 – Inscription (selon vidéo V2)**

À valider selon la vidéo V2 Inscription : mode de paiement montré, pièces originales ou numérisées, documents délivrés à la fin.

| Objectif | Transformer un candidat accepté en étudiant officiellement inscrit. |
| :---- | :---- |
| **Acteurs** | Étudiant Agent de scolarité Caisse ou banque, ou paiement mobile (MVola, Orange Money, Airtel Money) |
| **Données à traiter** | Numéro de préinscription Données de la préinscription (reprises sans ressaisie) Données de paiement : montant, mode, référence de quittance, date Affectation : niveau, mention, groupe Matricule étudiant |
| **Input** | Connexion au compte avec le numéro de préinscription Confirmation ou correction des informations Paiement des droits d'inscription Dépôt ou envoi des pièces complémentaires |
| **Dossiers à fournir** | Fiche de préinscription imprimée Originaux ou copies certifiées du bac, de l'acte de naissance et de la CIN Quittance des droits d'inscription Certificat médical Photos d'identité (format carte) Fiche de renseignements signée |
| **Traitement** | Vérification des pièces et du paiement Attribution du matricule Affectation à la formation, au niveau et au groupe Changement de statut : préinscrit → inscrit |
| **Output** | Carte d'étudiant Certificat de scolarité Reçu d'inscription Accès au compte étudiant Liste des inscrits par mention et niveau |

# **4\. Phase 3 – Réinscription (selon vidéo V3)**

À valider selon la vidéo V3 Réinscritpion : conditions de passage, pièces à renvoyer, paiement, document obtenu.

| Objectif | Renouveler l'inscription d'un étudiant déjà inscrit pour l'année universitaire suivante. |
| :---- | :---- |
| **Acteurs** | Étudiant Scolarité Responsable de mention ou jury (décision de passage) Caisse |
| **Données à traiter** | Matricule étudiant Résultats de l'année précédente (admis, redoublant, exclu) Niveau actuel et niveau visé Choix de parcours ou d'options Paiement des droits de réinscription Données personnelles à mettre à jour (contact, adresse) |
| **Input** | Connexion avec le matricule Vérification et mise à jour des informations Choix du niveau ou du parcours Paiement des droits Envoi des pièces demandées |
| **Dossiers à fournir** | Quittance des droits de réinscription Ancienne carte d'étudiant Photo d'identité à jour si nécessaire Relevé de notes ou décision du jury (si non disponible dans le système) Fiche de réinscription signée |
| **Traitement** | Vérification de l'éligibilité (passage ou redoublement autorisé) Contrôle du paiement et de l'absence de dette Mise à jour du niveau et de l'année universitaire Changement de statut : étudiant → réinscrit |
| **Output** | Confirmation de réinscription Carte d'étudiant mise à jour Nouveau certificat de scolarité Liste des réinscrits par mention et niveau |

# **5\. Données communes et modules du système**

## **5.1 Entités principales**

| Entité | Contenu principal | Utilisée en |
| :---- | :---- | :---- |
| Candidat / Préinscription | N° de préinscription, statut, date | Préinscription |
| Étudiant | Matricule, identité, contacts | Inscription, Réinscription |
| Baccalauréat | Série, année, mention, matricule du bac | Préinscription |
| Formation | Établissement, mention, parcours, niveau | Toutes |
| Année universitaire | Libellé, dates d'ouverture | Toutes |
| Inscription | Étudiant, formation, année, type (inscription / réinscription), statut | Inscription, Réinscription |
| Paiement | Montant, mode, référence, date | Toutes |
| Document | Type, fichier, statut de vérification | Toutes |
| Résultat annuel | Décision du jury | Réinscription |
| Utilisateur / Rôle | Candidat, scolarité, caissier, administrateur | Toutes |

## **5.2 Modules**

* Portail candidat (préinscription en ligne)

* Gestion et vérification des dossiers

* Paiement et caisse

* Gestion des étudiants (matricule, carte)

* Réinscription liée aux résultats

* Édition des documents (fiche, carte, certificat)

* Statistiques et tableaux de bord

