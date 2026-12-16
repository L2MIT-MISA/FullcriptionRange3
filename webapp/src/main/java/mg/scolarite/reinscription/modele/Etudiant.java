package mg.scolarite.reinscription.modele;

import java.time.LocalDate;

public class Etudiant 
{
    private int id;
    private String matricule;
    private String nom;
    private String prenom;
    private String sexe;
    private LocalDate dateNaissance;
    private String lieuNaissance;
    private String cin;
    private String email;
    private String numTel;
    private String adresse;
    private String annee;
    private String decision;
    private String niveau;
    private String mention;
    private String parcours;

    public Etudiant() 
    {
    }

    public Etudiant( Etudiant etudiant )
    {
        this.id = etudiant.getId();
        this.matricule = etudiant.getMatricule();
        this.nom = etudiant.getNom();
        this.prenom = etudiant.getPrenom();
        this.sexe = etudiant.getSexe();
        this.dateNaissance = etudiant.getDateNaissance();
        this.lieuNaissance = etudiant.getLieuNaissance();
        this.cin = etudiant.getCin();
        this.email = etudiant.getEmail();
        this.numTel = etudiant.getNumTel();
        this.adresse = etudiant.getAdresse();
        this.annee = etudiant.getAnnee();
        this.decision = etudiant.getDecision();
        this.niveau = etudiant.getNiveau();
        this.mention = etudiant.getMention();
        this.parcours = etudiant.getParcours();
    }

    // Getters
    public int getId() 
    {
        return( id );
    }
    public String getMatricule() 
    {
        return( matricule );
    }
    public String getNom() 
    {
        return( nom );
    }
    public String getPrenom() 
    {
        return( prenom );
    }
    public String getSexe() 
    {
        return( sexe );
    }
    public LocalDate getDateNaissance() 
    {
        return( dateNaissance );
    }
    public String getLieuNaissance() 
    {
        return( lieuNaissance );
    }
    public String getCin() 
    {
        return( cin );
    }
    public String getEmail() 
    {
        return( email );
    }
    public String getNumTel() 
    {
        return( numTel );
    }
    public String getAdresse() 
    {
        return( adresse );
    }
    public String getAnnee() 
    {
        return( annee );
    }
    public String getDecision() 
    {
        return( decision );
    }
    public String getNiveau()
    {
      return( niveau );
    }
    public String getMention()
    {
      return( mention );
    }
    public String getParcours()
    {
      return( parcours );
    }

    // Setters
    public void setId( int id )
    {
        this.id = id;
    }
    public void setMatricule( String matricule )
    {
        this.matricule = matricule;
    }
    public void setNom( String nom )
    {
        this.nom = nom;
    }
    public void setPrenom( String prenom )
    {
        this.prenom = prenom;
    }
    public void setSexe( String sexe )
    {
        this.sexe = sexe;
    }
    public void setDateNaissance( LocalDate dateNaissance )
    {
        this.dateNaissance = dateNaissance;
    }
    public void setLieuNaissance( String lieuNaissance )
    {
        this.lieuNaissance = lieuNaissance;
    }
    public void setCin( String cin )
    {
        this.cin = cin;
    }
    public void setEmail( String email )
    {
        this.email = email;
    }
    public void setNumTel( String numTel )
    {
        this.numTel = numTel;
    }
    public void setAdresse( String adresse )
    {
        this.adresse = adresse;
    }
    public void setAnnee( String annee )
    {
        this.annee = annee;
    }
    public void setDecision( String decision )
    {
      this.decision = decision;
    }
    public void setNiveau( String niveau )
    {
      this.niveau = niveau;
    }
    public void setMention( String mention )
    {
      this.mention = mention;
    }
    public void setParcours( String parcours )
    {
      this.parcours = parcours;
    }
}
