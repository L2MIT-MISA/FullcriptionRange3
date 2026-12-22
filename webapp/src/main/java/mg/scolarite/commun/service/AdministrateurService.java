package mg.scolarite.commun.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import mg.scolarite.commun.dao.AdministrateurDao;
import mg.scolarite.commun.modele.Administrateur;
import mg.scolarite.commun.util.MotDePasse;

/**
 * Règles d'authentification des administrateurs.
 */
public class AdministrateurService
{
    private final AdministrateurDao dao;

    public AdministrateurService()
    {
        this(new AdministrateurDao());
    }

    public AdministrateurService(AdministrateurDao dao)
    {
        this.dao = dao;
    }

    public Optional<Administrateur> authentifier(String identifiant, String motDePasse) throws SQLException
    {
        if (identifiant == null || identifiant.isBlank()
                || motDePasse == null || motDePasse.isEmpty())
        {
            return Optional.empty();
        }

        Optional<Administrateur> trouve = dao.trouverParIdentifiant(identifiant.trim());
        if (trouve.isEmpty())
        {
            return Optional.empty();
        }

        Administrateur administrateur = trouve.get();
        if (!administrateur.isActif())
        {
            return Optional.empty();
        }

        if (!MotDePasse.verifier(motDePasse, administrateur.getMotDePasseHash()))
        {
            return Optional.empty();
        }

        return Optional.of(administrateur);
    }

    public List<Administrateur> lister() throws SQLException
    {
        List<Administrateur> administrateurs = dao.lister();
        for (Administrateur administrateur : administrateurs)
        {
            administrateur.setMotDePasseHash(null);
        }
        return administrateurs;
    }

    public Administrateur creer(String identifiant, String motDePasse, String nom,
                                String mention, boolean superAdmin) throws SQLException
    {
        String identifiantNettoye = exigerTexte(identifiant, "L'identifiant est obligatoire.");
        String nomNettoye = exigerTexte(nom, "Le nom est obligatoire.");
        String mentionNettoyee = exigerTexte(mention, "La mention est obligatoire.");
        exigerMotDePasse(motDePasse);

        if (dao.trouverParIdentifiant(identifiantNettoye).isPresent())
        {
            throw new IllegalArgumentException("Cet identifiant est déjà utilisé.");
        }

        Administrateur administrateur = new Administrateur();
        administrateur.setIdentifiant(identifiantNettoye);
        administrateur.setMotDePasseHash(MotDePasse.hacher(motDePasse));
        administrateur.setNom(nomNettoye);
        administrateur.setMention(mentionNettoyee);
        administrateur.setSuperAdmin(superAdmin);
        administrateur.setActif(true);

        dao.creer(administrateur);
        return administrateur;
    }

    public void changerActif(long id, boolean actif, long idConnecte) throws SQLException
    {
        if (!actif && id == idConnecte)
        {
            throw new IllegalArgumentException("Vous ne pouvez pas désactiver votre propre compte.");
        }

        if (!dao.mettreAJourActif(id, actif))
        {
            throw new IllegalArgumentException("Administrateur introuvable.");
        }
    }

    public void reinitialiserMotDePasse(long id, String motDePasse) throws SQLException
    {
        exigerMotDePasse(motDePasse);

        if (!dao.mettreAJourMotDePasse(id, MotDePasse.hacher(motDePasse)))
        {
            throw new IllegalArgumentException("Administrateur introuvable.");
        }
    }

    private static String exigerTexte(String valeur, String message)
    {
        if (valeur == null || valeur.isBlank())
        {
            throw new IllegalArgumentException(message);
        }
        return valeur.trim();
    }

    private static void exigerMotDePasse(String motDePasse)
    {
        if (motDePasse == null || motDePasse.length() < 8)
        {
            throw new IllegalArgumentException("Le mot de passe doit contenir au moins 8 caractères.");
        }
    }
}
