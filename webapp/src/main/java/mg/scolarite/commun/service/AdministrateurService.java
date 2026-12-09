package mg.scolarite.commun.service;

import java.sql.SQLException;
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
}
