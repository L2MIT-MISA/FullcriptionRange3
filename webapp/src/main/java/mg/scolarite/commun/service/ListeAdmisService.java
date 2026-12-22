package mg.scolarite.commun.service;

import java.sql.SQLException;
import java.util.List;

import mg.scolarite.commun.dao.ListeAdmisDao;
import mg.scolarite.commun.modele.Administrateur;
import mg.scolarite.commun.modele.EtudiantAutorise;

/**
 * Règles métier de la liste des étudiants autorisés à l'inscription.
 */
public class ListeAdmisService
{
    private final ListeAdmisDao dao;

    public ListeAdmisService()
    {
        this(new ListeAdmisDao());
    }

    public ListeAdmisService(ListeAdmisDao dao)
    {
        this.dao = dao;
    }

    public List<EtudiantAutorise> lister(Administrateur connecte, String niveau, String mention,
                                         String parcours, String recherche) throws SQLException
    {
        String niveauFiltre = AdminSupport.texte(niveau);
        if (niveauFiltre != null)
        {
            niveauFiltre = AdminSupport.exigerNiveau(niveauFiltre);
        }
        String mentionFiltre = connecte.isSuperAdmin()
                ? AdminSupport.texte(mention)
                : AdminSupport.mentionCompte(connecte);
        return dao.lister(niveauFiltre, mentionFiltre, AdminSupport.texte(parcours),
                AdminSupport.texte(recherche));
    }

    public void ajouter(Administrateur connecte, String numeroBacc, String niveau, String nom,
                        String prenom, String mention, String parcours, boolean admis)
            throws SQLException
    {
        String numero = AdminSupport.exigerTexte(numeroBacc,
                "Le numéro de baccalauréat est obligatoire.");
        AdminSupport.exigerLongueur(numero, 50, "Le numéro de baccalauréat est trop long.");
        String niveauValide = AdminSupport.exigerNiveau(niveau);
        String mentionValide = connecte.isSuperAdmin()
                ? AdminSupport.exigerTexte(mention, "La mention est obligatoire.")
                : AdminSupport.mentionCompte(connecte);
        AdminSupport.exigerLongueur(mentionValide, 100, "La mention est trop longue.");
        String parcoursValide = AdminSupport.exigerTexte(parcours,
                "Le parcours est obligatoire.");
        AdminSupport.exigerLongueur(parcoursValide, 150, "Le parcours est trop long.");
        String nomValide = AdminSupport.texte(nom);
        String prenomValide = AdminSupport.texte(prenom);
        AdminSupport.exigerLongueur(nomValide, 100, "Le nom ou le prénom est trop long.");
        AdminSupport.exigerLongueur(prenomValide, 150, "Le nom ou le prénom est trop long.");

        if (dao.existe(numero, niveauValide, mentionValide, parcoursValide))
        {
            throw new IllegalArgumentException(
                    "Un étudiant autorisé avec ces informations existe déjà.");
        }

        dao.ajouter(new EtudiantAutorise(numero, niveauValide, nomValide, prenomValide,
                mentionValide, parcoursValide, admis));
    }

    public void supprimer(Administrateur connecte, String numeroBacc, String niveau,
                          String mention, String parcours) throws SQLException
    {
        String[] cle = cle(connecte, numeroBacc, niveau, mention, parcours);
        if (!dao.supprimer(cle[0], cle[1], cle[2], cle[3]))
        {
            throw new IllegalArgumentException("Étudiant autorisé introuvable.");
        }
    }

    public void basculer(Administrateur connecte, String numeroBacc, String niveau,
                         String mention, String parcours) throws SQLException
    {
        String[] cle = cle(connecte, numeroBacc, niveau, mention, parcours);
        if (!dao.basculerAdmis(cle[0], cle[1], cle[2], cle[3]))
        {
            throw new IllegalArgumentException("Étudiant autorisé introuvable.");
        }
    }

    private String[] cle(Administrateur connecte, String numeroBacc, String niveau,
                         String mention, String parcours)
    {
        String numero = AdminSupport.exigerTexte(numeroBacc,
                "Le numéro de baccalauréat est obligatoire.");
        String niveauValide = AdminSupport.exigerNiveau(niveau);
        String mentionValide = AdminSupport.exigerTexte(mention, "La mention est obligatoire.");
        String parcoursValide = AdminSupport.exigerTexte(parcours,
                "Le parcours est obligatoire.");
        AdminSupport.verifierMention(connecte, mentionValide);
        return new String[] { numero, niveauValide, mentionValide, parcoursValide };
    }
}
