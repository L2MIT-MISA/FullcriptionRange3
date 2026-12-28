package mg.scolarite.inscription.dao;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import mg.scolarite.inscription.modele.Versement;

public interface VersementDao 
{
    List<Versement> lister(String niveau, long dossierId) throws SQLException;
    boolean referenceExiste(String niveau, long dossierId, String reference) throws SQLException;
    void ajouter(String niveau, long dossierId, String reference, BigDecimal montant) throws SQLException;
    void supprimer(String niveau, long dossierId, long id) throws SQLException;
}
