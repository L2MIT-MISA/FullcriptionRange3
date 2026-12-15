package mg.scolarite.commun.service;

import java.sql.SQLException;
import java.util.List;

import mg.scolarite.commun.dao.EtudiantAdminDao;
import mg.scolarite.commun.modele.Administrateur;
import mg.scolarite.commun.modele.EtudiantInscrit;
import mg.scolarite.commun.modele.EtudiantReinscription;

/**
 * Règles d'accès et de suppression des étudiants par l'administration.
 */
public class EtudiantAdminService
{
    private final EtudiantAdminDao dao;

    public EtudiantAdminService()
    {
        this(new EtudiantAdminDao());
    }

    public EtudiantAdminService(EtudiantAdminDao dao)
    {
        this.dao = dao;
    }

    public List<EtudiantInscrit> listerInscrits(Administrateur connecte, String niveau,
                                                  String mention, String recherche)
            throws SQLException
    {
        String niveauValide = AdminSupport.exigerNiveau(niveau);
        String mentionFiltre = connecte.isSuperAdmin()
                ? AdminSupport.texte(mention)
                : AdminSupport.mentionCompte(connecte);
        return dao.listerInscrits(niveauValide, mentionFiltre, AdminSupport.texte(recherche));
    }

    public EtudiantInscrit trouverInscrit(Administrateur connecte, String niveau, long id)
            throws SQLException
    {
        String niveauValide = AdminSupport.exigerNiveau(niveau);
        EtudiantInscrit etudiant = dao.trouverInscrit(niveauValide, id)
                .orElseThrow(() -> new IllegalArgumentException("Étudiant introuvable."));
        AdminSupport.verifierMention(connecte, etudiant.getMention());
        return etudiant;
    }

    public void supprimerInscrit(Administrateur connecte, String niveau, long id)
            throws SQLException
    {
        EtudiantInscrit etudiant = trouverInscrit(connecte, niveau, id);
        if (!dao.supprimerInscrit(niveau, etudiant.getId()))
        {
            throw new IllegalArgumentException("Étudiant introuvable.");
        }
    }

    public List<EtudiantReinscription> listerEtudiantsReinscription(Administrateur connecte,
                                                                     String recherche)
            throws SQLException
    {
        AdminSupport.verifierSuperAdmin(connecte);
        return dao.listerEtudiantsReinscription(AdminSupport.texte(recherche));
    }

    public EtudiantReinscription trouverEtudiantReinscription(Administrateur connecte, long id)
            throws SQLException
    {
        AdminSupport.verifierSuperAdmin(connecte);
        return dao.trouverEtudiantReinscription(id)
                .orElseThrow(() -> new IllegalArgumentException("Étudiant introuvable."));
    }

    public void supprimerEtudiantReinscription(Administrateur connecte, long id)
            throws SQLException
    {
        AdminSupport.verifierSuperAdmin(connecte);
        if (!dao.supprimerEtudiantReinscription(id))
        {
            throw new IllegalArgumentException("Étudiant introuvable.");
        }
    }
}
