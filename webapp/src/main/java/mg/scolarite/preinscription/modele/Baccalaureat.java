package mg.scolarite.preinscription.modele;

public class Baccalaureat{

    private Long id;
    private Long candidatId;
    private String serie;
    private String numeroBac;
    private String mention;
    private Integer anneeObtention;

    public Baccalaureat(){}

    public Baccalaureat(Long candidatId , String serie , String numeroBac , String mention , Integer anneeObtention){
        this.candidatId = candidatId;
        this.serie = serie;
        this.numeroBac = numeroBac;
        this.mention = mention;
        this.anneeObtention = anneeObtention;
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

    public String getSerie() {
        return serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public String getNumeroBac() {
        return numeroBac;
    }

    public void setNumeroBac(String numeroBac) {
        this.numeroBac = numeroBac;
    }

    public String getMention() {
        return mention;
    }

    public void setMention(String mention) {
        this.mention = mention;
    }

    public Integer getAnneeObtention() {
        return anneeObtention;
    }

    public void setAnneeObtention(Integer anneeObtention) {
        this.anneeObtention = anneeObtention;
    }
}