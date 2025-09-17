package persistence;

import java.sql.*;

public class Connect
{
    private static Connection connection = null;
    private static String password;

    private Connect()
    {

    }

    public static void setSenha(String senha)
    {
        password = senha;
    }

    public static Connection conectar() throws ClassNotFoundException, SQLException
    {
        if(connection == null)
        {
            String url = "jdbc:postgresql://localhost:5432/imdb";
            String user = "postgres";
            Class.forName("org.postgresql.Driver");
            connection = DriverManager.getConnection(url, user, "postgres");
        }

        return connection;
    }
}
