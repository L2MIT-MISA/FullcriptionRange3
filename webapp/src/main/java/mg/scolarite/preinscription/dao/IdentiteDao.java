package mg.scolarite.preinscription.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.util.Optional;

import mg.scolarite.commun.util.ConnexionBD;
import mg.scolarite.preinscription.modele.Identite;

public class IdentiteDao {

    private static final String COLONNES = "id, candidat_id, nom, prenom, sexe, nationalite, adresse, telephone, email, date_naissance, lieu_naissance";

    private Identite lire(ResultSet rs) throws SQLException{
        
        Identite i = new Identite();

        i.setId(rs.getLong("id"));
        i.setCandidatId(rs.getLong("candidat_id"));
        i.setNom(rs.getString("nom"));
        i.setPrenom(rs.getString("prenom"));
        i.setSexe(rs.getString("sexe"));
        i.setNationalite(rs.getString("nationalite"));
        i.setAdresse(rs.getString("adresse"));
        i.setTelephone(rs.getString("telephone"));
        i.setEmail(rs.getString("email"));
        i.setDateNaissance(rs.getObject("date_naissance" , LocalDate.class ));
        i.setLieuNaissance(rs.getString("lieu_naissance"));

        return i ;
    }

    public long insert(Identite identite) throws SQLException{
        
        String sql = "INSERT INTO identite (candidat_id , nom , prenom , sexe , nationalite , adresse , telephone , email , date_naissance , lieu_naissance) " + "VALUES (?,?,?,?,?,?,?,?,?,?) RETURNING id" ;

        try(Connection cn = ConnexionBD.getConnexion() ; PreparedStatement ps = cn.prepareStatement(sql)){

            ps.setLong(1, identite.getCandidatId());
            ps.setString(2, identite.getNom());
            ps.setString(3, identite.getPrenom());
            ps.setString(4, identite.getSexe());
            setNullableString(ps , 5 , identite.getNationalite());
            setNullableString(ps , 6 , identite.getAdresse());
            setNullableString(ps , 7 , identite.getTelephone());
            setNullableString(ps , 8 , identite.getEmail());
            setNullableDate(ps , 9 , identite.getDateNaissance());
            setNullableString(ps , 10 , identite.getLieuNaissance());

            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    long id = rs.getLong("id");
                    identite.setId(id);

                    return id ;
                }
                throw new SQLException("Echec de l'insertion de l'identite, aucun ID retourne.");
            }
        }
    }

    public Optional<Identite> findByCandidatId(long candidatId) throws SQLException{
        
        String sql = "SELECT " + COLONNES + " FROM identite WHERE candidat_id = ?" ;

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

    private void setNullableDate(PreparedStatement ps , int index , LocalDate valeur) throws SQLException{
        if(valeur == null){
            ps.setNull(index , Types.DATE);
        } else {
            ps.setObject(index , valeur);
        }
    }
}
