package admin.model ;
import java.time.LocalDate;

public class Etudiant
{

    private int id;
    private String numeroInscription;

    private String nom;
    private String prenom;
    private LocalDate dateNaissance;
    private String sexe;

    private String niveau;
    private String mention;
    private String parcours;
    private String anneeUniv;

    private String adresse;
    private String cin;
    private String email;
    private String telephone;
    private String numeroBacc;

    private Short anneeBacc;

    
    private String statutInscription;

    // M1 Seulement

    private String licence;
    private Short anneeLicence;

    public Etudiant()
    {

    }

    public Etudiant(int id, String numeroInscription, String nom, String prenom, LocalDate dateNaissance, String sexe,
            String niveau, String mention, String parcours, String anneeUniv, String adresse, String cin,
            String email, String telephone, String numeroBacc, Short anneeBacc, String statutInscription,
            String licence, Short anneeLicence)
    {
            this.id = id;
            this.numeroInscription = numeroInscription;
            this.nom = nom;
            this.prenom = prenom;
            this.dateNaissance = dateNaissance;
            this.sexe = sexe;
            this.niveau = niveau;
            this.mention = mention;
            this.parcours = parcours;
            this.anneeUniv = anneeUniv;
            this.adresse = adresse;
            this.cin = cin;
            this.email = email;
            this.telephone = telephone;
            this.numeroBacc = numeroBacc;
            this.anneeBacc = anneeBacc;
            this.statutInscription = statutInscription;
            this.licence = licence;
            this.anneeLicence = anneeLicence;
    }

    public void setId(int id)
    {
        this.id = id;
    }

    public void setNumeroInscription(String numeroInscription)
    {
        this.numeroInscription = numeroInscription;
    }

    public void setNom(String nom)
    {
        this.nom = nom;
    }

    public void setPrenom(String prenom)
    {
        this.prenom = prenom;
    }

    public void setDateNaissance(LocalDate dateNaissance)
    {
        this.dateNaissance = dateNaissance;
    }

    public void setSexe(String sexe)
    {
        this.sexe = sexe;
    }

    public void setNiveau(String niveau)
    {
        this.niveau = niveau;
    }

    public void setMention(String mention)
    {
        this.mention = mention;
    }

    public void setParcours(String parcours)
    {
        this.parcours = parcours;
    }

    public void setAnneeUniv(String anneeUniv)
    {
        this.anneeUniv = anneeUniv ;
    }

    public void setAdresse(String adresse)
    {
        this.adresse = adresse;
    }

    public void setCin(String cin)
    {
        this.cin = cin ;
    }

    public void setTelephone(String telephone)
    {
        this.telephone = telephone ;
    }

    public void setNumeroBac(String numeroBacc)
    {
        this.numeroBacc = numeroBacc ;
    }

    public void setAnneeBac(Short anneeBacc)
    {
        this.anneeBacc = anneeBacc ;
    }

    public void setStatusInscription(String statutInscription)
    {
        this.statutInscription = statutInscription ;
    }

    public void setLicence(String licence)
    {
        this.licence = licence ;
    }

    public void setAnneeLicence(Short anneeLicence)
    {
        this.anneeLicence = anneeLicence ;
    }


    public int getId()
    {
        return this.id ;
    }

    public String getNumeroInscription()
    {
        return this.numeroInscription ;
    }

    public String getNom()
    {
        return this.nom ;
    }

    public String getPrenom()
    {
        return this.prenom ;
    }

    public LocalDate getDateNaissance()
    {
        return this.dateNaissance ;
    }

    public String getSexe()
    {
        return this.sexe ;
    }

    public String getNiveau()
    {
        return this.niveau ;
    }

    public String getMention()
    {
        return this.mention ;
    }

    public String getParcours()
    {
        return this.parcours ;
    }

    public String getAnneeUniv()
    {
        return this.anneeUniv ;
    }

    public String getAdresse()
    {
        return this.adresse ;
    }

    public String getCin()
    {
        return this.cin ;
    }

    public String getEmail()
    {
        return this.email ;
    }

    public String getTelephone()
    {
        return this.telephone ;
    }

    public String getNumeroBacc()
    {
        return this.numeroBacc ;
    }

    public Short getAnneeBacc()
    {
        return this.anneeBacc ;
    }

    public String getLicence()
    {
        return this.licence ;
    }

    public Short getAnneeLicence()
    {
        return this.anneeLicence ;
    }
}
