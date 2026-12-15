package mg.scolarite.commun.modele;

import java.time.LocalDate;

/**
 * Étudiant de la liste officielle des inscrits ({@code inscrits_l1} ou {@code inscrits_m1}).
 */
public class EtudiantInscrit
{
    private final long id;
    private final String numeroInscription;
    private final String nom;
    private final String prenom;
    private final LocalDate dateNaissance;
    private final String sexe;
    private final String niveau;
    private final String mention;
    private final String parcours;
    private final String anneeUniv;
    private final String adresse;
    private final String cin;
    private final String email;
    private final String telephone;
    private final String numeroBacc;
    private final Short anneeBacc;
    private final String licence;
    private final Short anneeLicence;
    private final String statutInscription;

    public EtudiantInscrit(long id, String numeroInscription, String nom, String prenom,
                           LocalDate dateNaissance, String sexe, String niveau, String mention,
                           String parcours, String anneeUniv, String adresse, String cin,
                           String email, String telephone, String numeroBacc, Short anneeBacc,
                           String licence, Short anneeLicence, String statutInscription)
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
        this.licence = licence;
        this.anneeLicence = anneeLicence;
        this.statutInscription = statutInscription;
    }

    public long getId()
    {
        return id;
    }

    public String getNumeroInscription()
    {
        return numeroInscription;
    }

    public String getNom()
    {
        return nom;
    }

    public String getPrenom()
    {
        return prenom;
    }

    public LocalDate getDateNaissance()
    {
        return dateNaissance;
    }

    public String getSexe()
    {
        return sexe;
    }

    public String getNiveau()
    {
        return niveau;
    }

    public String getMention()
    {
        return mention;
    }

    public String getParcours()
    {
        return parcours;
    }

    public String getAnneeUniv()
    {
        return anneeUniv;
    }

    public String getAdresse()
    {
        return adresse;
    }

    public String getCin()
    {
        return cin;
    }

    public String getEmail()
    {
        return email;
    }

    public String getTelephone()
    {
        return telephone;
    }

    public String getNumeroBacc()
    {
        return numeroBacc;
    }

    public Short getAnneeBacc()
    {
        return anneeBacc;
    }

    public String getLicence()
    {
        return licence;
    }

    public Short getAnneeLicence()
    {
        return anneeLicence;
    }

    public String getStatutInscription()
    {
        return statutInscription;
    }
}
