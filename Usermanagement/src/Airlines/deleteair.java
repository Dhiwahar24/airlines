package Airlines;
import java.sql.*;
public class deleteair {
public static void main(String[]args) {
	   String url = "jdbc:mysql://127.0.0.1:3306/airline";
       String username = "root";
       String password = "1234";
       String query = "delete from flight WHERE flight_id = 3";
       
       try( Connection con = DriverManager.getConnection(url, username, password);
            PreparedStatement pst = con.prepareStatement(query)){
    	  int rows= pst.executeUpdate();
    	  System.out.println(rows+"Flight(s) updated successfully.");
    	   
       }catch(Exception e) {
           System.out.println("Error: " + e.getMessage());
       }
}
}
