package admin.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
        "jdbc:postgresql://localhost:5432/gestion_inscriptions" ;


    private static final String USER = "inscription" ;

    private static final String PASSWORD = "123456789";

    public static Connection getConnection() throws SQLException 
    {

        try 
        {
            Class.forName("org.postgresql.Driver");

        } 
        catch (ClassNotFoundException e) 
        {
            throw new SQLException("Pilote PostgreSQL introuvable !", e);
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}