package sport;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class connection {
	

 public static void main(String[] args) {
     Connection conn = null;
     Statement stmt = null;

     // JDBC URL and credentials
     String DB_URL = "jdbc:oracle:thin:@10.11.0.43:1521:xe";
     String USER = "fa24cs092"; // Not recommended for normal app usage
     String PASS = "oracle";    // Replace with your actual password

     try {
         // Load Oracle JDBC Driver (optional in modern versions)
         // Class.forName("oracle.jdbc.driver.OracleDriver");

         // Connect to Oracle DB
     	Class.forName("oracle.jdbc.OracleDriver");
         conn = DriverManager.getConnection(DB_URL, USER, PASS);
         System.out.println("Connected to the Oracle DB!");

         // Example of creating a Statement object (though not used here)
         stmt = conn.createStatement();
         // You can now execute queries using stmt.executeQuery(...) or stmt.executeUpdate(...)

     } catch (SQLException e) {
         System.err.format("SQL State: %s\n%s\n", e.getSQLState(), e.getMessage());
     } catch (Exception e) {
         e.printStackTrace();
     } finally {
         // Safely close resources
         try {
             if (stmt != null) stmt.close();
             if (conn != null) conn.close();
         } catch (SQLException e) {
             e.printStackTrace();
         }
     }
 }
}
