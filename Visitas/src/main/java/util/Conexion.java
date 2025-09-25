package util;

import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private final static String URL = "jdbc:posgresql://localhost:5432/Visitas";
    private final static String USERNAME = "postgres";
    private final static String PASSWORD = "123";

    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}