package mg.scolarite.commun.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Ouverture des connexions JDBC à partir de {@code /config.properties}.
 */
public final class ConnexionBD
{
    private static final String FICHIER = "/config.properties";
    private static final int DELAI_CONNEXION_SECONDES = 5;

    private static Properties proprietes;

    private ConnexionBD()
    {
    }

    public static Connection getConnexion() throws SQLException
    {
        charger();
        return DriverManager.getConnection(
                proprietes.getProperty("db.url"),
                proprietes.getProperty("db.utilisateur"),
                proprietes.getProperty("db.motdepasse"));
    }

    private static synchronized void charger()
    {
        if (proprietes != null)
        {
            return;
        }

        Properties lues = new Properties();
        try (InputStream flux = ConnexionBD.class.getResourceAsStream(FICHIER))
        {
            if (flux == null)
            {
                throw new IllegalStateException(
                        "Fichier config.properties introuvable. Copier config.exemple.properties "
                        + "vers webapp/src/main/resources/config.properties.");
            }
            lues.load(flux);
        }
        catch (IOException e)
        {
            throw new IllegalStateException("Impossible de lire " + FICHIER, e);
        }

        exiger(lues, "db.url");
        exiger(lues, "db.utilisateur");
        exiger(lues, "db.motdepasse");

        try
        {
            Class.forName("org.postgresql.Driver");
        }
        catch (ClassNotFoundException e)
        {
            throw new IllegalStateException("Pilote PostgreSQL introuvable dans le WAR.", e);
        }

        DriverManager.setLoginTimeout(DELAI_CONNEXION_SECONDES);
        proprietes = lues;
    }

    private static void exiger(Properties proprietes, String cle)
    {
        String valeur = proprietes.getProperty(cle);
        if (valeur == null || valeur.isBlank())
        {
            throw new IllegalStateException(
                    "Propriété obligatoire manquante dans " + FICHIER + " : " + cle);
        }
    }
}
