package mg.scolarite.inscription.dao;

import java.sql.SQLException;
import java.util.List;

import mg.scolarite.inscription.modele.Correction;

public interface CorrectionDao 
{
    void journaliser(String niveau, long dossierId, String champ, String ancienne, String nouvelle, String motif) throws SQLException;
    boolean demandeEnAttente(String niveau, long dossierId, String champ) throws SQLException;
    List<Correction> listerParDossier(String niveau, long dossierId) throws SQLException;
}
