package admin.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
        "jdbc:postgresql://localhost:5432/webmail_db";

        //WEB-MAIL%nATA-1595-JD

    private static final String USER = "webmail_app";

    private static final String PASSWORD = "WEB-MAIL%nATA-1595-JD";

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