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
    private Mention mention;
    private Parcours parcours;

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
    public Mention getMention()
    {
      return( mention );
    }
    public Parcours getParcours()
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
    public void setMention( Mention mention )
    {
      this.mention = mention;
    }
    public void setParcours( Parcours parcours )
    {
      this.parcours = parcours;
    }


    // Retourne le niveau suivant de l'étudiant en fonction de sa décision et de son niveau actuel
    public String getNextNiveau()
    {
        String[] niveaux = { "L1", "L2", "L3", "M1", "M2" };

        for ( int i = 0; i < niveaux.length; i++ )
        {
            if ( niveaux[i].equals( this.niveau ) )
            {
                if ( this.decision.equals( "ADMIS" ) && i < niveaux.length - 1 )
                {
                    return( niveaux[i + 1] );
                }
                else
                {
                    return( this.niveau );
                }
            }
        }

        return( this.niveau );
    }

    // Retourne l'année universitaire suivante de l'étudiant
    public String getNextAnnee()
    {
        String[] anneeParts = this.annee.split( "-" );
        String nextAnnee = ( Integer.parseInt( anneeParts[0] ) + 1 ) + "-" + ( Integer.parseInt( anneeParts[1] ) + 1 );

        return( nextAnnee );
    }

    // Vérifie si l'étudiant peut changer de parcours pour la réinscription
    public int peutChangerParcours()
    {
        if ( this.mention == null || this.parcours == null )
        {
            return( 0 );
        }

        for ( Parcours parcours : this.mention.getParcoursParNiveau( this.getNextNiveau() ) )
        {
            if ( !this.parcours.getNomParcours().equals( parcours.getNomParcours() ) )
            {
                return( 1 );
            }
        }

        return( 0 );
    }
}
