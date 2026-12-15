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
        String niveauFiltre = normaliserNiveauFiltre(niveau);
        String mentionFiltre = connecte.isSuperAdmin()
                ? texte(mention)
                : exigerMentionCompte(connecte);
        return dao.lister(niveauFiltre, mentionFiltre, texte(parcours), texte(recherche));
    }

    public void ajouter(Administrateur connecte, String numeroBacc, String niveau, String nom,
                        String prenom, String mention, String parcours, boolean admis)
            throws SQLException
    {
        String numero = exigerTexte(numeroBacc, "Le numéro de baccalauréat est obligatoire.");
        if (numero.length() > 50)
        {
            throw new IllegalArgumentException("Le numéro de baccalauréat est trop long.");
        }
        String niveauValide = exigerNiveau(niveau);
        String mentionValide = connecte.isSuperAdmin()
                ? exigerTexte(mention, "La mention est obligatoire.")
                : exigerMentionCompte(connecte);
        if (mentionValide.length() > 100)
        {
            throw new IllegalArgumentException("La mention est trop longue.");
        }
        String parcoursValide = exigerTexte(parcours, "Le parcours est obligatoire.");
        if (parcoursValide.length() > 150)
        {
            throw new IllegalArgumentException("Le parcours est trop long.");
        }
        String nomValide = texte(nom);
        String prenomValide = texte(prenom);
        if ((nomValide != null && nomValide.length() > 100)
                || (prenomValide != null && prenomValide.length() > 150))
        {
            throw new IllegalArgumentException("Le nom ou le prénom est trop long.");
        }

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
        String numero = exigerTexte(numeroBacc, "Le numéro de baccalauréat est obligatoire.");
        String niveauValide = exigerNiveau(niveau);
        String mentionValide = exigerTexte(mention, "La mention est obligatoire.");
        String parcoursValide = exigerTexte(parcours, "Le parcours est obligatoire.");
        verifierMention(connecte, mentionValide);
        return new String[] { numero, niveauValide, mentionValide, parcoursValide };
    }

    private static void verifierMention(Administrateur connecte, String mention)
    {
        if (!connecte.isSuperAdmin() && !exigerMentionCompte(connecte).equals(mention))
        {
            throw new IllegalArgumentException("Action non autorisée sur une autre mention.");
        }
    }

    private static String normaliserNiveauFiltre(String niveau)
    {
        String valeur = texte(niveau);
        if (valeur == null)
        {
            return null;
        }
        return exigerNiveau(valeur);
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

    private static String exigerMentionCompte(Administrateur connecte)
    {
        String mention = texte(connecte.getMention());
        if (mention == null)
        {
            throw new IllegalArgumentException("Votre compte n'est associé à aucune mention.");
        }
        return mention;
    }

    private static String exigerTexte(String valeur, String message)
    {
        String resultat = texte(valeur);
        if (resultat == null)
        {
            throw new IllegalArgumentException(message);
        }
        return resultat;
    }

    private static String texte(String valeur)
    {
        return valeur == null || valeur.isBlank() ? null : valeur.trim();
    }
}
