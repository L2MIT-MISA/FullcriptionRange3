package mg.scolarite.commun.modele;

/**
 * Étudiant autorisé à s'inscrire, correspondant à une ligne de {@code liste_admis}.
 */
public class EtudiantAutorise
{
    private final String numeroBacc;
    private final String niveau;
    private final String nom;
    private final String prenom;
    private final String mention;
    private final String parcours;
    private final boolean admis;

    public EtudiantAutorise(String numeroBacc, String niveau, String nom, String prenom,
                            String mention, String parcours, boolean admis)
    {
        this.numeroBacc = numeroBacc;
        this.niveau = niveau;
        this.nom = nom;
        this.prenom = prenom;
        this.mention = mention;
        this.parcours = parcours;
        this.admis = admis;
    }

    public String getNumeroBacc()
    {
        return numeroBacc;
    }

    public String getNiveau()
    {
        return niveau;
    }

    public String getNom()
    {
        return nom;
    }

    public String getPrenom()
    {
        return prenom;
    }

    public String getMention()
    {
        return mention;
    }

    public String getParcours()
    {
        return parcours;
    }

    public boolean isAdmis()
    {
        return admis;
    }
}
