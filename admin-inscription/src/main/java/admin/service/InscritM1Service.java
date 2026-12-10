package admin.service ;

import admin.dao.IEtudiantM1DAO ;
import admin.model.Etudiant ;

import java.sql.SQLException;
import java.util.ArrayList ;
import java.util.List ;

public class InscritM1Service
{
    private final IEtudiantM1DAO mDAO  ;
    

    public InscritM1Service(IEtudiantM1DAO mDAO)
    {
        this.mDAO = mDAO ;
    }



    public List<Etudiant> getAllInscrits()	throws InscritException
    {
        try
        {
            return mDAO.getAllEtudiant() ;
        }
        catch (SQLException e)
        {
            throw new InscritException("Erreur lors de la recuperation des etudiants : " + e.getMessage());
        }
    }

    public List<Etudiant> getInscritByMention(String mention)	throws InscritException
    {
        try
        {
            return mDAO.getAllEtudiantByMention(mention) ;
        }
        catch (SQLException e)
        {
            throw new InscritException("Erreur lors de la recuperation des etudiants par mention : " + e.getMessage());
        }
    }

    public List<Etudiant> getInscritByParcours(String mention, String parcours) throws InscritException
    {
        try
        {
            return mDAO.getAllEtudiantByParcours(mention, parcours) ;
        }
        catch (SQLException e)
        {
            throw new InscritException("Erreur lors de la recuperation des etudiants par mention et parcours : " + e.getMessage());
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
            mDAO.ajouterEtudiant(etudiant);
        }
        catch (SQLException e)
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
            return mDAO.modifierEtudiant(etudiant) ;
        }
        catch (SQLException e)
        {
            throw new InscritException("Modification echouer!") ;
        }

    }
}