package mg.scolarite.inscription.service;

import java.util.List;

import mg.scolarite.inscription.modele.Etudiant;

public interface ServiceInscrit
{
    List<Etudiant> getAllInscrits() throws InscritException;

    List<Etudiant> getInscritByMention(String mention) throws InscritException;

    List<Etudiant> getInscritByParcours(String mention, String parcours) throws InscritException;

    List<Etudiant> getInscritByParcours(String parcours) throws InscritException;

    List<Etudiant> getInscritByRecherche(String texte) throws InscritException;

    Etudiant getInscritById(int id) throws InscritException;

    List<String> getMentions() throws InscritException;

    void ajouterInscrit(Etudiant etudiant) throws InscritException;

    boolean supprimerInscrit(int id) throws InscritException;

    boolean modifierInscrit(Etudiant etudiant) throws InscritException;

    int compterDonneesFictives() throws InscritException;

    int supprimerDonneesFictives() throws InscritException;

    int chargerDonneesExemple() throws InscritException;
}
