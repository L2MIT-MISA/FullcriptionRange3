package mg.scolarite.commun.service;

import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.Optional;

import mg.scolarite.commun.dao.AnneeDao;
import mg.scolarite.commun.modele.AnneeUniversitaire;

/**
 * Paramètres de campagne : année active et date limite de préinscription.
 */
public class CampagneService
{
    private final AnneeDao dao;

    public CampagneService()
    {
        this(new AnneeDao());
    }

    public CampagneService(AnneeDao dao)
    {
        this.dao = dao;
    }

    public Optional<AnneeUniversitaire> anneeActive() throws SQLException
    {
        return dao.trouverActive();
    }

    public Optional<OffsetDateTime> dateLimitePreinscription() throws SQLException
    {
        return dao.trouverActive()
                .map(AnneeUniversitaire::getDateLimitePreinscription);
    }

    public boolean estPreinscriptionOuverte() throws SQLException
    {
        return estPreinscriptionOuverte(OffsetDateTime.now());
    }

    public boolean estPreinscriptionOuverte(OffsetDateTime instant) throws SQLException
    {
        return estOuverte(dateLimitePreinscription(), instant);
    }

    public static boolean estOuverte(Optional<OffsetDateTime> limite, OffsetDateTime instant)
    {
        return limite.isEmpty() || !instant.isAfter(limite.get());
    }

    public void definirDateLimite(OffsetDateTime dateLimite) throws SQLException
    {
        AnneeUniversitaire annee = dao.trouverActive()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Aucune année universitaire active."));
        if (!dao.mettreAJourDateLimite(annee.getId(), dateLimite))
        {
            throw new IllegalArgumentException("Année universitaire introuvable.");
        }
    }
}
