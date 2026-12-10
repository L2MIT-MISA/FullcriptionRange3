package mg.scolarite.inscription.admin.dao;

import java.util.List;

import mg.scolarite.inscription.admin.modele.Etudiant;

public class EtudiantM1DAOImpl extends AbstractEtudiantDao implements IEtudiantM1DAO
{
    
    private static final String TABLE = "inscrits_m1";

    
    @Override
    protected String table()
    {
        return TABLE;
    }

    
    @Override
    protected boolean master()
    {
        return true;
    }

    
    @Override
    public List<Etudiant> getAllEtudiant() throws java.sql.SQLException
    {
        return lister(null);
    }

    
    @Override
    public List<Etudiant> getAllEtudiantByMention(String mention) throws java.sql.SQLException
    {
        return lister("mention = ?", mention);
    }

    
    @Override
    public List<Etudiant> getAllEtudiantByParcours(String mention, String parcours)
            throws java.sql.SQLException
    {
        return lister("mention = ? AND parcours = ?", mention, parcours);
    }

    
    @Override
    public Etudiant getEtudiantById(int id) throws java.sql.SQLException
    {
        return lireUn("id = ?", id);
    }

    
    @Override
    public Etudiant rechercheParNom(String nom) throws java.sql.SQLException
    {
        return lireUn("nom ILIKE ?", nom);
    }

    
    @Override
    public List<String> getMentions() throws java.sql.SQLException
    {
        return lireMentions();
    }

    
    @Override
    public void ajouterEtudiant(Etudiant etudiant) throws java.sql.SQLException
    {
        inserer(etudiant);
    }

    
    @Override
    public boolean supprimerEtudiant(Etudiant etudiant) throws java.sql.SQLException
    {
        
        return etudiant == null ? false : supprimer(etudiant.getId());
    }

    
    @Override
    public boolean supprimerEtudiant(int id) throws java.sql.SQLException
    {
        return supprimer(id);
    }
}
