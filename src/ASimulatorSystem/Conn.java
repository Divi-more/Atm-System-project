package ASimulatorSystem;

import java.sql.*;

public class Conn {
    public Connection c;
    public Statement s;

    public Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection(
                "jdbc:mysql:///atm_db", "root", "Divya@123"
            );
            s = c.createStatement();
            System.out.println("Database connected successfully.");
        } catch (Exception e) {
            System.out.println("Database connection failed: " + e);
        }
    }

    // Test the connection
    public static void main(String[] args) {
        new Conn();
    }
}