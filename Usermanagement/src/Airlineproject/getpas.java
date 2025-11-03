package Airlineproject;
import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class getpas {
	public static void getpas()throws Exception{
		String url="jdbc:mysql://127.0.0.1:3306/flight";
		String username="root";
		String password="1234";
		String Query="select*from pass where flight_id=2";
		 try(Connection con = DriverManager.getConnection(url, username, password);
		    	   Statement st=con.createStatement();
		    	   ResultSet rs = st.executeQuery(Query)){
		    	   if(rs.next()) {
		    		   System.out.println("Flight ID: " + rs.getInt("flight_id"));
		               System.out.println("Flight Name: " + rs.getString("flight_name"));
		               System.out.println("Passenger Name: " + rs.getString("passanger_name"));
		               System.out.println("Destination: " + rs.getString("destination"));
		               System.out.println("Departure Time: " + rs.getTimestamp("departure_time"));
		               System.out.println("Arrival Time: " + rs.getTimestamp("arrival_time"));
		               System.out.println("Duration: " + rs.getString("duration"));
		               System.out.println("Seat Capacity: " + rs.getInt("seat_capacity"));
		               System.out.println("Available Seats: " + rs.getInt("available_seats"));
		               System.out.println("Fare: ₹" + rs.getDouble("fare"));
		               System.out.println("Status: " + rs.getString("status"));

		    	   }else {
		    		   System.out.println("No flight found with this id.");
		    	   }
		    	   
		       }catch(Exception e) {
		    	   System.out.println("Error: " + e.getMessage());
		       }
		
	}
	public static void main (String[]args)throws Exception{
		getpas();
	}
	}


