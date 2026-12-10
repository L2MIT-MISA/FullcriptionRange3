package admin.service ;

import admin.dao.IEtudiantL1DAO ;
import admin.model.Etudiant ;

import java.sql.SQLException;
import java.util.ArrayList ;
import java.util.List ;

public class InscritL1Service
{
    private final IEtudiantL1DAO lDAO  ;
    

    public InscritL1Service(IEtudiantL1DAO lDAO)
    {
        this.lDAO = lDAO ;
    }



    public List<Etudiant> getAllInscrits()	throws InscritException
    {
        try
        {
            return lDAO.getAllEtudiant() ;
        }
        catch (SQLException e)
        {
            throw new InscritException("Erreur lors de la récupération des étudiants : " + e.getMessage());
        }
    }

    public List<Etudiant> getInscritByMention(String mention)	throws InscritException
    {
        try
        {
            return lDAO.getAllEtudiantByMention(mention) ;
        }
        catch (SQLException e)
        {
            throw new InscritException("Erreur lors de la récupération des étudiants par mention : " + e.getMessage());
        }
    }

    public void ajouterInscrit(Etudiant etudiant) throws InscritException
    {
        if (etudiant == null) 
        {
            throw new IllegalArgumentException("L'étudiant ne peut pas être nul.");
        }

        try
        {
            lDAO.ajouterEtudiant(etudiant);
        }
        catch (SQLException e )
        {
            throw new InscritException("Erreur lors de l'ajout de l'étudiant : " + e.getMessage());
        }
        
    }

    public boolean modifierInscrit(Etudiant etudiant) throws InscritException
    {
        if(etudiant == null)
        {
            throw new IllegalArgumentException("L'étudiant ne peut pas être nul.");
        }

        try
        {
            return lDAO.modifierEtudiant(etudiant) ;
        }
        catch (SQLException e)
        {
            throw new InscritException("Modification echouer!") ;
        }

    }
}