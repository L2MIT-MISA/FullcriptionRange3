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

    public Etudiant() 
    {

    }

    public Etudiant( int id, String matricule, String nom, String prenom, String sexe, String dateNaissance, String lieuNaissance, String cin, String email, String numTel, String adresse, String annee, String decision, String niveau)
    {
        this.id = id;
        this.matricule = matricule;
        this.nom = nom;
        this.prenom = prenom;
        this.sexe = sexe;
        this.dateNaissance = LocalDate.parse(dateNaissance);
        this.lieuNaissance = lieuNaissance;
        this.cin = cin;
        this.email = email;
        this.numTel = numTel;
        this.adresse = adresse;
        this.annee = annee;
        this.decision = decision;
        this.niveau = niveau;
    }

    /* ============================= */
    /* ========== Getters ========== */
    /* ============================= */
    public int getId() { return id; }
    public String getMatricule() { return matricule; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getSexe() { return sexe; }
    public LocalDate getDateNaissance() { return dateNaissance; }
    public String getLieuNaissance() { return lieuNaissance; }
    public String getCin() { return cin; }
    public String getEmail() { return email; }
    public String getNumTel() { return numTel; }
    public String getAdresse() { return adresse; }
    public String getAnnee() { return annee; }
    public String getDecision() { return decision; }
    public String getNiveau()
    {
      return niveau;
    }

    /* ============================= */
    /* ========== Setters ========== */
    /* ============================= */
    public void setId(int id) { this.id = id; }
    public void setMatricule(String matricule) { this.matricule = matricule; }
    public void setNom(String nom) { this.nom = nom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public void setSexe(String sexe) { this.sexe = sexe; }
    public void setDateNaissance(LocalDate dateNaissance) { this.dateNaissance = dateNaissance; }
    public void setLieuNaissance(String lieuNaissance) { this.lieuNaissance = lieuNaissance; }
    public void setCin(String cin) { this.cin = cin; }
    public void setEmail(String email) { this.email = email; }
    public void setNumTel(String numTel) { this.numTel = numTel; }
    public void setAdresse(String adresse) { this.adresse = adresse; }
    public void setAnnee(String annee) { this.annee = annee; }
    public void setDecision(String decision)
    {
      this.decision = decision;
    }
    public void setNiveau(String niveau)
    {
      this.niveau = niveau;
    }
}
