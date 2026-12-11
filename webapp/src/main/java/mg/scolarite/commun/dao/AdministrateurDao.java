package mg.scolarite.commun.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.Optional;

import mg.scolarite.commun.modele.Administrateur;
import mg.scolarite.commun.util.ConnexionBD;

/**
 * Accès JDBC à la table {@code administrateur}.
 */
public class AdministrateurDao
{
    private static final String COLONNES =
            "id, identifiant, mot_de_passe_hash, nom, mention, super_admin, actif, date_creation";

    public Optional<Administrateur> trouverParIdentifiant(String identifiant) throws SQLException
    {
        String sql = "SELECT " + COLONNES + " FROM administrateur WHERE identifiant = ?";

        try (Connection connexion = ConnexionBD.getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql))
        {
            requete.setString(1, identifiant);
            try (ResultSet resultat = requete.executeQuery())
            {
                if (!resultat.next())
                {
                    return Optional.empty();
                }
                return Optional.of(lire(resultat));
            }
        }
    }

    private Administrateur lire(ResultSet resultat) throws SQLException
    {
        Administrateur administrateur = new Administrateur();
        administrateur.setId(resultat.getLong("id"));
        administrateur.setIdentifiant(resultat.getString("identifiant"));
        administrateur.setMotDePasseHash(resultat.getString("mot_de_passe_hash"));
        administrateur.setNom(resultat.getString("nom"));
        administrateur.setMention(resultat.getString("mention"));
        administrateur.setSuperAdmin(resultat.getBoolean("super_admin"));
        administrateur.setActif(resultat.getBoolean("actif"));
        administrateur.setDateCreation(resultat.getObject("date_creation", OffsetDateTime.class));
        return administrateur;
    }
}
