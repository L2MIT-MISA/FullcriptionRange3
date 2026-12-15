package mg.scolarite.preinscription.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import mg.scolarite.commun.util.ConnexionBD;
import mg.scolarite.preinscription.modele.ConseilFormation;

public class ConseilFormationDao {

    private static final String COLONNES = "id, candidat_id, formation_id, motif, date_conseil";

    private ConseilFormation lire(ResultSet rs) throws SQLException{
        ConseilFormation c = new ConseilFormation();

        c.setId(rs.getLong("id"));
        c.setCandidatId(rs.getLong("candidat_id"));
        c.setFormationId(rs.getLong("formation_id"));
        c.setMotif(rs.getString("motif"));
        c.setDateConseil(rs.getObject("date_conseil" , OffsetDateTime.class ));

        return c ;
    }

    public long insert(ConseilFormation conseil) throws SQLException{
        
        String sql = "INSERT INTO conseil_formation (candidat_id , formation_id , motif) " + "VALUES (?,?,?) RETURNING id" ;
        
        try(Connection cn = ConnexionBD.getConnexion() ; PreparedStatement ps = cn.prepareStatement(sql)){

            ps.setLong(1, conseil.getCandidatId());
            ps.setLong(2, conseil.getFormationId());
            setNullableString(ps , 3 , conseil.getMotif());

            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    long id = rs.getLong("id");
                    conseil.setId(id);

                    return id ;
                }
                throw new SQLException("Echec de l'insertion du conseil de formation, aucun ID retourne.");
            }
        }
    }

    public Optional<ConseilFormation> findByCandidatIdAndFormationId(long candidatId , long formationId) throws SQLException{
        
        String sql = "SELECT " + COLONNES + " FROM conseil_formation WHERE candidat_id = ? AND formation_id = ?" ;

        try(Connection cn = ConnexionBD.getConnexion() ; PreparedStatement ps = cn.prepareStatement(sql)){

            ps.setLong(1, candidatId);
            ps.setLong(2, formationId);

            try(ResultSet rs = ps.executeQuery()){
                if(!rs.next()){
                    return Optional.empty();
                }

                return Optional.of(lire(rs)) ;
            }
        }
    }

    public List<ConseilFormation> findByCandidatId(long candidatId) throws SQLException{
        
        String sql = "SELECT " + COLONNES + " FROM conseil_formation WHERE candidat_id = ? ORDER BY date_conseil" ;
        List<ConseilFormation> conseils = new ArrayList<>();

        try(Connection cn = ConnexionBD.getConnexion() ; PreparedStatement ps = cn.prepareStatement(sql)){

            ps.setLong(1, candidatId);

            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    conseils.add(lire(rs)) ;
                }
            }
        }

        return conseils ;
    }

    private void setNullableString(PreparedStatement ps , int index , String valeur) throws SQLException{
        if(valeur == null){
            ps.setNull(index , Types.VARCHAR);
        } else {
            ps.setString(index , valeur);
        }
    }
}
