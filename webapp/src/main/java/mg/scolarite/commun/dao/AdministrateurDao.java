package mg.scolarite.commun.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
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

    public List<Administrateur> lister() throws SQLException
    {
        String sql = "SELECT " + COLONNES + " FROM administrateur ORDER BY identifiant";

        try (Connection connexion = ConnexionBD.getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql);
             ResultSet resultat = requete.executeQuery())
        {
            List<Administrateur> administrateurs = new ArrayList<>();
            while (resultat.next())
            {
                administrateurs.add(lire(resultat));
            }
            return administrateurs;
        }
    }

    public void creer(Administrateur administrateur) throws SQLException
    {
        String sql = "INSERT INTO administrateur "
                + "(identifiant, mot_de_passe_hash, nom, mention, super_admin, actif) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connexion = ConnexionBD.getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS))
        {
            requete.setString(1, administrateur.getIdentifiant());
            requete.setString(2, administrateur.getMotDePasseHash());
            requete.setString(3, administrateur.getNom());
            requete.setString(4, administrateur.getMention());
            requete.setBoolean(5, administrateur.isSuperAdmin());
            requete.setBoolean(6, administrateur.isActif());
            requete.executeUpdate();

            try (ResultSet cles = requete.getGeneratedKeys())
            {
                if (cles.next())
                {
                    administrateur.setId(cles.getLong(1));
                }
            }
        }
    }

    public boolean mettreAJourActif(long id, boolean actif) throws SQLException
    {
        String sql = "UPDATE administrateur SET actif = ? WHERE id = ?";

        try (Connection connexion = ConnexionBD.getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql))
        {
            requete.setBoolean(1, actif);
            requete.setLong(2, id);
            return requete.executeUpdate() == 1;
        }
    }

    public boolean mettreAJourMotDePasse(long id, String motDePasseHash) throws SQLException
    {
        String sql = "UPDATE administrateur SET mot_de_passe_hash = ? WHERE id = ?";

        try (Connection connexion = ConnexionBD.getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql))
        {
            requete.setString(1, motDePasseHash);
            requete.setLong(2, id);
            return requete.executeUpdate() == 1;
        }
    }
}
