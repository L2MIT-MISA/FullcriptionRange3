package mg.scolarite.inscription.admin.modele;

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
    
    private String licence;
    
    private Short anneeLicence;

    
    public Etudiant()
    {
    }

    
    public Etudiant(int id, String numeroInscription, String nom, String prenom,
            LocalDate dateNaissance, String lieuNaissance, String nationalite, String sexe,
            String niveau, String mention, String parcours, String anneeUniv, String adresse,
            String cin, String email, String telephone, String numeroBacc, Short anneeBacc,
            String statutInscription, String licence, Short anneeLicence)
    {
        this.id = id;
        this.numeroInscription = numeroInscription;
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.lieuNaissance = lieuNaissance;
        this.nationalite = nationalite;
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

    
    public int getId()
    {
        return id;
    }

    
    public void setId(int id)
    {
        this.id = id;
    }

    
    public String getNumeroInscription()
    {
        return numeroInscription;
    }

    
    public void setNumeroInscription(String numeroInscription)
    {
        this.numeroInscription = numeroInscription;
    }

    
    public String getNom()
    {
        return nom;
    }

    
    public void setNom(String nom)
    {
        this.nom = nom;
    }

    
    public String getPrenom()
    {
        return prenom;
    }

    
    public void setPrenom(String prenom)
    {
        this.prenom = prenom;
    }

    
    public LocalDate getDateNaissance()
    {
        return dateNaissance;
    }

    
    public void setDateNaissance(LocalDate dateNaissance)
    {
        this.dateNaissance = dateNaissance;
    }

    
    public String getLieuNaissance()
    {
        return lieuNaissance;
    }

    
    public void setLieuNaissance(String lieuNaissance)
    {
        this.lieuNaissance = lieuNaissance;
    }

    
    public String getNationalite()
    {
        return nationalite;
    }

    
    public void setNationalite(String nationalite)
    {
        this.nationalite = nationalite;
    }

    
    public String getSexe()
    {
        return sexe;
    }

    
    public void setSexe(String sexe)
    {
        this.sexe = sexe;
    }

    
    public String getNiveau()
    {
        return niveau;
    }

    
    public void setNiveau(String niveau)
    {
        this.niveau = niveau;
    }

    
    public String getMention()
    {
        return mention;
    }

    
    public void setMention(String mention)
    {
        this.mention = mention;
    }

    
    public String getParcours()
    {
        return parcours;
    }

    
    public void setParcours(String parcours)
    {
        this.parcours = parcours;
    }

    
    public String getAnneeUniv()
    {
        return anneeUniv;
    }

    
    public void setAnneeUniv(String anneeUniv)
    {
        this.anneeUniv = anneeUniv;
    }

    
    public String getAdresse()
    {
        return adresse;
    }

    
    public void setAdresse(String adresse)
    {
        this.adresse = adresse;
    }

    
    public String getCin()
    {
        return cin;
    }

    
    public void setCin(String cin)
    {
        this.cin = cin;
    }

    
    public String getEmail()
    {
        return email;
    }

    
    public void setEmail(String email)
    {
        this.email = email;
    }

    
    public String getTelephone()
    {
        return telephone;
    }

    
    public void setTelephone(String telephone)
    {
        this.telephone = telephone;
    }

    
    public String getNumeroBacc()
    {
        return numeroBacc;
    }

    
    public void setNumeroBacc(String numeroBacc)
    {
        this.numeroBacc = numeroBacc;
    }

    
    public Short getAnneeBacc()
    {
        return anneeBacc;
    }

    
    public void setAnneeBacc(Short anneeBacc)
    {
        this.anneeBacc = anneeBacc;
    }

    
    public String getStatutInscription()
    {
        return statutInscription;
    }

    
    public void setStatutInscription(String statutInscription)
    {
        this.statutInscription = statutInscription;
    }

    
    public String getLicence()
    {
        return licence;
    }

    
    public void setLicence(String licence)
    {
        this.licence = licence;
    }

    
    public Short getAnneeLicence()
    {
        return anneeLicence;
    }

    
    public void setAnneeLicence(Short anneeLicence)
    {
        this.anneeLicence = anneeLicence;
    }
}
