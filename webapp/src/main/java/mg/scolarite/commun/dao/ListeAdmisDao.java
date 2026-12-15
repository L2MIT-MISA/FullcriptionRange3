package mg.scolarite.commun.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import mg.scolarite.commun.modele.EtudiantAutorise;
import mg.scolarite.commun.util.ConnexionBD;

/**
 * Accès JDBC à la table {@code liste_admis}.
 */
public class ListeAdmisDao
{
    public List<EtudiantAutorise> lister(String niveau, String mention, String parcours,
                                          String recherche) throws SQLException
    {
        StringBuilder sql = new StringBuilder(
                "SELECT numero_bacc, niveau, nom, prenom, mention, parcours, admis "
                + "FROM liste_admis");
        List<String> conditions = new ArrayList<>();
        List<String> parametres = new ArrayList<>();

        if (niveau != null)
        {
            conditions.add("niveau = ?");
            parametres.add(niveau);
        }
        if (mention != null)
        {
            conditions.add("mention = ?");
            parametres.add(mention);
        }
        if (parcours != null)
        {
            conditions.add("parcours = ?");
            parametres.add(parcours);
        }
        if (recherche != null)
        {
            conditions.add("(numero_bacc ILIKE ? OR nom ILIKE ? OR prenom ILIKE ?)");
            String motif = "%" + recherche + "%";
            parametres.add(motif);
            parametres.add(motif);
            parametres.add(motif);
        }
        if (!conditions.isEmpty())
        {
            sql.append(" WHERE ").append(String.join(" AND ", conditions));
        }
        sql.append(" ORDER BY mention, parcours, nom, prenom, numero_bacc");

        List<EtudiantAutorise> resultat = new ArrayList<>();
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
                    resultat.add(lire(lignes));
                }
            }
        }
        return resultat;
    }

    public boolean existe(String numeroBacc, String niveau, String mention, String parcours)
            throws SQLException
    {
        String sql = "SELECT 1 FROM liste_admis WHERE numero_bacc = ? AND niveau = ? "
                + "AND mention = ? AND parcours = ?";
        try (Connection connexion = ConnexionBD.getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql))
        {
            requete.setString(1, numeroBacc);
            requete.setString(2, niveau);
            requete.setString(3, mention);
            requete.setString(4, parcours);
            try (ResultSet lignes = requete.executeQuery())
            {
                return lignes.next();
            }
        }
    }

    public void ajouter(EtudiantAutorise etudiant) throws SQLException
    {
        String sql = "INSERT INTO liste_admis "
                + "(numero_bacc, niveau, nom, prenom, mention, parcours, admis) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection connexion = ConnexionBD.getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql))
        {
            requete.setString(1, etudiant.getNumeroBacc());
            requete.setString(2, etudiant.getNiveau());
            requete.setString(3, etudiant.getNom());
            requete.setString(4, etudiant.getPrenom());
            requete.setString(5, etudiant.getMention());
            requete.setString(6, etudiant.getParcours());
            requete.setBoolean(7, etudiant.isAdmis());
            requete.executeUpdate();
        }
    }

    public boolean supprimer(String numeroBacc, String niveau, String mention, String parcours)
            throws SQLException
    {
        String sql = "DELETE FROM liste_admis WHERE numero_bacc = ? AND niveau = ? "
                + "AND mention = ? AND parcours = ?";
        try (Connection connexion = ConnexionBD.getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql))
        {
            requete.setString(1, numeroBacc);
            requete.setString(2, niveau);
            requete.setString(3, mention);
            requete.setString(4, parcours);
            return requete.executeUpdate() == 1;
        }
    }

    public boolean basculerAdmis(String numeroBacc, String niveau, String mention, String parcours)
            throws SQLException
    {
        String sql = "UPDATE liste_admis SET admis = NOT admis WHERE numero_bacc = ? "
                + "AND niveau = ? AND mention = ? AND parcours = ?";
        try (Connection connexion = ConnexionBD.getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql))
        {
            requete.setString(1, numeroBacc);
            requete.setString(2, niveau);
            requete.setString(3, mention);
            requete.setString(4, parcours);
            return requete.executeUpdate() == 1;
        }
    }

    private EtudiantAutorise lire(ResultSet ligne) throws SQLException
    {
        return new EtudiantAutorise(
                ligne.getString("numero_bacc"),
                ligne.getString("niveau"),
                ligne.getString("nom"),
                ligne.getString("prenom"),
                ligne.getString("mention"),
                ligne.getString("parcours"),
                ligne.getBoolean("admis"));
    }
}
