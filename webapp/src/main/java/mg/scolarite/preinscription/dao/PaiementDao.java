package mg.scolarite.preinscription.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import mg.scolarite.commun.util.ConnexionBD;
import mg.scolarite.preinscription.modele.Paiement;

public class PaiementDao {

    public static final String STATUT_EN_ATTENTE = "EN_ATTENTE";
    public static final String STATUT_VERIFIE = "VERIFIE";
    public static final String STATUT_REFUSE = "REFUSE";

    private static final String COLONNES = "id, candidat_id, reference_banque, montant, devise, date_paiement, statut_verification, date_verification, code_retour";

    private Paiement lire(ResultSet rs) throws SQLException{
        Paiement p = new Paiement();

        p.setId(rs.getLong("id"));
        p.setCandidatId(rs.getLong("candidat_id"));
        p.setReferenceBanque(rs.getString("reference_banque"));
        p.setMontant(rs.getBigDecimal("montant"));
        p.setDevise(rs.getString("devise"));
        p.setDatePaiement(rs.getObject("date_paiement" , LocalDate.class ));
        p.setStatutVerification(rs.getString("statut_verification"));
        p.setDateVerification(rs.getObject("date_verification" , OffsetDateTime.class ));
        p.setCodeRetour(rs.getString("code_retour"));

        return p ;
    }

    public long insert(Paiement paiement) throws SQLException{
        String sql = "INSERT INTO paiement (candidat_id , reference_banque , montant , devise , date_paiement , code_retour) "
                   + "VALUES (?,?,?,?,?,?) RETURNING id" ;

        try(Connection cn = ConnexionBD.getConnexion() ; PreparedStatement ps = cn.prepareStatement(sql)){

            ps.setLong(1, paiement.getCandidatId());
            ps.setString(2, paiement.getReferenceBanque());
            ps.setBigDecimal(3, paiement.getMontant());
            setNullableString(ps , 4 , paiement.getDevise());
            setNullableDate(ps , 5 , paiement.getDatePaiement());
            setNullableString(ps , 6 , paiement.getCodeRetour());

            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    long id = rs.getLong("id");
                    paiement.setId(id);
                    paiement.setStatutVerification(STATUT_EN_ATTENTE);

                    return id ;
                }
                throw new SQLException("Echec de l'insertion du paiement, aucun ID retourne.");
            }
        }
    }

    public Optional<Paiement> findByReference(String reference) throws SQLException{
        String sql = "SELECT " + COLONNES + " FROM paiement WHERE reference_banque = ?" ;

        try(Connection cn = ConnexionBD.getConnexion() ; PreparedStatement ps = cn.prepareStatement(sql)){

            ps.setString(1, reference);

            try(ResultSet rs = ps.executeQuery()){
                if(!rs.next()){
                    return Optional.empty();
                }

                return Optional.of(lire(rs)) ;
            }
        }
    }

    public List<Paiement> findByCandidatId(long candidatId) throws SQLException{
        String sql = "SELECT " + COLONNES + " FROM paiement WHERE candidat_id = ? ORDER BY id" ;
        List<Paiement> paiements = new ArrayList<>();

        try(Connection cn = ConnexionBD.getConnexion() ; PreparedStatement ps = cn.prepareStatement(sql)){

            ps.setLong(1, candidatId);

            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    paiements.add(lire(rs)) ;
                }
            }
        }

        return paiements ;
    }

    public boolean updateVerification(long id , String statut , String codeRetour) throws SQLException{
        String sql = "UPDATE paiement SET statut_verification = ? , date_verification = now() , code_retour = ? WHERE id = ?" ;

        try(Connection cn = ConnexionBD.getConnexion() ; PreparedStatement ps = cn.prepareStatement(sql)){

            ps.setString(1, statut);
            setNullableString(ps , 2 , codeRetour);
            ps.setLong(3, id);

            return ps.executeUpdate() > 0 ;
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
