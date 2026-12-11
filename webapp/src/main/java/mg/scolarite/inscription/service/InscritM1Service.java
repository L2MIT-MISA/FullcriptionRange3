package mg.scolarite.inscription.service;

import java.sql.SQLException;
import java.util.List;

import mg.scolarite.inscription.dao.EtudiantM1Dao;
import mg.scolarite.inscription.modele.Etudiant;

public class InscritM1Service implements ServiceInscrit
{
    private final EtudiantM1Dao dao;

    public InscritM1Service(EtudiantM1Dao dao)
    {
        this.dao = dao;
    }

    @Override
    public List<Etudiant> getAllInscrits() throws InscritException
    {
        try
        {
            return dao.getAllEtudiant();
        }
        catch (SQLException e)
        {
            throw new InscritException("Erreur lors de la récupération des étudiants M1.", e);
        }
    }

    @Override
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

    @Override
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

    @Override
    public List<Etudiant> getInscritByParcours(String parcours) throws InscritException
    {
        try
        {
            return dao.getAllEtudiantByParcours(parcours);
        }
        catch (SQLException e)
        {
            throw new InscritException("Erreur lors du filtrage par parcours.", e);
        }
    }

    @Override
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

    @Override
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

    @Override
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
            throw new InscritException("Erreur lors de l'ajout de l'étudiant M1.", e);
        }
    }

    @Override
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
