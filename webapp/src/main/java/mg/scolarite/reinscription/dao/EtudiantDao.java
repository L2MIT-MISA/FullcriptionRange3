package mg.scolarite.reinscription.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import mg.scolarite.commun.util.ConnexionBD;
import mg.scolarite.reinscription.modele.Etudiant;
import mg.scolarite.reinscription.modele.Mention;
import mg.scolarite.reinscription.modele.Parcours;

// Classe responsable de l'accès aux données pour les étudiants.
public class EtudiantDao 
{
    private static final String COLONNES = "e.id, e.matricule, e.nom, e.prenom, e.sexe, e.date_naissance, e.lieu_naissance, e.cin, e.email, e.num_telephone, e.adresse, e.annee, e.decision, e.niveau, p.nom_parcours, m.nom_mention";

    // Recherche d'un étudiant
    public Optional<Etudiant> search ( String matricule ) throws SQLException 
    {
        String sql = "SELECT " + COLONNES + " FROM etudiant e LEFT JOIN parcours p ON e.id_parcours = p.id_parcours LEFT JOIN mention m ON p.id_mention = m.id_mention WHERE e.matricule = ?";

        try ( Connection connexion = ConnexionBD.getConnexion(); PreparedStatement requete = connexion.prepareStatement( sql ) )
        {
            requete.setString( 1, matricule );

            try ( ResultSet resultat = requete.executeQuery() )
            {
                if ( !resultat.next() ) 
                {
                    return( Optional.empty() );
                }
                return( Optional.of( read( resultat ) ) );
            }
        }
    }

    // Crée un objet Etudiant à partir des données d'un ResultSet
    private Etudiant read( ResultSet resultat ) throws SQLException 
    {
        Etudiant etudiant = new Etudiant();
        MentionDao mentionDao = new MentionDao();
        ParcoursDao parcoursDao = new ParcoursDao();
        Optional<Mention> mention;
        Optional<Parcours> parcours;
        
        etudiant.setId( resultat.getInt( "id" ) );
        etudiant.setMatricule( resultat.getString( "matricule" ) );
        etudiant.setNom( resultat.getString( "nom" ) );
        etudiant.setPrenom( resultat.getString( "prenom" ) );
        etudiant.setSexe( resultat.getString( "sexe" ) );
        etudiant.setDateNaissance( resultat.getDate( "date_naissance").toLocalDate() );
        etudiant.setLieuNaissance( resultat.getString( "lieu_naissance" ) );
        etudiant.setCin( resultat.getString( "cin" ) );
        etudiant.setEmail( resultat.getString( "email" ) );
        etudiant.setNumTel( resultat.getString( "num_telephone" ) );
        etudiant.setAdresse( resultat.getString( "adresse" ) );
        etudiant.setAnnee( resultat.getString( "annee" ) );
        etudiant.setDecision( resultat.getString( "decision" ) );
        etudiant.setNiveau( resultat.getString( "niveau" ) );
        
        mention = mentionDao.search( resultat.getString( "nom_mention" ) );
        if ( mention.isPresent() )
        {
            etudiant.setMention( mention.get() );
        }

        parcours = parcoursDao.search( resultat.getString( "nom_parcours" ), resultat.getString( "nom_mention" ), resultat.getString( "niveau" ) );
        if ( parcours.isPresent() )
        {
            etudiant.setParcours( parcours.get() );
        }

        return( etudiant );
    }
}
