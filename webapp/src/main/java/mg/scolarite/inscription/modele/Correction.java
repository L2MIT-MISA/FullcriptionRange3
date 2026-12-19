package mg.scolarite.inscription.modele;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;

import mg.scolarite.inscription.config.ReglesMetier;

public class Correction 
{
    private long id;
    private String champ;
    private String ancienneValeur;
    private String nouvelleValeur;
    private String motif;
    private String statut;
    private Timestamp dateDemande;

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getChamp() { return champ; }
    public void setChamp(String champ) { this.champ = champ; }

    public String getAncienneValeur() { return ancienneValeur; }
    public void setAncienneValeur(String ancienneValeur) { this.ancienneValeur = ancienneValeur; }

    public String getNouvelleValeur() { return nouvelleValeur; }
    public void setNouvelleValeur(String nouvelleValeur) { this.nouvelleValeur = nouvelleValeur; }

    public String getMotif() { return motif; }
    public void setMotif(String motif) { this.motif = motif; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public Timestamp getDateDemande() { return dateDemande; }
    public void setDateDemande(Timestamp dateDemande) { this.dateDemande = dateDemande; }

    public String getLibelleChamp() 
    {
        for (Champ c : ReglesMetier.CHAMPS) 
        {
            if (c.getKey().equals(champ))
            {
                return c.getLabel();
            }
        }
        return champ;
    }

    public String getDateAffichage()
    {
        if(dateDemande == null)
        {
            return "";
        }
        return new SimpleDateFormat("dd/MM/yyyy HH:mm").format(dateDemande);
    }
}