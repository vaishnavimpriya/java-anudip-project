package vaishnavim;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBTest {
    public static void main(String[] args) {

        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Database connection details
            String url = "jdbc:mysql://localhost:3306/";
            String user = "root";
            String password = "Vaishnavi@15"; // change this

            // Create connection
            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("MySQL Connected Successfully ✅");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
