package mg.scolarite.preinscription.modele;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

public class Paiement{

    private Long id;
    private Long candidatId;
    private String referenceBanque;
    private BigDecimal montant;
    private String devise;
    private LocalDate datePaiement;
    private String statutVerification;
    private OffsetDateTime dateVerification;
    private String codeRetour;

    public Paiement(){}

    public Paiement(Long candidatId , String referenceBanque , BigDecimal montant , String devise , LocalDate datePaiement , String statutVerification , String codeRetour){
        this.candidatId = candidatId;
        this.referenceBanque = referenceBanque;
        this.montant = montant;
        this.devise = devise;
        this.datePaiement = datePaiement;
        this.statutVerification = statutVerification;
        this.codeRetour = codeRetour;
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

    public String getReferenceBanque() {
        return referenceBanque;
    }

    public void setReferenceBanque(String referenceBanque) {
        this.referenceBanque = referenceBanque;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public void setMontant(BigDecimal montant) {
        this.montant = montant;
    }

    public String getDevise() {
        return devise;
    }

    public void setDevise(String devise) {
        this.devise = devise;
    }

    public LocalDate getDatePaiement() {
        return datePaiement;
    }

    public void setDatePaiement(LocalDate datePaiement) {
        this.datePaiement = datePaiement;
    }

    public String getStatutVerification() {
        return statutVerification;
    }

    public void setStatutVerification(String statutVerification) {
        this.statutVerification = statutVerification;
    }

    public OffsetDateTime getDateVerification() {
        return dateVerification;
    }

    public void setDateVerification(OffsetDateTime dateVerification) {
        this.dateVerification = dateVerification;
    }

    public String getCodeRetour() {
        return codeRetour;
    }

    public void setCodeRetour(String codeRetour) {
        this.codeRetour = codeRetour;
    }
}
