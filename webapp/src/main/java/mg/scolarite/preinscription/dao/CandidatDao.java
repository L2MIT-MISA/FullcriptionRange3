package mg.scolarite.preinscription.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import mg.scolarite.commun.util.ConnexionBD;
import mg.scolarite.preinscription.modele.Candidat;

public class CandidatDao {
    
    public static final String STATUT_EN_ATTENTE = "EN_ATTENTE";
    public static final String STATUT_VALIDE = "VALIDE";
    public static final String STATUT_CONSEILLE = "CONSEILLE";
    public static final String STATUT_REJETE = "REJETE";

    private static final String COLONNES = "id, numero_preinscription, annee_universitaire_id, formation_id, statut, date_creation, date_traitement";
    private static final String COLONNES_C = "c.id, c.numero_preinscription, c.annee_universitaire_id, c.formation_id, c.statut, c.date_creation, c.date_traitement";

    private Candidat lire(ResultSet rs) throws SQLException {
        Candidat c = new Candidat();

        c.setId(rs.getLong("id"));
        c.setNumeroPreinscription(rs.getString("numero_preinscription"));
        c.setAnneeUniversitaireId(rs.getLong("annee_universitaire_id"));     
        c.setFormationId(rs.getLong("formation_id"));
        c.setStatut(rs.getString("statut"));
        c.setDateCreation(rs.getObject("date_creation" , OffsetDateTime.class ));
        c.setDateTraitement(rs.getObject("date_traitement" , OffsetDateTime.class ));

        return c ;
    }

    public long insert(Candidat candidat) throws SQLException{
        String sql = "INSERT INTO candidat (annee_universitaire_id , formation_id , statut) " + "VALUES (?,?,?) RETURNING id" ;
    
        try (Connection cn = ConnexionBD.getConnexion() ; PreparedStatement ps = cn.prepareStatement(sql)){
                
            ps.setLong(1, candidat.getAnneeUniversitaireId());
            ps.setLong(2, candidat.getFormationId());
            ps.setString(3, candidat.getStatut());

            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    long id = rs.getLong("id");
                    candidat.setId(id);

                    return id ;
                }
                throw new SQLException("Echec de l'insertion du candidat, aucun ID retourne.");
            }
        }
    }

    public Optional<Candidat> findById(long id) throws SQLException{
        String sql = "SELECT " + COLONNES + " FROM candidat WHERE id = ?";
        
        try (Connection cn = ConnexionBD.getConnexion();PreparedStatement ps = cn.prepareStatement(sql)){
            
            ps.setLong(1, id);

            try(ResultSet rs = ps.executeQuery()){
                if(!rs.next()){
                    return Optional.empty();
                }

                return Optional.of(lire(rs));
            }
        }
    }

    public Optional<Candidat> findByNumero(String numero) throws SQLException {
        
        String sql = "SELECT " + COLONNES + " FROM  candidat WHERE numero_preinscription = ?" ;
        
        try(Connection cn = ConnexionBD.getConnexion() ; PreparedStatement ps = cn.prepareStatement(sql)){
            
            ps.setString(1, numero);

            try(ResultSet rs = ps.executeQuery()){
                if(!rs.next()){
                    return Optional.empty();
                }
                return Optional.of(lire(rs)) ;
            }
        }
        
    }

    public boolean updateStatut(long id , String statut) throws SQLException {
        
        String sql = "UPDATE candidat SET statut = ? , date_traitement = now() WHERE id = ?" ;

        try(Connection cn = ConnexionBD.getConnexion() ; PreparedStatement ps = cn.prepareStatement(sql)){

            ps.setString(1, statut);
            ps.setLong(2, id);

            return ps.executeUpdate() > 0 ;
        }
    }

    public List<Candidat> findByStatut(String statut) throws SQLException {
        
        String sql = "SELECT " + COLONNES + " FROM candidat WHERE statut = ?" ;
        List<Candidat> candidats = new ArrayList<>();

        try(Connection cn = ConnexionBD.getConnexion() ; PreparedStatement ps = cn.prepareStatement(sql)){

            ps.setString(1, statut);

            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    candidats.add(lire(rs)) ;
                }
            }
        }

        return candidats ;
    }

    public List<Candidat> findByMention(String mention) throws SQLException{
        
        String sql = "SELECT " + COLONNES_C + " FROM candidat c " + "JOIN formation f ON f.id = c.formation_id WHERE f.mention = ?" ;
        List<Candidat> candidats = new ArrayList<>();

        try(Connection cn = ConnexionBD.getConnexion() ; PreparedStatement ps = cn.prepareStatement(sql)){

            ps.setString(1, mention);

            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    candidats.add(lire(rs)) ;
                }
            }
        }
        
        return candidats ;
    }
}
