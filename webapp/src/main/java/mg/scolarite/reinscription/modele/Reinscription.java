package mg.scolarite.reinscription.modele;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Réinscription enregistrée : numéro attribué, niveau, étudiant et année.
public class Reinscription
{
    private static final DateTimeFormatter FORMAT_DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final String numeroInscription;
    private final String niveau;
    private final String matricule;
    private final String nom;
    private final String prenom;
    private final String annee;
    private final LocalDateTime dateReinscription;

    public Reinscription(String numeroInscription, String niveau, String matricule, String nom, String prenom, String annee, LocalDateTime dateReinscription)
    {
        this.numeroInscription = numeroInscription;
        this.niveau = niveau;
        this.matricule = matricule;
        this.nom = nom;
        this.prenom = prenom;
        this.annee = annee;
        this.dateReinscription = dateReinscription;
    }

    public String getNumeroInscription()
    {
        return(numeroInscription);
    }

    public String getNiveau()
    {
        return(niveau);
    }

    public String getMatricule()
    {
        return(matricule);
    }

    public String getNom()
    {
        return(nom);
    }

    public String getPrenom()
    {
        return(prenom);
    }

    public String getAnnee()
    {
        return(annee);
    }

    public LocalDateTime getDateReinscription()
    {
        return(dateReinscription);
    }

    public String getDateFormatee()
    {
        return(dateReinscription == null ? "" : dateReinscription.format(FORMAT_DATE));
    }
}
