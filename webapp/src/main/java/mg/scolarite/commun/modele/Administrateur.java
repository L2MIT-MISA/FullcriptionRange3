package mg.scolarite.commun.modele;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * Compte administrateur, correspondant à la table {@code administrateur}.
 */
public class Administrateur implements Serializable
{
    private static final long serialVersionUID = 1L;

    private long id;
    private String identifiant;
    private String motDePasseHash;
    private String nom;
    private String mention;
    private boolean superAdmin;
    private boolean actif;
    private OffsetDateTime dateCreation;

    public Administrateur()
    {
    }

    public Administrateur(long id, String identifiant, String motDePasseHash, String nom,
                          String mention, boolean actif, OffsetDateTime dateCreation)
    {
        this(id, identifiant, motDePasseHash, nom, mention, false, actif, dateCreation);
    }

    public Administrateur(long id, String identifiant, String motDePasseHash, String nom,
                          String mention, boolean superAdmin, boolean actif,
                          OffsetDateTime dateCreation)
    {
        this.id = id;
        this.identifiant = identifiant;
        this.motDePasseHash = motDePasseHash;
        this.nom = nom;
        this.mention = mention;
        this.superAdmin = superAdmin;
        this.actif = actif;
        this.dateCreation = dateCreation;
    }

    public long getId()
    {
        return id;
    }

    public void setId(long id)
    {
        this.id = id;
    }

    public String getIdentifiant()
    {
        return identifiant;
    }

    public void setIdentifiant(String identifiant)
    {
        this.identifiant = identifiant;
    }

    public String getMotDePasseHash()
    {
        return motDePasseHash;
    }

    public void setMotDePasseHash(String motDePasseHash)
    {
        this.motDePasseHash = motDePasseHash;
    }

    public String getNom()
    {
        return nom;
    }

    public void setNom(String nom)
    {
        this.nom = nom;
    }

    public String getMention()
    {
        return mention;
    }

    public void setMention(String mention)
    {
        this.mention = mention;
    }

    public boolean isSuperAdmin()
    {
        return superAdmin;
    }

    public void setSuperAdmin(boolean superAdmin)
    {
        this.superAdmin = superAdmin;
    }

    public boolean isActif()
    {
        return actif;
    }

    public void setActif(boolean actif)
    {
        this.actif = actif;
    }

    public OffsetDateTime getDateCreation()
    {
        return dateCreation;
    }

    public void setDateCreation(OffsetDateTime dateCreation)
    {
        this.dateCreation = dateCreation;
    }
}
