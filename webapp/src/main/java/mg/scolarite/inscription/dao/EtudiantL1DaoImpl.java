package mg.scolarite.inscription.dao;

import java.sql.SQLException;
import java.util.List;

import mg.scolarite.inscription.modele.Etudiant;

public class EtudiantL1DaoImpl extends AbstractEtudiantDao implements EtudiantL1Dao
{
    private static final String TABLE = "inscrits_l1";

    @Override
    protected String table()
    {
        return TABLE;
    }

    @Override
    protected boolean master()
    {
        return false;
    }

    @Override
    public List<Etudiant> getAllEtudiant() throws SQLException
    {
        return lister(null);
    }

    @Override
    public List<Etudiant> getAllEtudiantByMention(String mention) throws SQLException
    {
        return lister("mention = ?", mention);
    }

    @Override
    public List<Etudiant> getAllEtudiantByParcours(String mention, String parcours) throws SQLException
    {
        return lister("mention = ? AND parcours = ?", mention, parcours);
    }

    @Override
    public List<Etudiant> getAllEtudiantByParcours(String parcours) throws SQLException
    {
        return lister("parcours = ?", parcours);
    }

    @Override
    public List<Etudiant> getAllEtudiantByRecherche(String texte) throws SQLException
    {
        String motif = "%" + texte + "%";
        return lister("(nom ILIKE ? OR prenom ILIKE ? OR numero_inscription ILIKE ? OR numero_bacc ILIKE ?)",
                motif, motif, motif, motif);
    }

    @Override
    public Etudiant getEtudiantById(int id) throws SQLException
    {
        return lireUn("id = ?", id);
    }

    @Override
    public Etudiant rechercheParNom(String nom) throws SQLException
    {
        return lireUn("nom ILIKE ?", "%" + nom + "%");
    }

    @Override
    public List<String> getMentions() throws SQLException
    {
        return lireMentions();
    }

    @Override
    public void ajouterEtudiant(Etudiant etudiant) throws SQLException
    {
        inserer(etudiant);
    }

    @Override
    public boolean modifierEtudiant(Etudiant etudiant) throws SQLException
    {
        return modifier(etudiant);
    }

    @Override
    public int compterDonneesFictives() throws SQLException
    {
        return compterFictives();
    }

    @Override
    public int supprimerDonneesFictives() throws SQLException
    {
        return supprimerFictives();
    }

    @Override
    public boolean supprimerEtudiant(int id) throws SQLException
    {
        return supprimer(id);
    }
}
