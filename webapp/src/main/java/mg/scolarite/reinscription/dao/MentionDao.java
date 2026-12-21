package mg.scolarite.reinscription.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;
import java.util.List;
import java.util.ArrayList;

import mg.scolarite.commun.util.ConnexionBD;
import mg.scolarite.reinscription.modele.Mention;
import mg.scolarite.reinscription.modele.Parcours;

public class MentionDao
{
    private static final String COL_MENTION = "id_mention, nom_mention";
    private static final String COL_PARCOURS = "p.id_parcours, p.nom_parcours, p.niveau, m.nom_mention";

    // Recherche d'une mention
    public Optional<Mention> search( String nomMention ) throws SQLException
    {
        String sql = "SELECT " + COL_MENTION + " FROM mention WHERE nom_mention = ?";
        Mention mention = new Mention();
        Optional<List<Parcours>> allParcours;

        try ( Connection conn = ConnexionBD.getConnexion(); PreparedStatement requete = conn.prepareStatement( sql ) )
        {
            requete.setString( 1, nomMention );
            try ( ResultSet resultat = requete.executeQuery() )
            {
                if ( resultat.next() )
                {
                    mention.setId( resultat.getInt( "id_mention" ) );
                    mention.setNomMention( resultat.getString( "nom_mention" ) );
                    
                    allParcours = searchAllParcours( nomMention );
                    if ( allParcours.isPresent() )
                    {
                        mention.setParcours( allParcours.get() );
                    }

                    return( Optional.of( mention ) );
                }
                else
                {
                    return( Optional.empty() );
                }
            }
        }
    }

    // Recherche de tous les parcours associés à une mention
    public Optional<List<Parcours>> searchAllParcours( String nomMention ) throws SQLException
    {
        List<Parcours> Listparcours = new ArrayList<>();
        Parcours parcours;
        String sql = "SELECT " + COL_PARCOURS + " FROM parcours p JOIN mention m ON p.id_mention = m.id_mention WHERE m.nom_mention = ?";

        try ( Connection conn = ConnexionBD.getConnexion(); PreparedStatement requete = conn.prepareStatement( sql ) )
        {
            requete.setString( 1, nomMention );
            try ( ResultSet resultat = requete.executeQuery() )
            {
                while ( resultat.next() )
                {
                    parcours = new Parcours();
                    parcours.setId( resultat.getInt( "id_parcours" ) );
                    parcours.setNomParcours( resultat.getString( "nom_parcours" ) );
                    parcours.setNiveau( resultat.getString( "niveau" ) );
                    parcours.setMention( resultat.getString( "nom_mention" ) );

                    Listparcours.add( parcours );
                }

                if ( Listparcours.isEmpty() )
                {
                    return( Optional.empty() );
                }
                else
                {
                    return( Optional.of( Listparcours ) );
                }
            }
        }
    }
}