package mg.scolarite.inscription.dao.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import mg.scolarite.inscription.config.Sql;
import mg.scolarite.inscription.dao.CorrectionDao;

public class CorrectionDaoJdbc implements CorrectionDao 
{
    @Override
    public void journaliser(String niveau, long dossierId, String champ, String ancienne,
                            String nouvelle, String motif) throws SQLException 
    {
        try (Connection connexion = Connexions.temp();
            PreparedStatement declaration = connexion.prepareStatement(Sql.JOURNALISER)) 
            {
            declaration.setString(1, niveau);
            declaration.setLong(2, dossierId);
            declaration.setString(3, champ);
            declaration.setString(4, ancienne);
            declaration.setString(5, nouvelle);
            declaration.setString(6, motif);
            declaration.executeUpdate();
        }
    }
}
