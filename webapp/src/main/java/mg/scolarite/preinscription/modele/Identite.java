package mg.scolarite.preinscription.modele;

import java.time.LocalDate ;

public class Identite{

    private Long id;
    private Long candidatId;
    private String nom;
    private String prenom;
    private String sexe;
    private String nationalite;
    private String adresse;
    private String telephone;
    private String email;
    private LocalDate dateDeNaissance;
    private String lieuDeNaissance;

    public Identite(){}

    public Identite(Long candidatId , String nom , String prenom , String sexe , String nationalite , String adresse , String telephone , String email , LocalDate dateDeNaissance, String lieuDeNaissance){
        this.candidatId = candidatId;
        this.nom = nom ;
        this.prenom = prenom;
        this.sexe = sexe;
        this.nationalite = nationalite;
        this.adresse = adresse;
        this.telephone = telephone;
        this.email = email;
        this.dateDeNaissance = dateDeNaissance ;
        this.lieuDeNaissance =  lieuDeNaissance ;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCandidatId(Long candidatId){
        this.candidatId = candidatId;
    }

    public Long getCandidatId(){
        return candidatId;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public LocalDate getDateNaissance() {
        return dateDeNaissance;
    }

    public void setDateNaissance(LocalDate dateDeNaissance) {
        this.dateDeNaissance = dateDeNaissance;
    }

    public String getLieuNaissance() {
        return lieuDeNaissance;
    }

    public void setLieuNaissance(String lieuDeNaissance) {
        this.lieuDeNaissance = lieuDeNaissance;
    }

    public String getSexe() {
        return sexe;
    }

    public void setSexe(String sexe) {
        this.sexe = sexe;
    }

    public String getNationalite() {
        return nationalite;
    }

    public void setNationalite(String nationalite) {
        this.nationalite = nationalite;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}