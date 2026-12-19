package mg.scolarite.preinscription.modele;

import java.time.OffsetDateTime;

public class ConseilFormation{

    private Long id;
    private Long candidatId;
    private Long formationId;
    private String motif;
    private OffsetDateTime dateConseil;

    public ConseilFormation(){}

    public ConseilFormation(Long candidatId , Long formationId , String motif , OffsetDateTime dateConseil ){
        this.candidatId = candidatId;
        this.formationId = formationId;
        this.dateConseil = dateConseil;
        this.motif = motif;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCandidatId() {
        return candidatId;
    }

    public void setCandidatId(Long candidatId) {
        this.candidatId = candidatId;
    }

    public Long getFormationId() {
        return formationId;
    }

    public void setFormationId(Long formationId) {
        this.formationId = formationId;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public OffsetDateTime getDateConseil() {
        return dateConseil;
    }

    public void setDateConseil(OffsetDateTime dateConseil) {
        this.dateConseil = dateConseil;
    }
}