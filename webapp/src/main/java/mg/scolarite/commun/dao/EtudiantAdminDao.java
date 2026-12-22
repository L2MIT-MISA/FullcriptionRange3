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
        List<String> conditions = new ArrayList<>();
        List<String> parametres = new ArrayList<>();
        JdbcAdmin.ajouterCondition(conditions, parametres, "mention", mention);
        JdbcAdmin.ajouterRecherche(conditions, parametres, recherche,
                "numero_bacc", "nom", "prenom", "numero_inscription");

        String sql = "SELECT " + colonnesInscrit(master) + " FROM " + tableInscrit(niveau)
                + (conditions.isEmpty() ? "" : " WHERE " + String.join(" AND ", conditions))
                + " ORDER BY nom, prenom, id";
        return lireInscrits(sql, parametres);
    }

    public Optional<EtudiantInscrit> trouverInscrit(String niveau, long id) throws SQLException
    {
        String sql = "SELECT " + colonnesInscrit("M1".equals(niveau)) + " FROM "
                + tableInscrit(niveau) + " WHERE id = ?";
        try (Connection connexion = ConnexionBD.getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql))
        {
            JdbcAdmin.lier(requete, id);
            try (ResultSet lignes = requete.executeQuery())
            {
                return lignes.next() ? Optional.of(lireInscrit(lignes)) : Optional.empty();
            }
        }
    }

    public boolean supprimerInscrit(String niveau, long id) throws SQLException
    {
        String table = tableInscrit(niveau);
        return JdbcAdmin.enTransaction(connexion ->
        {
            String numero = lireNumeroInscription(connexion, table, id);
            if (numero == null)
            {
                return false;
            }
            JdbcAdmin.executerMaj(connexion,
                    "DELETE FROM pieces_inscrits WHERE niveau = ? AND numero_inscription = ?",
                    niveau, numero);
            return JdbcAdmin.executerMaj(connexion,
                    "DELETE FROM " + table + " WHERE id = ?", id) == 1;
        });
    }

    public List<EtudiantReinscription> listerEtudiantsReinscription(String recherche)
            throws SQLException
    {
        List<String> conditions = new ArrayList<>();
        List<String> parametres = new ArrayList<>();
        JdbcAdmin.ajouterRecherche(conditions, parametres, recherche,
                "matricule", "nom", "prenom");
        String sql = "SELECT " + COLONNES_REINSCRIPTION + " FROM etudiant"
                + (conditions.isEmpty() ? "" : " WHERE " + String.join(" AND ", conditions))
                + " ORDER BY nom, prenom, matricule";

        List<EtudiantReinscription> resultat = new ArrayList<>();
        try (Connection connexion = ConnexionBD.getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql))
        {
            JdbcAdmin.lier(requete, parametres.toArray());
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
            JdbcAdmin.lier(requete, id);
            try (ResultSet lignes = requete.executeQuery())
            {
                return lignes.next()
                        ? Optional.of(lireReinscription(lignes)) : Optional.empty();
            }
        }
    }

    public boolean supprimerEtudiantReinscription(long id) throws SQLException
    {
        return JdbcAdmin.enTransaction(connexion ->
        {
            JdbcAdmin.executerMaj(connexion,
                    "UPDATE reference_bancaire SET etudiant_id = NULL, utilisee = FALSE "
                    + "WHERE etudiant_id = ?", id);
            JdbcAdmin.executerMaj(connexion,
                    "DELETE FROM resultat_annuel WHERE etudiant_id = ?", id);
            JdbcAdmin.executerMaj(connexion,
                    "DELETE FROM reinscription WHERE etudiant_id = ?", id);
            return JdbcAdmin.executerMaj(connexion,
                    "DELETE FROM etudiant WHERE id = ?", id) == 1;
        });
    }

    private List<EtudiantInscrit> lireInscrits(String sql, List<String> parametres)
            throws SQLException
    {
        List<EtudiantInscrit> resultat = new ArrayList<>();
        try (Connection connexion = ConnexionBD.getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql))
        {
            JdbcAdmin.lier(requete, parametres.toArray());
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

    private String lireNumeroInscription(Connection connexion, String table, long id)
            throws SQLException
    {
        try (PreparedStatement requete = connexion.prepareStatement(
                "SELECT numero_inscription FROM " + table + " WHERE id = ?"))
        {
            JdbcAdmin.lier(requete, id);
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
