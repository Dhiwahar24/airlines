package Airlines;
import java.sql.*;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
import java.util.Scanner;
public class insertair {
public static void main (String[]args){
	String url="jdbc:mysql://127.0.0.1:3306/airline";
	String username="root";
	String password="1234";
	String Query="insert into flight (flight_name,passanger_name,destination,departure_time,arrival_time,duration,seat_capacity,available_seats,fare,status) values(?,?,?,?,?,?,?,?,?,?)";
	
	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
	
    try(Scanner sc=new Scanner(System.in);
    Connection con=DriverManager.getConnection(url,username,password);
    PreparedStatement pst= con.prepareStatement(Query);){
    	
    	System.out.print("Enter the flight name :");
    	String flight_name=sc.nextLine();
    	if(flight_name.length()>4) {
    		System.out.println("Flight Name accepted"+flight_name);
    	}else {
    		System.out.println("Flight name should above 4 letter.");
    		return;
    	}
    	System.out.print("Enter the passanger name :");
    	String passanger_name=sc.nextLine();
    	if(passanger_name.length()>4) {
    		System.out.println("Passanger name accepted."+passanger_name);
    	}else {
    		System.out.println("passanger name should above 4 letter.");
    		return;
    	}
    	System.out.print("Enter the Destination:");
    	String destination=sc.nextLine();
    	if(destination.length()>4) {
    		System.out.println("Destination accepted"+passanger_name);
    	}else {
    		System.out.println("Destination should above 4 letter.");
    		return;
    	}
    	
    	System.out.print("Enter the Departure Time (YYYY-MM-DD HH:MM:SS):");
        LocalDateTime departure_time=LocalDateTime.parse(sc.nextLine(),formatter);
        
        System.out.print("Enter the Arrival Time (YYYY-MM-DD HH:MM:SS):");
        LocalDateTime arrival_time=LocalDateTime.parse(sc.nextLine(),formatter);
        
        System.out.print("Enter Duration(eg.,2h 30m):");
        String duration=sc.nextLine();
        
        System.out.print("Enter Available seats :");
        int seat_capacity=sc.nextInt();
        int available_seats = 0;
		if(available_seats > seat_capacity) {
        	System.out.println("Error: Available seats cannot exceed seat capacity.");
        	return;
        }
        System.out.print("Enter fare :");
        double fare=sc.nextDouble();
        sc.nextLine();
        
        System.out.print("Enter Status (Schedule/Delayed/Cancelled): ");
        String status = sc.nextLine();
        if(!status.equalsIgnoreCase("schedule")&&
           !status.equalsIgnoreCase("Delayed")&&
           !status.equalsIgnoreCase("cancalled")){
            System.out.println("Error: Invalid status. Must be Schedule, Delayed, or Cancelled.");
        	return;
        }
        pst.setString(1, flight_name);
        pst.setString(2, passanger_name);
        pst.setString(3, destination);
        pst.setTimestamp(4, Timestamp.valueOf(departure_time));
        pst.setTimestamp(5, Timestamp.valueOf(arrival_time));
        pst.setString(6, duration);
        pst.setInt(7, seat_capacity);
        pst.setInt(8, available_seats);
        pst.setDouble(9, fare);
        pst.setString(10, status);
        int rows = pst.executeUpdate();
        System.out.println(rows + " flight(s) inserted successfully.");


    }catch(Exception e) {
    	System.out.println("Error :"+e.getMessage());
    }
}
}
