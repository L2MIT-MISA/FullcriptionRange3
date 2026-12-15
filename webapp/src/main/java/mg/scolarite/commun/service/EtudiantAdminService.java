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
        String niveauValide = exigerNiveau(niveau);
        String mentionFiltre = connecte.isSuperAdmin()
                ? texte(mention)
                : exigerMentionCompte(connecte);
        return dao.listerInscrits(niveauValide, mentionFiltre, texte(recherche));
    }

    public EtudiantInscrit trouverInscrit(Administrateur connecte, String niveau, long id)
            throws SQLException
    {
        String niveauValide = exigerNiveau(niveau);
        EtudiantInscrit etudiant = dao.trouverInscrit(niveauValide, id)
                .orElseThrow(() -> new IllegalArgumentException("Étudiant introuvable."));
        verifierMention(connecte, etudiant.getMention());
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
        verifierSuperAdmin(connecte);
        return dao.listerEtudiantsReinscription(texte(recherche));
    }

    public EtudiantReinscription trouverEtudiantReinscription(Administrateur connecte, long id)
            throws SQLException
    {
        verifierSuperAdmin(connecte);
        return dao.trouverEtudiantReinscription(id)
                .orElseThrow(() -> new IllegalArgumentException("Étudiant introuvable."));
    }

    public void supprimerEtudiantReinscription(Administrateur connecte, long id)
            throws SQLException
    {
        verifierSuperAdmin(connecte);
        if (!dao.supprimerEtudiantReinscription(id))
        {
            throw new IllegalArgumentException("Étudiant introuvable.");
        }
    }

    private static void verifierSuperAdmin(Administrateur connecte)
    {
        if (!connecte.isSuperAdmin())
        {
            throw new IllegalArgumentException(
                    "Action réservée au super administrateur.");
        }
    }

    private static void verifierMention(Administrateur connecte, String mention)
    {
        if (!connecte.isSuperAdmin()
                && !exigerMentionCompte(connecte).equals(mention))
        {
            throw new IllegalArgumentException("Action non autorisée sur une autre mention.");
        }
    }

    private static String exigerMentionCompte(Administrateur connecte)
    {
        String mention = texte(connecte.getMention());
        if (mention == null)
        {
            throw new IllegalArgumentException("Votre compte n'est associé à aucune mention.");
        }
        return mention;
    }

    private static String exigerNiveau(String niveau)
    {
        String valeur = texte(niveau);
        if (!"L1".equals(valeur) && !"M1".equals(valeur))
        {
            throw new IllegalArgumentException("Le niveau doit être L1 ou M1.");
        }
        return valeur;
    }

    private static String texte(String valeur)
    {
        return valeur == null || valeur.isBlank() ? null : valeur.trim();
    }
}
