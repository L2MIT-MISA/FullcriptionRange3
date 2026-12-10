package mg.scolarite.inscription.admin.service;

import java.sql.SQLException;
import java.util.List;

import mg.scolarite.inscription.admin.dao.IEtudiantL1DAO;
import mg.scolarite.inscription.admin.modele.Etudiant;

public class InscritL1Service implements ServiceInscrit
{
    
    private final IEtudiantL1DAO dao;

    
    public InscritL1Service(IEtudiantL1DAO dao)
    {
        this.dao = dao;
    }

    
    public List<Etudiant> getAllInscrits() throws InscritException
    {
        try
        {
            return dao.getAllEtudiant();
        }
        catch (SQLException e)
        {
            
            throw new InscritException("Erreur lors de la récupération des étudiants L1.", e);
        }
    }

    
    public List<Etudiant> getInscritByMention(String mention) throws InscritException
    {
        try
        {
            return dao.getAllEtudiantByMention(mention);
        }
        catch (SQLException e)
        {
            throw new InscritException("Erreur lors du filtrage par mention.", e);
        }
    }

    
    public List<Etudiant> getInscritByParcours(String mention, String parcours) throws InscritException
    {
        try
        {
            return dao.getAllEtudiantByParcours(mention, parcours);
        }
        catch (SQLException e)
        {
            throw new InscritException("Erreur lors du filtrage par parcours.", e);
        }
    }

    
    public Etudiant getInscritById(int id) throws InscritException
    {
        try
        {
            return dao.getEtudiantById(id);
        }
        catch (SQLException e)
        {
            throw new InscritException("Erreur lors de la lecture de l'étudiant.", e);
        }
    }

    
    public List<String> getMentions() throws InscritException
    {
        try
        {
            return dao.getMentions();
        }
        catch (SQLException e)
        {
            throw new InscritException("Erreur lors de la lecture des mentions.", e);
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
            dao.ajouterEtudiant(etudiant);
        }
        catch (SQLException e)
        {
            
            throw new InscritException("Erreur lors de l'ajout de l'étudiant L1 : " + e.getMessage(), e);
        }
    }

    
    public boolean supprimerInscrit(int id) throws InscritException
    {
        try
        {
            return dao.supprimerEtudiant(id);
        }
        catch (SQLException e)
        {
            throw new InscritException("Erreur lors de la suppression de l'étudiant.", e);
        }
    }
}
