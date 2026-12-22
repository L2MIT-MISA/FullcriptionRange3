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
    private static final String CLE = " WHERE numero_bacc = ? AND niveau = ? "
            + "AND mention = ? AND parcours = ?";

    public List<EtudiantAutorise> lister(String niveau, String mention, String parcours,
                                          String recherche) throws SQLException
    {
        List<String> conditions = new ArrayList<>();
        List<String> parametres = new ArrayList<>();
        JdbcAdmin.ajouterCondition(conditions, parametres, "niveau", niveau);
        JdbcAdmin.ajouterCondition(conditions, parametres, "mention", mention);
        JdbcAdmin.ajouterCondition(conditions, parametres, "parcours", parcours);
        JdbcAdmin.ajouterRecherche(conditions, parametres, recherche,
                "numero_bacc", "nom", "prenom");

        String sql = "SELECT numero_bacc, niveau, nom, prenom, mention, parcours, admis "
                + "FROM liste_admis"
                + (conditions.isEmpty() ? "" : " WHERE " + String.join(" AND ", conditions))
                + " ORDER BY mention, parcours, nom, prenom, numero_bacc";

        List<EtudiantAutorise> resultat = new ArrayList<>();
        try (Connection connexion = ConnexionBD.getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql))
        {
            JdbcAdmin.lier(requete, parametres.toArray());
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
        return JdbcAdmin.existe("SELECT 1 FROM liste_admis" + CLE,
                numeroBacc, niveau, mention, parcours);
    }

    public void ajouter(EtudiantAutorise etudiant) throws SQLException
    {
        JdbcAdmin.executerMaj("INSERT INTO liste_admis "
                + "(numero_bacc, niveau, nom, prenom, mention, parcours, admis) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)",
                etudiant.getNumeroBacc(), etudiant.getNiveau(), etudiant.getNom(),
                etudiant.getPrenom(), etudiant.getMention(), etudiant.getParcours(),
                etudiant.isAdmis());
    }

    public boolean supprimer(String numeroBacc, String niveau, String mention, String parcours)
            throws SQLException
    {
        return JdbcAdmin.executerMaj("DELETE FROM liste_admis" + CLE,
                numeroBacc, niveau, mention, parcours) == 1;
    }

    public boolean basculerAdmis(String numeroBacc, String niveau, String mention, String parcours)
            throws SQLException
    {
        return JdbcAdmin.executerMaj("UPDATE liste_admis SET admis = NOT admis" + CLE,
                numeroBacc, niveau, mention, parcours) == 1;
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
