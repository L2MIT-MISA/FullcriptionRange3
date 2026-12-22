package mg.scolarite.preinscription.modele;
import java.util.Arrays;

public class Formation {

    private long id;
    private String etablissement;
    private String mention;
    private String parcours;
    private String niveau;
    private String serieBacCompatible;
    private boolean active = true;

   
    public Formation() {
    }

    public Formation(long id, String etablissement, String mention, String parcours,
                     String niveau, String serieBacCompatible, boolean active) {
        this.id = id;
        this.etablissement = etablissement;
        this.mention = mention;
        this.parcours = parcours;
        this.niveau = niveau;
        this.serieBacCompatible = serieBacCompatible;
        this.active = active;
    }

    public long getId(){

        return id; 
    }
    public void setId(long id){

         this.id = id; 
    }

    public String getEtablissement() { 

        return etablissement; 
    }
    public void setEtablissement(String etablissement) {

        this.etablissement = etablissement; 
    }

    public String getMention() {

        return mention; 
    }
    public void setMention(String mention) { 

        this.mention = mention; 
    }

    public String getParcours() { 

        return parcours; 
    }
    public void setParcours(String parcours) { 

        this.parcours = parcours; 
    }

    public String getNiveau() { 

        return niveau; 
    }
    public void setNiveau(String niveau) { 

        this.niveau = niveau; 
    }

    public String getSerieBacCompatible() { 

        return serieBacCompatible;
    }
    public void setSerieBacCompatible(String serieBacCompatible) { 

        this.serieBacCompatible = serieBacCompatible; 
    }

    public boolean isActive() {

        return active; 
    }
    public void setActive(boolean active) {

        this.active = active; 
    }

    @Override
    public String toString() 
    {
        return "Formation{id=" + id + ", " + getLibelle() + ", niveau=" + niveau + ", active=" + active + "}";
    }



    /** Vrai si la formation a un parcours renseigné (non null et non vide). */
    public boolean aUnParcours() {
        return parcours != null && !parcours.trim().isEmpty();
    }

    /** Libellé à afficher dans la liste déroulante : « Mention — Parcours » ou « Mention ». */
    public String getLibelle() {
        return aUnParcours() ? mention + " — " + parcours : mention;
    }

    /**
     * Indique si la série de bac donnée (ex. "D") est acceptée par cette formation.
     * Si serie_bac_compatible est vide (NULL en base), toutes les séries sont acceptées.
     */
    public boolean accepteSerie(String serieBac) {
        if (serieBacCompatible == null || serieBacCompatible.trim().isEmpty()) {
            return true;
        }
        if (serieBac == null) {
            return false;
        }
        String recherchee = serieBac.trim();
        return Arrays.stream(serieBacCompatible.split(","))
                .map(String::trim)
                .anyMatch(s -> s.equalsIgnoreCase(recherchee));
    }

    
    
}