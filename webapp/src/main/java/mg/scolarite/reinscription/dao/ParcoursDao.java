package mg.scolarite.reinscription.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import mg.scolarite.commun.util.ConnexionBD;
import mg.scolarite.reinscription.modele.Parcours;

public class ParcoursDao 
{
    private static final String COLONNES = "p.id_parcours, p.nom_parcours, p.niveau, m.nom_mention";

    // Recherche d'un parcours d'un mention e d'un niveau donné
    public Optional<Parcours> search( String nomParcours, String nomMention, String niveau ) throws SQLException
    {
        Parcours parcours = new Parcours();
        String sql = "SELECT " + COLONNES + " FROM parcours p JOIN mention m ON p.id_mention = m.id_mention WHERE p.nom_parcours = ? AND m.nom_mention = ? AND p.niveau = ?";

        try ( Connection connexion = ConnexionBD.getConnexion(); PreparedStatement requete = connexion.prepareStatement( sql ) )
        {
            requete.setString( 1, nomParcours );
            requete.setString( 2, nomMention );
            requete.setString( 3, niveau );

            try ( ResultSet resultat = requete.executeQuery() )
            {
                if ( resultat.next() )
                {
                    parcours.setId( resultat.getInt( "id_parcours" ) );
                    parcours.setNomParcours( resultat.getString( "nom_parcours" ) );
                    parcours.setNiveau( resultat.getString( "niveau" ) );
                    parcours.setMention( resultat.getString( "nom_mention" ) );

                    return( Optional.of( parcours ) );
                }
                else
                {
                    return( Optional.empty() );
                }
            }
        }
    }
}
