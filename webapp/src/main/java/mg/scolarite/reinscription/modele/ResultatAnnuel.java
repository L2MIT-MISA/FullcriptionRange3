package mg.scolarite.reinscription.modele;


public class ResultatAnnuel
{

    public static final String ADMIS = "ADMIS";
    public static final String REDOUBLANT = "REDOUBLANT";
    public static final String EXCLU = "EXCLU";

    private String matricule;
    private String nom;
    private String prenom;
    private String annee;
    private String decision;

    public ResultatAnnuel() { }

    public ResultatAnnuel(String matricule, String nom, String prenom, String annee, String decision)
    {
        this.matricule = matricule;
        this.nom = nom;
        this.prenom = prenom;
        this.annee = annee;
        this.decision = decision;
    }

    public String getMatricule() { return matricule; }
    public void setMatricule(String matricule) { this.matricule = matricule; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getAnnee() { return annee; }
    public void setAnnee(String annee) { this.annee = annee; }
    public String getDecision() { return decision; }
    public void setDecision(String decision) { this.decision = decision; }
}
