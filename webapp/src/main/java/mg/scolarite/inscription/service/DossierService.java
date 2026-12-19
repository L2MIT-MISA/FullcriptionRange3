package mg.scolarite.inscription.service;

import java.sql.SQLException;
import java.util.List;

import mg.scolarite.inscription.modele.ChampVue;
import mg.scolarite.inscription.modele.Dossier;
import mg.scolarite.inscription.modele.Correction;

public interface DossierService {
    List<ChampVue> vues(Dossier dossier);
    List<Correction> corrections(Dossier dossier) throws SQLException;
    void corriger(Dossier dossier, String champ, String valeur, String motif) throws SQLException;
    void confirmer(Dossier dossier) throws SQLException;
    void sansCin(Dossier dossier, boolean valeur) throws SQLException;
    void exigirModifiable(Dossier dossier);
}
