package mg.scolarite.commun.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.Optional;

import mg.scolarite.commun.modele.AnneeUniversitaire;
import mg.scolarite.commun.util.ConnexionBD;

/**
 * Accès JDBC à la table {@code annee_universitaire}.
 */
public class AnneeDao
{
    public Optional<AnneeUniversitaire> trouverActive() throws SQLException
    {
        String sql = "SELECT id, libelle, date_ouverture, date_fermeture, active, "
                + "date_limite_preinscription FROM annee_universitaire "
                + "WHERE active = TRUE ORDER BY id DESC LIMIT 1";

        try (Connection connexion = ConnexionBD.getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql);
             ResultSet lignes = requete.executeQuery())
        {
            if (!lignes.next())
            {
                return Optional.empty();
            }
            return Optional.of(new AnneeUniversitaire(
                    lignes.getLong("id"),
                    lignes.getString("libelle"),
                    lignes.getObject("date_ouverture", LocalDate.class),
                    lignes.getObject("date_fermeture", LocalDate.class),
                    lignes.getBoolean("active"),
                    lignes.getObject("date_limite_preinscription", OffsetDateTime.class)));
        }
    }

    public boolean mettreAJourDateLimite(long id, OffsetDateTime dateLimite) throws SQLException
    {
        String sql = "UPDATE annee_universitaire SET date_limite_preinscription = ? WHERE id = ?";
        try (Connection connexion = ConnexionBD.getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql))
        {
            if (dateLimite == null)
            {
                requete.setNull(1, Types.TIMESTAMP_WITH_TIMEZONE);
            }
            else
            {
                requete.setObject(1, dateLimite);
            }
            requete.setLong(2, id);
            return requete.executeUpdate() == 1;
        }
    }
}
