package mg.scolarite.inscription.dao.jdbc;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import mg.scolarite.inscription.config.Sql;
import mg.scolarite.inscription.dao.VersementDao;
import mg.scolarite.inscription.modele.Versement;

public class VersementDaoJdbc implements VersementDao
{
    @Override
    public List<Versement> lister(String niveau, long dossierId) throws SQLException
    {
        List<Versement> liste = new ArrayList<>();

        try(Connection connexion = Connexions.temp();
        PreparedStatement ps = connexion.prepareStatement(Sql.SELECT_VERSEMENTS))
        {
            ps.setString(1, niveau);
            ps.setLong(2, dossierId);

            try(ResultSet result = ps.executeQuery())
            {
                while(result.next())
                {
                    liste.add(new Versement(result.getLong(1), result.getString(2),
                        result.getBigDecimal(3), result.getTimestamp(4)));
                }
            }
        }
        return liste;
    }

    @Override
    public boolean referenceExiste(String niveau, long dossierId, String reference) throws SQLException
    {
        try(Connection connexion = Connexions.temp();
            PreparedStatement ps = connexion.prepareStatement(Sql.REFERENCE_VERSEMENT))
            {
                ps.setString(1, niveau);
                ps.setLong(2, dossierId);
                ps.setString(3, reference);

                try(ResultSet result = ps.executeQuery())
                {
                    return result.next() && result.getInt(1) > 0; 
                }
            }

    }

    @Override
    public void ajouter(String niveau, long dossierId, String reference, BigDecimal montant) throws SQLException 
    {
        try (Connection connexion = Connexions.temp();
            PreparedStatement ps = connexion.prepareStatement(Sql.INSERT_VERSEMENT)) 
            {
                ps.setString(1, niveau);
                ps.setLong(2, dossierId);
                ps.setString(3, reference);
                ps.setBigDecimal(4, montant);
                ps.executeUpdate();
            }
    }

    @Override
    public void supprimer(String niveau, long dossierId, long id) throws SQLException 
    {
        try (Connection connexion = Connexions.temp();
            PreparedStatement ps = connexion.prepareStatement(Sql.SUPPRIMER_VERSEMENT)) 
            {
                ps.setString(1, niveau);
                ps.setLong(2, dossierId);
                ps.setLong(3, id);
                ps.executeUpdate();
            }
    }

}