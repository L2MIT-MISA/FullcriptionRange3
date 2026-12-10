package mg.scolarite.inscription.admin.service;

import java.util.List;

import mg.scolarite.inscription.admin.modele.Etudiant;

public interface ServiceInscrit
{
    
    List<Etudiant> getAllInscrits() throws InscritException;

    
    List<Etudiant> getInscritByMention(String mention) throws InscritException;

    
    List<Etudiant> getInscritByParcours(String mention, String parcours) throws InscritException;

    
    Etudiant getInscritById(int id) throws InscritException;

    
    List<String> getMentions() throws InscritException;

    
    void ajouterInscrit(Etudiant etudiant) throws InscritException;

    
    boolean supprimerInscrit(int id) throws InscritException;
}
