package mg.scolarite.commun.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import mg.scolarite.commun.util.ConnexionBD;

final class JdbcAdmin
{
    @FunctionalInterface
    interface Transaction
    {
        boolean executer(Connection connexion) throws SQLException;
    }

    private JdbcAdmin()
    {
    }

    static void lier(PreparedStatement requete, Object... parametres) throws SQLException
    {
        for (int i = 0; i < parametres.length; i++)
        {
            requete.setObject(i + 1, parametres[i]);
        }
    }

    static int executerMaj(String sql, Object... parametres) throws SQLException
    {
        try (Connection connexion = ConnexionBD.getConnexion())
        {
            return executerMaj(connexion, sql, parametres);
        }
    }

    static int executerMaj(Connection connexion, String sql, Object... parametres)
            throws SQLException
    {
        try (PreparedStatement requete = connexion.prepareStatement(sql))
        {
            lier(requete, parametres);
            return requete.executeUpdate();
        }
    }

    static boolean existe(String sql, Object... parametres) throws SQLException
    {
        try (Connection connexion = ConnexionBD.getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql))
        {
            lier(requete, parametres);
            try (ResultSet resultat = requete.executeQuery())
            {
                return resultat.next();
            }
        }
    }

    static void ajouterCondition(List<String> conditions, List<String> parametres,
                                 String colonne, String valeur)
    {
        if (valeur != null)
        {
            conditions.add(colonne + " = ?");
            parametres.add(valeur);
        }
    }

    static void ajouterRecherche(List<String> conditions, List<String> parametres,
                                 String recherche, String... colonnes)
    {
        if (recherche == null)
        {
            return;
        }
        String motif = "%" + recherche + "%";
        StringBuilder clause = new StringBuilder("(");
        for (int i = 0; i < colonnes.length; i++)
        {
            if (i > 0)
            {
                clause.append(" OR ");
            }
            clause.append(colonnes[i]).append(" ILIKE ?");
            parametres.add(motif);
        }
        conditions.add(clause.append(")").toString());
    }

    static boolean enTransaction(Transaction travail) throws SQLException
    {
        try (Connection connexion = ConnexionBD.getConnexion())
        {
            connexion.setAutoCommit(false);
            try
            {
                boolean resultat = travail.executer(connexion);
                if (resultat)
                {
                    connexion.commit();
                }
                else
                {
                    connexion.rollback();
                }
                return resultat;
            }
            catch (SQLException e)
            {
                connexion.rollback();
                throw e;
            }
        }
    }
}
