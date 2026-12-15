package mg.scolarite.commun.modele;

import java.time.LocalDate;

/**
 * Étudiant de la table {@code etudiant} utilisée par la réinscription.
 */
public class EtudiantReinscription
{
    private final long id;
    private final String matricule;
    private final String nom;
    private final String prenom;
    private final String sexe;
    private final LocalDate dateNaissance;
    private final String lieuNaissance;
    private final String cin;
    private final String email;
    private final String numTelephone;
    private final String adresse;
    private final String annee;
    private final String decision;
    private final String niveau;

    public EtudiantReinscription(long id, String matricule, String nom, String prenom, String sexe,
                                 LocalDate dateNaissance, String lieuNaissance, String cin,
                                 String email, String numTelephone, String adresse, String annee,
                                 String decision, String niveau)
    {
        this.id = id;
        this.matricule = matricule;
        this.nom = nom;
        this.prenom = prenom;
        this.sexe = sexe;
        this.dateNaissance = dateNaissance;
        this.lieuNaissance = lieuNaissance;
        this.cin = cin;
        this.email = email;
        this.numTelephone = numTelephone;
        this.adresse = adresse;
        this.annee = annee;
        this.decision = decision;
        this.niveau = niveau;
    }

    public long getId()
    {
        return id;
    }

    public String getMatricule()
    {
        return matricule;
    }

    public String getNom()
    {
        return nom;
    }

    public String getPrenom()
    {
        return prenom;
    }

    public String getSexe()
    {
        return sexe;
    }

    public LocalDate getDateNaissance()
    {
        return dateNaissance;
    }

    public String getLieuNaissance()
    {
        return lieuNaissance;
    }

    public String getCin()
    {
        return cin;
    }

    public String getEmail()
    {
        return email;
    }

    public String getNumTelephone()
    {
        return numTelephone;
    }

    public String getAdresse()
    {
        return adresse;
    }

    public String getAnnee()
    {
        return annee;
    }

    public String getDecision()
    {
        return decision;
    }

    public String getNiveau()
    {
        return niveau;
    }
}
