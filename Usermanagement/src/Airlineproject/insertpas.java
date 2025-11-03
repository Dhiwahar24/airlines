package Airlineproject;
import java.sql.*;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
public class insertpas{
public static void insertpas()throws Exception{
	String url="jdbc:mysql://127.0.0.1:3306/flight";
	String username="root";
	String password="1234";
	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
	Connection con = DriverManager.getConnection(url, username, password);
	con.setAutoCommit(false);
	
	try{
		String Query="insert into pass (flight_name,passanger_name,destination,departure_time,arrival_time,duration,seat_capacity,available_seats,fare,status) values(?,?,?,?,?,?,?,?,?,?)";
		PreparedStatement pst=con.prepareStatement(Query);
		
		LocalDateTime departure = LocalDateTime.of(2025, 12, 2, 15, 2, 0);
        LocalDateTime arrival = LocalDateTime.of(2025, 12, 3, 20, 2, 0);
		
		    pst.setString(1, "Airindia");
	        pst.setString(2, "dhiwa");
	        pst.setString(3, "chicago");
	        pst.setTimestamp(4, Timestamp.valueOf(departure));
            pst.setTimestamp(5, Timestamp.valueOf(arrival));
	        pst.setInt(6, 150);
	        pst.setInt(7, 5);
	        pst.setInt(8, 5);
	        pst.setDouble(9, 100);
	        pst.setString(10, "schedule");
	        pst.executeUpdate();
	        con.commit();
		    System.out.println("Transaction successfull");
	        
	}catch(SQLException e) {
		con.rollback();
		System.out.println("Transaction failed");
		e.printStackTrace();
	}finally {
		con.setAutoCommit(true);
	}
}
	public static void main(String[] args) throws Exception{
		insertpas();
	}
}
