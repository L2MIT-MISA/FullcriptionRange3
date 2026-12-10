package mg.scolarite.inscription.admin.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import mg.scolarite.inscription.admin.config.DatabaseConnection;
import mg.scolarite.inscription.admin.modele.Etudiant;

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
        
        try (Connection connexion = DatabaseConnection.getConnection();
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
        
        try (Connection connexion = DatabaseConnection.getConnection();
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

    
    protected boolean supprimer(int id) throws SQLException
    {
        String sql = "DELETE FROM " + table() + " WHERE id = ?";
        try (Connection connexion = DatabaseConnection.getConnection();
             PreparedStatement requete = connexion.prepareStatement(sql))
        {
            requete.setInt(1, id);
            return requete.executeUpdate() > 0;
        }
    }

    
    protected void inserer(Etudiant etudiant) throws SQLException
    {
        
        String colonnes = "nom, prenom, date_naissance, lieu_naissance, nationalite, sexe, "
                + "mention, parcours, annee_univ, adresse, cin, email, telephone, "
                + "numero_bacc, annee_bacc, statut_inscription";
        if (master())
        {
            
            colonnes += ", licence, annee_licence";
        }

        String sql = "INSERT INTO " + table() + " (" + colonnes + ") VALUES ("
                
                + (master() ? "?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?" : "?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?")
                + ")";

        try (Connection connexion = DatabaseConnection.getConnection();
             PreparedStatement requete = connexion.prepareStatement(sql))
        {
            
            int i = 1;
            requete.setString(i++, etudiant.getNom());
            requete.setString(i++, etudiant.getPrenom());
            requete.setObject(i++, etudiant.getDateNaissance());
            requete.setString(i++, etudiant.getLieuNaissance());
            requete.setString(i++, etudiant.getNationalite());
            requete.setString(i++, etudiant.getSexe());
            requete.setString(i++, etudiant.getMention());
            requete.setString(i++, etudiant.getParcours());
            requete.setString(i++, etudiant.getAnneeUniv());
            requete.setString(i++, etudiant.getAdresse());
            requete.setString(i++, etudiant.getCin());
            requete.setString(i++, etudiant.getEmail());
            requete.setString(i++, etudiant.getTelephone());
            requete.setString(i++, etudiant.getNumeroBacc());
            
            requete.setObject(i++, etudiant.getAnneeBacc(), Types.SMALLINT);
            
            String statut = etudiant.getStatutInscription() == null
                    || etudiant.getStatutInscription().isBlank()
                            ? "Inscrit" : etudiant.getStatutInscription();
            requete.setString(i++, statut);
            if (master())
            {
                
                requete.setString(i++, etudiant.getLicence());
                requete.setObject(i, etudiant.getAnneeLicence(), Types.SMALLINT);
            }
            requete.executeUpdate();
        }
    }

    
    private Etudiant lire(ResultSet resultat) throws SQLException
    {
        Etudiant etudiant = new Etudiant(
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
        return etudiant;
    }
}
