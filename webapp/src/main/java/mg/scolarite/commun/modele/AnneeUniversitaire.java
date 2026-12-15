package mg.scolarite.commun.modele;

import java.time.LocalDate;
import java.time.OffsetDateTime;

/**
 * Année universitaire, correspondant à la table {@code annee_universitaire}.
 */
public class AnneeUniversitaire
{
    private final long id;
    private final String libelle;
    private final LocalDate dateOuverture;
    private final LocalDate dateFermeture;
    private final boolean active;
    private final OffsetDateTime dateLimitePreinscription;

    public AnneeUniversitaire(long id, String libelle, LocalDate dateOuverture,
                              LocalDate dateFermeture, boolean active,
                              OffsetDateTime dateLimitePreinscription)
    {
        this.id = id;
        this.libelle = libelle;
        this.dateOuverture = dateOuverture;
        this.dateFermeture = dateFermeture;
        this.active = active;
        this.dateLimitePreinscription = dateLimitePreinscription;
    }

    public long getId()
    {
        return id;
    }

    public String getLibelle()
    {
        return libelle;
    }

    public LocalDate getDateOuverture()
    {
        return dateOuverture;
    }

    public LocalDate getDateFermeture()
    {
        return dateFermeture;
    }

    public boolean isActive()
    {
        return active;
    }

    public OffsetDateTime getDateLimitePreinscription()
    {
        return dateLimitePreinscription;
    }
}
