package admin.model ;
import java.time.LocalDate;

public class Etudiant
{

    private int id;
    private String numeroInscription;

    private String nom;
    private String prenom;
    private LocalDate dateNaissance;
    private String lieuNaissance;
    private String nationalite;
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

    public Etudiant(int id, String numeroInscription, String nom, String prenom, LocalDate dateNaissance,String lieuNaissance, String nationalite, String sexe,
            String niveau, String mention, String parcours, String anneeUniv, String adresse, String cin,
            String email, String telephone, String numeroBacc, Short anneeBacc, String statutInscription,
            String licence, Short anneeLicence)
    {
            this.id = id;
            this.numeroInscription = numeroInscription;
            this.nom = nom;
            this.prenom = prenom;
            this.dateNaissance = dateNaissance;
            this.lieuNaissance = lieuNaissance;
            this.nationalite = nationalite ;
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

    // Les Setters 

    public void setId(int id) throws EtudiantException
    {
        this.id = id;
    }

    public void setNumeroInscription(String numeroInscription) throws EtudiantException
    {
        this.numeroInscription = numeroInscription;
    }

    public void setNom(String nom) throws EtudiantException
    {
        this.nom = nom;
    }

    public void setPrenom(String prenom) throws EtudiantException
    {
        this.prenom = prenom;
    }

    public void setDateNaissance(LocalDate dateNaissance) throws EtudiantException
    {
        this.dateNaissance = dateNaissance;
    }

    public void setLieuNaissance(String lieuNaissance) throws EtudiantException 
    {
        this.lieuNaissance = lieuNaissance ;
    }

    public void setNationalite(String nationalite) throws EtudiantException
    {
        this.nationalite = nationalite ;
    }

    public void setSexe(String sexe) throws EtudiantException
    {
        this.sexe = sexe;
    }

    public void setNiveau(String niveau) throws EtudiantException
    {
        this.niveau = niveau;
    }

    public void setMention(String mention) throws EtudiantException
    {
        this.mention = mention;
    }

    public void setParcours(String parcours) throws EtudiantException
    {
        this.parcours = parcours;
    }

    public void setAnneeUniv(String anneeUniv) throws EtudiantException
    {
        this.anneeUniv = anneeUniv ;
    }

    public void setAdresse(String adresse) throws EtudiantException
    {
        this.adresse = adresse;
    }

    public void setCin(String cin) throws EtudiantException
    {
        this.cin = cin ;
    }

    void setEmail(String email) throws EtudiantException
    {
        this.email = email ;
    }



    public void setTelephone(String telephone) throws EtudiantException
    {
        this.telephone = telephone ;
    }

    public void setNumeroBacc(String numeroBacc) throws EtudiantException
    {
        this.numeroBacc = numeroBacc ;
    }

    public void setAnneeBacc(Short anneeBacc) throws EtudiantException
    {
        this.anneeBacc = anneeBacc ;
    }

    public void setStatutInscription(String statutInscription) throws EtudiantException
    {
        this.statutInscription = statutInscription ;
    }

    public void setLicence(String licence) throws EtudiantException
    {
        this.licence = licence ;
    }

    public void setAnneeLicence(Short anneeLicence) throws EtudiantException
    {
        this.anneeLicence = anneeLicence ;

    }

    // Les Getters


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

    public String getLieuNaissance()
    {
        return this.lieuNaissance ;
    }

    public String getNationalite()
    {
        return this.nationalite ;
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
