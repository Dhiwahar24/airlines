package Airlineproject;
import java.sql.*;

public class metadatapass {
    public static void metadatapass() throws Exception {
        String url = "jdbc:mysql://127.0.0.1:3306/flight";
        String username = "root";
        String password = "1234";

        Connection con = DriverManager.getConnection(url, username, password);
        DatabaseMetaData dbmd = con.getMetaData();

        System.out.println("Database: " + dbmd.getDatabaseProductName());
        System.out.println("Version: " + dbmd.getDatabaseProductVersion());
        System.out.println("Driver: " + dbmd.getDriverName());
        System.out.println("User: " + dbmd.getUserName());
        System.out.println("Driver Version: " + dbmd.getDriverVersion());

        con.close();
    }

    public static void main(String[] args) throws Exception {
        metadatapass();
    }
}