package mg.scolarite.preinscription.modele;

import java.time.OffsetDateTime;

public class Candidat
{

    private Long id;
    private String numeroPreinscription;
    private Long anneeUniversitaireId;
    private Long formationId;
    private String statut;
    private OffsetDateTime dateCreation;
    private OffsetDateTime dateTraitement;

    public Candidat()
    {};

    public Candidat(String numeroPreinscription, Long anneeUniversitaireId, Long formationId, String statut)
    {
        this.numeroPreinscription = numeroPreinscription;
        this.anneeUniversitaireId = anneeUniversitaireId;
        this.formationId = formationId;
        this.statut = statut;
    }

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public String getNumeroPreinscription()
    {
        return numeroPreinscription;
    }

    public void setNumeroPreinscription(String numeroPreinscription)
    {
        this.numeroPreinscription = numeroPreinscription;
    }

    public Long getAnneeUniversitaireId()
    {
        return anneeUniversitaireId;
    }

    public void setAnneeUniversitaireId(Long anneeUniversitaireId)
    {
        this.anneeUniversitaireId = anneeUniversitaireId;
    }

    public Long getFormationId() {
        return formationId;
    }

    public void setFormationId(Long formationId)
    {
        this.formationId = formationId;
    }

    public String getStatut()
    {
        return statut;
    }

    public void setStatut(String statut)
    {
        this.statut = statut;
    }

    public OffsetDateTime getDateCreation()
    {
        return dateCreation;
    }

    public void setDateCreation(OffsetDateTime dateCreation)
    {
        this.dateCreation = dateCreation;
    }

    public OffsetDateTime getDateTraitement()
    {
        return dateTraitement;
    }

    public void setDateTraitement(OffsetDateTime dateTraitement)
    {
        this.dateTraitement = dateTraitement;
    }

}
