package mg.scolarite.inscription.admin.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DatabaseConnection
{
    
    private static final String URL_PAR_DEFAUT =
            "jdbc:postgresql://localhost:5432/gestion_inscriptions";
    
    private static final int DELAI_SECONDES = 5;

    
    private DatabaseConnection()
    {
    }

    
    public static Connection getConnection() throws SQLException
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
                Configuration.get("db.url", URL_PAR_DEFAUT),
                Configuration.exiger("db.utilisateur"),
                Configuration.exiger("db.motdepasse"));
    }
}
