package mg.scolarite.preinscription.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Optional;

import mg.scolarite.commun.util.ConnexionBD;
import mg.scolarite.preinscription.modele.Baccalaureat;

public class BaccalaureatDao {

    private static final String COLONNES = "id, candidat_id, serie, numero_bac, mention, annee_obtention";

    private Baccalaureat lire(ResultSet rs) throws SQLException {
        
        Baccalaureat b = new Baccalaureat();

        b.setId(rs.getLong("id"));
        b.setCandidatId(rs.getLong("candidat_id"));
        b.setSerie(rs.getString("serie"));
        b.setNumeroBac(rs.getString("numero_bac"));
        b.setMention(rs.getString("mention"));
        b.setAnneeObtention(rs.getObject("annee_obtention" , Integer.class ));

        return b ;
    }

    public long insert(Baccalaureat baccalaureat) throws SQLException {
        
        String sql = "INSERT INTO baccalaureat (candidat_id , serie , numero_bac , mention , annee_obtention) " + "VALUES (?,?,?,?,?) RETURNING id" ;

        try(Connection cn = ConnexionBD.getConnexion() ; PreparedStatement ps = cn.prepareStatement(sql)){
            ps.setLong(1, baccalaureat.getCandidatId());
            setNullableString(ps , 2 , baccalaureat.getSerie());
            setNullableString(ps , 3 , baccalaureat.getNumeroBac());
            setNullableString(ps , 4 , baccalaureat.getMention());
            setNullableEntier(ps , 5 , baccalaureat.getAnneeObtention());

            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    long id = rs.getLong("id");
                    baccalaureat.setId(id);

                    return id ;
                }
                throw new SQLException("Echec de l'insertion du baccalaureat, aucun ID retourne.");
            }
        }
    }

    public Optional<Baccalaureat> findByCandidatId(long candidatId) throws SQLException{
        String sql = "SELECT " + COLONNES + " FROM baccalaureat WHERE candidat_id = ?" ;

        try(Connection cn = ConnexionBD.getConnexion() ; PreparedStatement ps = cn.prepareStatement(sql)){

            ps.setLong(1, candidatId);

            try(ResultSet rs = ps.executeQuery()){
                if(!rs.next()){
                    return Optional.empty();
                }

                return Optional.of(lire(rs)) ;
            }
        }
    }

    private void setNullableString(PreparedStatement ps , int index , String valeur) throws SQLException{
        if(valeur == null){
            ps.setNull(index , Types.VARCHAR);
        } else {
            ps.setString(index , valeur);
        }
    }

    private void setNullableEntier(PreparedStatement ps , int index , Integer valeur) throws SQLException{
        if(valeur == null){
            ps.setNull(index , Types.INTEGER);
        } else {
            ps.setInt(index , valeur);
        }
    }
}
