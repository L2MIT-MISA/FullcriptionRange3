package mg.scolarite.inscription.modele;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Versement 
{
    private long id;
    private String reference;
    private BigDecimal montant;
    private Timestamp dateAjout;

    public Versement(long id, String reference, BigDecimal montant, Timestamp dateAjout) 
    {
        this.id = id;
        this.reference = reference;
        this.montant = montant;
        this.dateAjout = dateAjout;
    }
    
    public long getId() 
    {
        return id;
    }

    public String getReference() 
    {
        return reference;
    }

    public BigDecimal getMontant() 
    {
        return montant;
    }

    public Timestamp getDateAjout() 
    {
        return dateAjout;
    }
}