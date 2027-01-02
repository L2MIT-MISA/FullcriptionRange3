package mg.scolarite.reinscription.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import mg.scolarite.reinscription.modele.Etudiant;
import mg.scolarite.commun.util.ConnexionBD;
import mg.scolarite.reinscription.modele.Reinscription;

public class ReferenceBancaireDAO
{
    String sql_select = "SELECT utilisee, etudiant_id FROM reference_bancaire WHERE code = ? ";
    String sql_update ="UPDATE reference_bancaire SET utilisee = TRUE, etudiant_id = ?  AND utilisee = FALSE";
    public ReferenceBancaireDAO()
    {

    }

    public boolean verifierCode(String code, Etudiant etudiant) throws SQLException
    {
        int etudiant_id;
        try(Connection connexion = ConnexionBD.getConnexion();
            PreparedStatement requete_select = connexion.prepareStatement(sql_select))
        {
            requete_select.setString(1,code);
            ResultSet r= requete_select.executeQuery();
            if(!r.next())
            {
                return(false);
            }
            boolean utilisee = r.getBoolean("utilisee");
            int id = r.getInt("etudiant_id");
            if(!utilisee)
            {
                return(true); // libre
            }
            
            if(utilisee && id == etudiant.getId())
            {
                return(true); // déjà lié à ce même étudiant
            }
        }
        catch(SQLException e)
        {
            return(false);
        }
    }

    public void consommerCode(String code, Etudiant etudiant) throws SQLException
    {
        try(Connection connexion = ConnexionBD.getConnexion();
            PreparedStatement requete_update = connexion.prepareStatement(sql_update))
        {
            requete_update.setInt(1,etudiant.getId());
            requete_update.setString(2,code);
            requete_update.executeUpdate();
        }
        catch(SQLException e)
        {
            e.getMessage();
        }
    }
}