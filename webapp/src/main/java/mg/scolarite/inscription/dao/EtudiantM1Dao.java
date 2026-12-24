package mg.scolarite.inscription.dao;

import java.sql.SQLException;
import java.util.List;

import mg.scolarite.inscription.modele.Etudiant;

public interface EtudiantM1Dao
{
    List<Etudiant> getAllEtudiant() throws SQLException;

    List<Etudiant> getAllEtudiantByMention(String mention) throws SQLException;

    List<Etudiant> getAllEtudiantByParcours(String mention, String parcours) throws SQLException;

    List<Etudiant> getAllEtudiantByParcours(String parcours) throws SQLException;

    List<Etudiant> getAllEtudiantByRecherche(String texte) throws SQLException;

    Etudiant getEtudiantById(int id) throws SQLException;

    Etudiant rechercheParNom(String nom) throws SQLException;

    List<String> getMentions() throws SQLException;

    void ajouterEtudiant(Etudiant etudiant) throws SQLException;

    boolean supprimerEtudiant(int id) throws SQLException;

    boolean modifierEtudiant(Etudiant etudiant) throws SQLException;

    int compterDonneesFictives() throws SQLException;

    int supprimerDonneesFictives() throws SQLException;
}
