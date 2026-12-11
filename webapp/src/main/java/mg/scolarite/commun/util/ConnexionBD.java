package mg.scolarite.commun.util;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class ConnexionBD
{
    private static final String FICHIER = "/config.properties";
    private static final String URL_PAR_DEFAUT =
            "jdbc:postgresql://localhost:5432/gestion_inscriptions";
    private static final int DELAI_SECONDES = 5;

    private static Properties proprietes;

    private ConnexionBD()
    {
    }

    public static synchronized String lire(String cle, String defaut)
    {
        charger();
        String valeur = environnement(cle);
        if (valeur == null || valeur.isBlank())
        {
            valeur = proprietes.getProperty(cle);
        }
        return valeur == null || valeur.isBlank() ? defaut : valeur;
    }

    public static synchronized String exiger(String cle)
    {
        String valeur = lire(cle, null);
        if (valeur == null)
        {
            throw new IllegalStateException("Propriete obligatoire manquante : " + cle
                    + ". Copier config.properties.example vers src/main/resources/config.properties.");
        }
        return valeur;
    }

    public static Connection getConnexion() throws SQLException
    {
        try
        {
            Class.forName("org.postgresql.Driver");
        }
        catch (ClassNotFoundException e)
        {
            throw new SQLException("Pilote PostgreSQL introuvable dans le WAR.", e);
        }

        DriverManager.setLoginTimeout(DELAI_SECONDES);
        return DriverManager.getConnection(
                lire("db.url", URL_PAR_DEFAUT),
                exiger("db.utilisateur"),
                exiger("db.motdepasse"));
    }

    private static String environnement(String cle)
    {
        if ("db.utilisateur".equals(cle))
        {
            return System.getenv("DB_USER");
        }
        if ("db.motdepasse".equals(cle))
        {
            return System.getenv("DB_PASSWORD");
        }
        return System.getenv(cle.toUpperCase().replace('.', '_'));
    }

    private static void charger()
    {
        if (proprietes != null)
        {
            return;
        }
        Properties lues = new Properties();
        try (InputStream flux = ConnexionBD.class.getResourceAsStream(FICHIER))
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
