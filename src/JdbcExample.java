import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

public class JdbcExample {
	
	
    public static void main(String[] args) {
        // Database details
    	
    	
    	
    	String url = "jdbc:mysql://localhost:3306/testdb";

        String username = "root";  // DB username
        String password = "Root@123#";  // DB password

        // Step 1: Load and register the driver (optional for newer versions)
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("Driver not found!");
            e.printStackTrace();
            return;
        }

        // Step 2: Establish connection
        try (Connection conn = DriverManager.getConnection(url, username, password)) {
            System.out.println("✅ Connected to database!");

            // Step 3: Create a statement
            Statement stmt = conn.createStatement();

            // Step 4: Execute a query
            String query = "SELECT * FROM employees";
            
            ResultSet rs = stmt.executeQuery(query);

            // Step 5: Process the result set
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Salary: " + rs.getDouble("salary"));
                System.out.println("Company: " + rs.getString("company"));
                
                System.out.println("-------------------");
            }

            // Step 6: Close resources (AutoClosed via try-with-resources)
        } catch (SQLException e) {
            System.out.println("❌ Connection failed!");
            e.printStackTrace();
        }
    }
}
