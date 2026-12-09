package mg.scolarite.commun;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;


public final class ConnexionBd {
    private static final Properties CONFIG = charger();

    private ConnexionBd() { }

    public static Connection ouvrir() throws SQLException {
        String url = valeur("DB_URL", "db.url", "jdbc:postgresql://localhost:5432/scolarite");
        String utilisateur = valeur("DB_USER", "db.utilisateur", "scolarite");
        String motDePasse = valeur("DB_PASSWORD", "db.motdepasse", "");
        try {

            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Pilote PostgreSQL absent du déploiement de l'application.", e);
        }
        return DriverManager.getConnection(url, utilisateur, motDePasse);
    }

    private static Properties charger() {
        Properties properties = new Properties();
        try (InputStream entree = ConnexionBd.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (entree != null) properties.load(entree);
        } catch (IOException e) {
            throw new ExceptionInInitializerError(e);
        }
        return properties;
    }

    private static String valeur(String variable, String propriete, String defaut) {
        String environnement = System.getenv(variable);
        if (environnement != null && !environnement.isBlank()) return environnement;
        return CONFIG.getProperty(propriete, defaut);
    }
}
