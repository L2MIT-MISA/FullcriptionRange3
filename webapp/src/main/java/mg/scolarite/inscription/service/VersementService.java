package mg.scolarite.inscription.service;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import mg.scolarite.inscription.modele.Dossier;
import mg.scolarite.inscription.modele.Versement;

public interface VersementService 
{
    List<Versement> versements(Dossier dossier) throws SQLException;
    void ajouter(Dossier dossier, String reference, String montant) throws SQLException;
    void supprimer(Dossier dossier, long id) throws SQLException;
    BigDecimal total(List<Versement> versements);
    boolean termine(List<Versement> versements);
}