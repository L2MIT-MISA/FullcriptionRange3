package mg.scolarite.inscription.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import mg.scolarite.commun.util.ConnexionBD;
import mg.scolarite.inscription.modele.Etudiant;

public abstract class AbstractEtudiantDao
{
    protected static final String COLONNES =
            "id, numero_inscription, nom, prenom, date_naissance, lieu_naissance, "
            + "nationalite, sexe, niveau, mention, parcours, annee_univ, adresse, cin, "
            + "email, telephone, numero_bacc, annee_bacc, statut_inscription";

    protected abstract String table();

    protected abstract boolean master();

    protected List<Etudiant> lister(String condition, Object... parametres) throws SQLException
    {
        String sql = "SELECT " + COLONNES
                + (master() ? ", licence, annee_licence" : "")
                + " FROM " + table()
                + (condition == null || condition.isEmpty() ? "" : " WHERE " + condition)
                + " ORDER BY id";
        List<Etudiant> etudiants = new ArrayList<>();
        try (Connection connexion = ConnexionBD.getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql))
        {
            for (int i = 0; i < parametres.length; i++)
            {
                requete.setObject(i + 1, parametres[i]);
            }
            try (ResultSet resultat = requete.executeQuery())
            {
                while (resultat.next())
                {
                    etudiants.add(lire(resultat));
                }
            }
        }
        return etudiants;
    }

    protected Etudiant lireUn(String condition, Object parametre) throws SQLException
    {
        List<Etudiant> trouves = lister(condition, parametre);
        return trouves.isEmpty() ? null : trouves.get(0);
    }

    protected List<String> lireMentions() throws SQLException
    {
        List<String> mentions = new ArrayList<>();
        String sql = "SELECT DISTINCT mention FROM " + table() + " ORDER BY mention";
        try (Connection connexion = ConnexionBD.getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql);
             ResultSet resultat = requete.executeQuery())
        {
            while (resultat.next())
            {
                mentions.add(resultat.getString("mention"));
            }
        }
        return mentions;
    }

    protected int compterFictives() throws SQLException
    {
        String sql = "SELECT COUNT(*) FROM " + table() + " WHERE numero_bacc LIKE 'FICTIF-%'";
        try (Connection connexion = ConnexionBD.getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql);
             ResultSet resultat = requete.executeQuery())
        {
            resultat.next();
            return resultat.getInt(1);
        }
    }

    protected int supprimerFictives() throws SQLException
    {
        String sql = "DELETE FROM " + table() + " WHERE numero_bacc LIKE 'FICTIF-%'";
        try (Connection connexion = ConnexionBD.getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql))
        {
            return requete.executeUpdate();
        }
    }

    protected boolean modifier(Etudiant etudiant) throws SQLException
    {
        StringBuilder affectations = new StringBuilder(
                "nom = ?, prenom = ?, date_naissance = ?, lieu_naissance = ?, "
                + "nationalite = ?, sexe = ?, mention = ?, parcours = ?, annee_univ = ?, "
                + "adresse = ?, cin = ?, email = ?, telephone = ?, numero_bacc = ?, "
                + "annee_bacc = ?, statut_inscription = ?");
        if (master())
        {
            affectations.append(", licence = ?, annee_licence = ?");
        }
        String sql = "UPDATE " + table() + " SET " + affectations
                + " WHERE numero_inscription = ?";
        try (Connection connexion = ConnexionBD.getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql))
        {
            int i = 1;
            chaine(requete, i++, etudiant.getNom());
            chaine(requete, i++, etudiant.getPrenom());
            requete.setObject(i++, etudiant.getDateNaissance());
            chaine(requete, i++, etudiant.getLieuNaissance());
            chaine(requete, i++, etudiant.getNationalite());
            chaine(requete, i++, etudiant.getSexe());
            chaine(requete, i++, etudiant.getMention());
            chaine(requete, i++, etudiant.getParcours());
            chaine(requete, i++, etudiant.getAnneeUniv());
            chaine(requete, i++, etudiant.getAdresse());
            chaine(requete, i++, etudiant.getCin());
            chaine(requete, i++, etudiant.getEmail());
            chaine(requete, i++, etudiant.getTelephone());
            chaine(requete, i++, etudiant.getNumeroBacc());
            petit(requete, i++, etudiant.getAnneeBacc());
            String statut = etudiant.getStatutInscription() == null
                    || etudiant.getStatutInscription().isBlank()
                            ? "Inscrit" : etudiant.getStatutInscription();
            chaine(requete, i++, statut);
            if (master())
            {
                chaine(requete, i++, etudiant.getLicence());
                petit(requete, i++, etudiant.getAnneeLicence());
            }
            chaine(requete, i, etudiant.getNumeroInscription());
            return requete.executeUpdate() > 0;
        }
    }

    protected boolean supprimer(int id) throws SQLException
    {
        String sql = "DELETE FROM " + table() + " WHERE id = ?";
        try (Connection connexion = ConnexionBD.getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql))
        {
            requete.setInt(1, id);
            return requete.executeUpdate() > 0;
        }
    }

    protected void inserer(Etudiant etudiant) throws SQLException
    {
        StringBuilder colonnes = new StringBuilder(
                "nom, prenom, date_naissance, lieu_naissance, nationalite, sexe, niveau, "
                + "mention, parcours, annee_univ, adresse, cin, email, telephone, "
                + "numero_bacc, annee_bacc, statut_inscription");
        if (master())
        {
            colonnes.append(", licence, annee_licence");
        }
        int nombreColonnes = master() ? 19 : 17;
        StringBuilder marqueurs = new StringBuilder();
        for (int i = 0; i < nombreColonnes; i++)
        {
            if (i > 0)
            {
                marqueurs.append(',');
            }
            marqueurs.append('?');
        }

        String sql = "INSERT INTO " + table() + " (" + colonnes + ") VALUES (" + marqueurs + ")";
        try (Connection connexion = ConnexionBD.getConnexion();
             PreparedStatement requete = connexion.prepareStatement(sql))
        {
            int i = 1;
            chaine(requete, i++, etudiant.getNom());
            chaine(requete, i++, etudiant.getPrenom());
            requete.setObject(i++, etudiant.getDateNaissance());
            chaine(requete, i++, etudiant.getLieuNaissance());
            chaine(requete, i++, etudiant.getNationalite());
            chaine(requete, i++, etudiant.getSexe());
            chaine(requete, i++, "L1".equals(etudiant.getNiveau()) ? "L1" : "M1");
            chaine(requete, i++, etudiant.getMention());
            chaine(requete, i++, etudiant.getParcours());
            chaine(requete, i++, etudiant.getAnneeUniv());
            chaine(requete, i++, etudiant.getAdresse());
            chaine(requete, i++, etudiant.getCin());
            chaine(requete, i++, etudiant.getEmail());
            chaine(requete, i++, etudiant.getTelephone());
            chaine(requete, i++, etudiant.getNumeroBacc());
            petit(requete, i++, etudiant.getAnneeBacc());
            String statut = etudiant.getStatutInscription() == null
                    || etudiant.getStatutInscription().isBlank()
                            ? "Inscrit" : etudiant.getStatutInscription();
            chaine(requete, i++, statut);
            if (master())
            {
                chaine(requete, i++, etudiant.getLicence());
                petit(requete, i, etudiant.getAnneeLicence());
            }
            requete.executeUpdate();
        }
    }

    private static void chaine(PreparedStatement requete, int index, String valeur) throws SQLException
    {
        if (valeur == null)
        {
            requete.setNull(index, Types.VARCHAR);
        }
        else
        {
            requete.setString(index, valeur);
        }
    }

    private static void petit(PreparedStatement requete, int index, Short valeur) throws SQLException
    {
        if (valeur == null)
        {
            requete.setNull(index, Types.SMALLINT);
        }
        else
        {
            requete.setObject(index, valeur, Types.SMALLINT);
        }
    }

    private Etudiant lire(ResultSet resultat) throws SQLException
    {
        return new Etudiant(
                resultat.getInt("id"),
                resultat.getString("numero_inscription"),
                resultat.getString("nom"),
                resultat.getString("prenom"),
                resultat.getObject("date_naissance", LocalDate.class),
                resultat.getString("lieu_naissance"),
                resultat.getString("nationalite"),
                resultat.getString("sexe"),
                resultat.getString("niveau"),
                resultat.getString("mention"),
                resultat.getString("parcours"),
                resultat.getString("annee_univ"),
                resultat.getString("adresse"),
                resultat.getString("cin"),
                resultat.getString("email"),
                resultat.getString("telephone"),
                resultat.getString("numero_bacc"),
                resultat.getObject("annee_bacc", Short.class),
                resultat.getString("statut_inscription"),
                master() ? resultat.getString("licence") : null,
                master() ? resultat.getObject("annee_licence", Short.class) : null
        );
    }
}
