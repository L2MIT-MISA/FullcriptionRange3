package mg.scolarite.reinscription.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import mg.scolarite.commun.util.ConnexionBD;
import mg.scolarite.reinscription.modele.Etudiant;

// Classe responsable de l'accès aux données pour les étudiants.
public class EtudiantDao 
{
    private static final String COLONNES = "id, matricule, nom, prenom, sexe, date_naissance, lieu_naissance, cin, email, num_telephone, adresse, annee, decision, niveau";

    // Recherche d'un étudiant
    public Optional<Etudiant> search (String matricule) throws SQLException 
    {
        String sql = "SELECT " + COLONNES + " FROM etudiant WHERE matricule = ?";

        try (Connection connexion = ConnexionBD.getConnexion();PreparedStatement requete = connexion.prepareStatement(sql)) 
        {
            requete.setString(1, matricule);
            try (ResultSet resultat = requete.executeQuery()) 
            {
                if (!resultat.next()) 
                {
                    return Optional.empty();
                }
                return Optional.of(read(resultat));
            }
        }
    }

    // Crée un objet Etudiant à partir des données d'un ResultSet
    private Etudiant read(ResultSet resultat) throws SQLException 
    {
        Etudiant etudiant = new Etudiant
        (
                resultat.getInt("id"),
                resultat.getString("matricule"),
                resultat.getString("nom"),
                resultat.getString("prenom"),
                resultat.getString("sexe"),
                resultat.getString("date_naissance"),
                resultat.getString("lieu_naissance"),
                resultat.getString("cin"),
                resultat.getString("email"),
                resultat.getString("num_telephone"),
                resultat.getString("adresse"),
                resultat.getString("annee"),
                resultat.getString("decision"),
                resultat.getString("niveau")
        );

        return etudiant;
    }
}
