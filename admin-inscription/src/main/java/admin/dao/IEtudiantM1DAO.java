package admin.dao ;

import  admin.config.DatabaseConnection ;
import admin.model.Etudiant;


import java.sql.SQLException ;

import java.util.ArrayList ;
import java.util.List ;


public interface IEtudiantM1DAO
{
    List<Etudiant> getAllEtudiant() throws SQLException ;

    List<Etudiant> getAllEtudiantByMention(String mention) throws SQLException ;

    Etudiant rechercheParNom(String nom) throws SQLException ;

    void ajouterEtudiant(Etudiant etudiant) throws SQLException ;

    boolean modifierEtudiant(Etudiant etudiant) throws SQLException ;

    boolean supprimerEtudiant(Etudiant etudiant) throws SQLException ;

    List<Etudiant> getAllEtudiantByParcours(String mention , String parcours) throws SQLException ;



}