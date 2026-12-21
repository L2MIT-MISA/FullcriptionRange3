package mg.scolarite.reinscription.modele;

public class Parcours 
{
    private int id;
    private String nomParcours;
    private String niveau;
    private String mention;

    public Parcours()
    {
    }

    // Getters
    public int getId()
    {
        return( id );
    }
    public String getNomParcours()
    {
        return( nomParcours );
    }
    public String getNiveau()
    {
        return( niveau );
    }
    public String getMention()
    {
        return( mention );
    }

    // Setters
    public void setId( int id )
    {
        this.id = id;
    }
    public void setNomParcours( String nomParcours )
    {
        this.nomParcours = nomParcours;
    }
    public void setNiveau( String niveau )
    {
        this.niveau = niveau;
    }
    public void setMention( String mention )
    {
        this.mention = mention;
    }
}
