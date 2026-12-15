package mg.scolarite.commun.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import mg.scolarite.commun.modele.EtudiantInscrit;
import mg.scolarite.commun.modele.EtudiantReinscription;
import mg.scolarite.commun.util.ConnexionBD;

/**
 * Lecture et suppression des étudiants de l'inscription et de la réinscription.
 */
public class EtudiantAdminDao
{
    private static final String COLONNES_REINSCRIPTION =
            "id, matricule, nom, prenom, sexe, date_naissance, lieu_naissance, cin, email, "
            + "num_telephone, adresse, annee, decision, niveau";

    public List<EtudiantInscrit> listerInscrits(String niveau, String mention, String recherche)
            throws SQLException
    {
        boolean master = "M1".equals(niveau);
        StringBuilder sql = new StringBuilder("SELECT " + colonnesInscrit(master)
                + " FROM " + tableInscrit(niveau));
        List<String> conditions = new ArrayList<>();
        List<String> parametres = new ArrayList<>();

        if (mention != null)
        {
            conditions.add("mention = ?");
            parametres.add(mention);
        }
        if (recherche != null)
        {
            conditions.add("(numero_bacc ILIKE ? OR nom ILIKE ? OR prenom ILIKE ? "
                    + "OR numero_inscription ILIKE ?)");
            String motif = "%" + recherche + "%";
            parametres.add(motif);
            parametres.add(motif);
            parametres.add(motif);
            parametres.add(motif);
        }
        if (!conditions.isEmpty())
        {
            sql.append(" WHERE ").append(String.join(" AND ", conditions));
        }
        sql.append(" ORDER BY nom, prenom, id");

        List<EtudiantInscrit> resultat = new ArrayList<>();
        try (Connection connexion = ConnexionBD.getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql.toString()))
        {
            for (int i = 0; i < parametres.size(); i++)
            {
                requete.setString(i + 1, parametres.get(i));
            }
            try (ResultSet lignes = requete.executeQuery())
            {
                while (lignes.next())
                {
                    resultat.add(lireInscrit(lignes));
                }
            }
        }
        return resultat;
    }

    public Optional<EtudiantInscrit> trouverInscrit(String niveau, long id) throws SQLException
    {
        boolean master = "M1".equals(niveau);
        String sql = "SELECT " + colonnesInscrit(master) + " FROM " + tableInscrit(niveau)
                + " WHERE id = ?";
        try (Connection connexion = ConnexionBD.getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql))
        {
            requete.setLong(1, id);
            try (ResultSet lignes = requete.executeQuery())
            {
                if (!lignes.next())
                {
                    return Optional.empty();
                }
                return Optional.of(lireInscrit(lignes));
            }
        }
    }

    public boolean supprimerInscrit(String niveau, long id) throws SQLException
    {
        String table = tableInscrit(niveau);
        try (Connection connexion = ConnexionBD.getConnexion())
        {
            connexion.setAutoCommit(false);
            try
            {
                String numero = lireNumeroInscription(connexion, table, id);
                if (numero == null)
                {
                    connexion.rollback();
                    return false;
                }
                try (PreparedStatement requete = connexion.prepareStatement(
                        "DELETE FROM pieces_inscrits WHERE niveau = ? AND numero_inscription = ?"))
                {
                    requete.setString(1, niveau);
                    requete.setString(2, numero);
                    requete.executeUpdate();
                }
                boolean supprime;
                try (PreparedStatement requete = connexion.prepareStatement(
                        "DELETE FROM " + table + " WHERE id = ?"))
                {
                    requete.setLong(1, id);
                    supprime = requete.executeUpdate() == 1;
                }
                connexion.commit();
                return supprime;
            }
            catch (SQLException e)
            {
                connexion.rollback();
                throw e;
            }
        }
    }

    public List<EtudiantReinscription> listerEtudiantsReinscription(String recherche)
            throws SQLException
    {
        StringBuilder sql = new StringBuilder("SELECT " + COLONNES_REINSCRIPTION
                + " FROM etudiant");
        if (recherche != null)
        {
            sql.append(" WHERE matricule ILIKE ? OR nom ILIKE ? OR prenom ILIKE ?");
        }
        sql.append(" ORDER BY nom, prenom, matricule");

        List<EtudiantReinscription> resultat = new ArrayList<>();
        try (Connection connexion = ConnexionBD.getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql.toString()))
        {
            if (recherche != null)
            {
                String motif = "%" + recherche + "%";
                requete.setString(1, motif);
                requete.setString(2, motif);
                requete.setString(3, motif);
            }
            try (ResultSet lignes = requete.executeQuery())
            {
                while (lignes.next())
                {
                    resultat.add(lireReinscription(lignes));
                }
            }
        }
        return resultat;
    }

    public Optional<EtudiantReinscription> trouverEtudiantReinscription(long id)
            throws SQLException
    {
        String sql = "SELECT " + COLONNES_REINSCRIPTION + " FROM etudiant WHERE id = ?";
        try (Connection connexion = ConnexionBD.getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql))
        {
            requete.setLong(1, id);
            try (ResultSet lignes = requete.executeQuery())
            {
                if (!lignes.next())
                {
                    return Optional.empty();
                }
                return Optional.of(lireReinscription(lignes));
            }
        }
    }

    public boolean supprimerEtudiantReinscription(long id) throws SQLException
    {
        try (Connection connexion = ConnexionBD.getConnexion())
        {
            connexion.setAutoCommit(false);
            try
            {
                try (PreparedStatement requete = connexion.prepareStatement(
                        "UPDATE reference_bancaire SET etudiant_id = NULL, utilisee = FALSE "
                        + "WHERE etudiant_id = ?"))
                {
                    requete.setLong(1, id);
                    requete.executeUpdate();
                }
                try (PreparedStatement requete = connexion.prepareStatement(
                        "DELETE FROM resultat_annuel WHERE etudiant_id = ?"))
                {
                    requete.setLong(1, id);
                    requete.executeUpdate();
                }
                try (PreparedStatement requete = connexion.prepareStatement(
                        "DELETE FROM reinscription WHERE etudiant_id = ?"))
                {
                    requete.setLong(1, id);
                    requete.executeUpdate();
                }
                boolean supprime;
                try (PreparedStatement requete = connexion.prepareStatement(
                        "DELETE FROM etudiant WHERE id = ?"))
                {
                    requete.setLong(1, id);
                    supprime = requete.executeUpdate() == 1;
                }
                if (!supprime)
                {
                    connexion.rollback();
                    return false;
                }
                connexion.commit();
                return true;
            }
            catch (SQLException e)
            {
                connexion.rollback();
                throw e;
            }
        }
    }

    private String lireNumeroInscription(Connection connexion, String table, long id)
            throws SQLException
    {
        try (PreparedStatement requete = connexion.prepareStatement(
                "SELECT numero_inscription FROM " + table + " WHERE id = ?"))
        {
            requete.setLong(1, id);
            try (ResultSet lignes = requete.executeQuery())
            {
                return lignes.next() ? lignes.getString(1) : null;
            }
        }
    }

    private static String tableInscrit(String niveau)
    {
        return "M1".equals(niveau) ? "inscrits_m1" : "inscrits_l1";
    }

    private static String colonnesInscrit(boolean master)
    {
        return "id, numero_inscription, nom, prenom, date_naissance, sexe, niveau, mention, "
                + "parcours, annee_univ, adresse, cin, email, telephone, numero_bacc, annee_bacc, "
                + (master ? "licence, annee_licence"
                        : "NULL::VARCHAR(150) AS licence, NULL::SMALLINT AS annee_licence")
                + ", statut_inscription";
    }

    private EtudiantInscrit lireInscrit(ResultSet ligne) throws SQLException
    {
        return new EtudiantInscrit(
                ligne.getLong("id"),
                ligne.getString("numero_inscription"),
                ligne.getString("nom"),
                ligne.getString("prenom"),
                ligne.getObject("date_naissance", LocalDate.class),
                ligne.getString("sexe"),
                ligne.getString("niveau"),
                ligne.getString("mention"),
                ligne.getString("parcours"),
                ligne.getString("annee_univ"),
                ligne.getString("adresse"),
                ligne.getString("cin"),
                ligne.getString("email"),
                ligne.getString("telephone"),
                ligne.getString("numero_bacc"),
                ligne.getObject("annee_bacc", Short.class),
                ligne.getString("licence"),
                ligne.getObject("annee_licence", Short.class),
                ligne.getString("statut_inscription"));
    }

    private EtudiantReinscription lireReinscription(ResultSet ligne) throws SQLException
    {
        return new EtudiantReinscription(
                ligne.getLong("id"),
                ligne.getString("matricule"),
                ligne.getString("nom"),
                ligne.getString("prenom"),
                ligne.getString("sexe"),
                ligne.getObject("date_naissance", LocalDate.class),
                ligne.getString("lieu_naissance"),
                ligne.getString("cin"),
                ligne.getString("email"),
                ligne.getString("num_telephone"),
                ligne.getString("adresse"),
                ligne.getString("annee"),
                ligne.getString("decision"),
                ligne.getString("niveau"));
    }
}
