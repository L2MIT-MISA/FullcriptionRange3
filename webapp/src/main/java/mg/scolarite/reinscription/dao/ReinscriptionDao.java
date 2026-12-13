package mg.scolarite.reinscription.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.Optional;

import mg.scolarite.commun.util.ConnexionBD;
import mg.scolarite.reinscription.modele.Reinscription;

// Accès JDBC à la table reinscription. Toutes les requêtes sont paramétrées.
public class ReinscriptionDao
{
    private static final String CODE_UNICITE = "23505";

    private static final String SQL_PAR_MATRICULE_ET_ANNEE =
            "SELECT r.numero_inscription, r.niveau, r.date_reinscription, "
          + "e.matricule, e.nom, e.prenom, a.libelle AS annee "
          + "FROM reinscription r "
          + "JOIN etudiant e ON e.id = r.etudiant_id "
          + "JOIN annee_universitaire a ON a.id = r.annee_universitaire_id "
          + "WHERE e.matricule = ? AND a.libelle = ?";

    // Numéro généré par la base : UAO + compteur (4 chiffres min.) + - + année de fin + niveau.
    private static final String SQL_ENREGISTRER =
            "INSERT INTO reinscription (etudiant_id, annee_universitaire_id, niveau, numero_inscription) "
          + "SELECT e.id, a.id, ?, "
          + "'UAO' || LPAD(n.valeur, GREATEST(4, LENGTH(n.valeur)), '0') "
          + "|| '-' || EXTRACT(YEAR FROM a.date_fermeture)::INT || ? "
          + "FROM etudiant e "
          + "CROSS JOIN annee_universitaire a "
          + "CROSS JOIN (SELECT nextval('seq_numero_reinscription')::TEXT AS valeur) n "
          + "WHERE e.matricule = ? AND a.libelle = ?";

    public Optional<Reinscription> trouver(String matricule, String annee) throws SQLException
    {
        try (Connection connexion = ConnexionBD.getConnexion())
        {
            return(lire(connexion, matricule, annee));
        }
    }

    // Enregistre la réinscription (numéro généré par la base) et renvoie la ligne créée. Si l'étudiant
    // est déjà réinscrit pour cette année, renvoie la ligne existante (le premier numéro reste).
    public Reinscription enregistrer(String matricule, String annee, String niveau) throws SQLException
    {
        Optional<Reinscription> existante;
        Reinscription creee;
        int lignes;

        try (Connection connexion = ConnexionBD.getConnexion())
        {
            connexion.setAutoCommit(false);
            try
            {
                existante = lire(connexion, matricule, annee);
                if (existante.isPresent())
                {
                    connexion.rollback();
                    return(existante.get());
                }
                lignes = inserer(connexion, matricule, annee, niveau);
                if (lignes == 0)
                {
                    throw new SQLException("Étudiant ou année universitaire introuvable.");
                }
                creee = lire(connexion, matricule, annee)
                        .orElseThrow(() -> new SQLException("Réinscription introuvable après insertion."));
                connexion.commit();
                return(creee);
            }
            catch (SQLException e)
            {
                connexion.rollback();
                if (CODE_UNICITE.equals(e.getSQLState()))
                {
                    // Deux enregistrements simultanés : le second reprend la ligne du premier.
                    existante = lire(connexion, matricule, annee);
                    if (existante.isPresent())
                    {
                        return(existante.get());
                    }
                }
                throw e;
            }
        }
    }

    private int inserer(Connection connexion, String matricule, String annee, String niveau) throws SQLException
    {
        try (PreparedStatement requete = connexion.prepareStatement(SQL_ENREGISTRER))
        {
            requete.setString(1, niveau);
            requete.setString(2, niveau);
            requete.setString(3, matricule);
            requete.setString(4, annee);
            return(requete.executeUpdate());
        }
    }

    private Optional<Reinscription> lire(Connection connexion, String matricule, String annee) throws SQLException
    {
        try (PreparedStatement requete = connexion.prepareStatement(SQL_PAR_MATRICULE_ET_ANNEE))
        {
            requete.setString(1, matricule);
            requete.setString(2, annee);
            try (ResultSet resultat = requete.executeQuery())
            {
                if (!resultat.next())
                {
                    return(Optional.empty());
                }
                return(Optional.of(new Reinscription(
                        resultat.getString("numero_inscription"),
                        resultat.getString("niveau"),
                        resultat.getString("matricule"),
                        resultat.getString("nom"),
                        resultat.getString("prenom"),
                        resultat.getString("annee"),
                        resultat.getObject("date_reinscription", LocalDateTime.class))));
            }
        }
    }
}
