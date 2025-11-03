package Airlineproject;
import java.sql.*;
public class deletepass {
public static void deletepass()throws Exception{
	String url="jdbc:mysql://127.0.0.1:3306/flight";
	String username="root";
	String password="1234";
	String Query="delete from pass WHERE flight_id = 4";
	   try( Connection con = DriverManager.getConnection(url, username, password);
	            PreparedStatement pst = con.prepareStatement(Query)){
	    	  int rows= pst.executeUpdate();
	    	  System.out.println(rows+"Flight(s) updated successfully.");
	    	   
	       }catch(Exception e) {
	           System.out.println("Error: " + e.getMessage());
	       }
}
public static void main (String[]args)throws Exception{
	deletepass();
}
}
