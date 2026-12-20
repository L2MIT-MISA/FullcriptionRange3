package mg.scolarite.inscription.dao.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import mg.scolarite.inscription.config.Sql;
import mg.scolarite.inscription.dao.CorrectionDao;
import mg.scolarite.inscription.modele.Correction;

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

    @Override
    public boolean demandeEnAttente(String niveau, long dossierId, String champ) throws SQLException 
    {
        try (Connection connexion = Connexions.temp();
            PreparedStatement declaration = connexion.prepareStatement(Sql.CORRECTION_EN_ATTENTE)) 
            {
                declaration.setString(1, niveau);
                declaration.setLong(2, dossierId);
                declaration.setString(3, champ);
                try (ResultSet resultat = declaration.executeQuery()) 
                {
                    return resultat.next() && resultat.getInt(1) > 0;
                }
            }
    }

    @Override
    public List<Correction> listerParDossier(String niveau, long dossierId) throws SQLException 
    {
        try (Connection connexion = Connexions.temp();
            PreparedStatement declaration = connexion.prepareStatement(Sql.CORRECTIONS_DOSSIER)) 
            {
                declaration.setString(1, niveau);
                declaration.setLong(2, dossierId);
                try (ResultSet resultat = declaration.executeQuery()) 
                {
                    List<Correction> liste = new ArrayList<>();
                    while (resultat.next()) 
                    {
                        liste.add(lire(resultat));
                    }
                    return liste;
                }
            }
    }

    private Correction lire(ResultSet resultat) throws SQLException 
    {
        Correction c = new Correction();
        c.setId(resultat.getLong(1));
        c.setChamp(resultat.getString(2));
        c.setAncienneValeur(resultat.getString(3));
        c.setNouvelleValeur(resultat.getString(4));
        c.setMotif(resultat.getString(5));
        c.setStatut(resultat.getString(6));
        c.setDateDemande(resultat.getTimestamp(7));
        return c;
    }
}
