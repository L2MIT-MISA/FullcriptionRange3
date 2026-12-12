package mg.scolarite.reinscription.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import mg.scolarite.commun.util.ConnexionBD;
import mg.scolarite.reinscription.modele.ResultatAnnuel;


public class ResultatAnnuelDao 
{

    private static final String SQL_PAR_MATRICULE_ET_ANNEE =
            "SELECT e.matricule, e.nom, e.prenom, a.libelle AS annee, r.decision "
          + "FROM resultat_annuel r "
          + "JOIN etudiant e ON e.id = r.etudiant_id "
          + "JOIN annee_universitaire a ON a.id = r.annee_universitaire_id "
          + "WHERE e.matricule = ? AND a.libelle = ?";

    public Optional<ResultatAnnuel> trouverParMatriculeEtAnnee(String matricule, String annee)throws SQLException 
    {
        try (Connection cn = ConnexionBD.getConnexion();
            PreparedStatement ps = cn.prepareStatement(SQL_PAR_MATRICULE_ET_ANNEE)) {
            ps.setString(1, matricule);
            ps.setString(2, annee);
            try (ResultSet rs = ps.executeQuery()) 
            {
                if (!rs.next()) 
                {
                    return Optional.empty();
                }
                return Optional.of(new ResultatAnnuel(
                        rs.getString("matricule"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("annee"),
                        rs.getString("decision")));
            }
        }
    }
}
