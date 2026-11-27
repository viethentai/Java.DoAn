package dal;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:sqlserver://localhost:1433;"
           + "databaseName=QLDiem_TranQuocviet;"
           + "encrypt=true;"
           + "trustServerCertificate=true";
    private static final String USER = "viethentai";
    private static final String PASS = "viethentai";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
