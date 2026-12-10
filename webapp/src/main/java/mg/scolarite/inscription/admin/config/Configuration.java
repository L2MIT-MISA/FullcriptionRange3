package mg.scolarite.inscription.admin.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class Configuration
{
    
    private static final String FICHIER = "/config.properties";
    
    private static Properties proprietes;

    
    private Configuration()
    {
    }

    
    public static synchronized String get(String cle, String defaut)
    {
        charger();
        
        
        String valeur = System.getenv(cle.toUpperCase().replace('.', '_'));
        
        if (valeur == null || valeur.isBlank())
        {
            valeur = proprietes.getProperty(cle);
        }
        return valeur == null || valeur.isBlank() ? defaut : valeur;
    }

    
    public static synchronized String exiger(String cle)
    {
        String valeur = get(cle, null);
        if (valeur == null)
        {
            throw new IllegalStateException("Propriete obligatoire manquante : " + cle
                    + ". Copier config.properties.example vers src/main/resources/config.properties.");
        }
        return valeur;
    }

    
    private static void charger()
    {
        if (proprietes != null)
        {
            return;
        }

        Properties lues = new Properties();
        
        try (InputStream flux = Configuration.class.getResourceAsStream(FICHIER))
        {
            
            if (flux != null)
            {
                lues.load(flux);
            }
        }
        catch (IOException e)
        {
            throw new IllegalStateException("Impossible de lire " + FICHIER, e);
        }
        proprietes = lues;
    }
}
