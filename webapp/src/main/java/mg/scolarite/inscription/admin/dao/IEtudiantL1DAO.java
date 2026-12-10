package mg.scolarite.inscription.admin.dao;

import java.util.List;

import mg.scolarite.inscription.admin.modele.Etudiant;

public interface IEtudiantL1DAO
{
    
    List<Etudiant> getAllEtudiant() throws java.sql.SQLException;

    
    List<Etudiant> getAllEtudiantByMention(String mention) throws java.sql.SQLException;

    
    List<Etudiant> getAllEtudiantByParcours(String mention, String parcours) throws java.sql.SQLException;

    
    Etudiant getEtudiantById(int id) throws java.sql.SQLException;

    
    Etudiant rechercheParNom(String nom) throws java.sql.SQLException;

    
    List<String> getMentions() throws java.sql.SQLException;

    
    void ajouterEtudiant(Etudiant etudiant) throws java.sql.SQLException;

    
    boolean supprimerEtudiant(Etudiant etudiant) throws java.sql.SQLException;

    
    boolean supprimerEtudiant(int id) throws java.sql.SQLException;
}
