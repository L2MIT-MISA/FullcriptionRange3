package mg.scolarite.reinscription.modele;

import java.util.List;
import java.util.ArrayList;

public class Mention
{
    private int id;
    private String nomMention;
    private List<Parcours> parcours;

    public Mention()
    {
        this.parcours = new ArrayList<>();
    }

    // Getters
    public int getId()
    {
        return( id );
    }
    public String getNomMention()
    {
        return( nomMention );
    }
    public List<Parcours> getParcours()
    {
        return( parcours );
    }

    // Setters
    public void setId( int id )
    {
        this.id = id;
    }
    public void setNomMention( String nomMention )
    {
        this.nomMention = nomMention;
    }
    public void setParcours( List<Parcours> parcours )
    {
        this.parcours = parcours;
    }

    // Recherche de tous les parcours associés à une mention et à un niveau donné
    public List<Parcours> getParcoursParNiveau( String niveau )
    {
        List<Parcours> parcoursParNiveau = new ArrayList<>();

        for ( Parcours parcours : parcours )
        {
            if ( parcours.getNiveau().equals( niveau ) )
            {
                parcoursParNiveau.add( parcours );
            }
        }

        return( parcoursParNiveau );
    }
}