package Airlineproject;
import java.sql.*;
public class scrollingpass {
public static void scrollingpass()throws Exception{
	String url="jdbc:mysql://127.0.0.1:3306/flight";
	String username="root";
	String password="1234";
	Connection con = DriverManager.getConnection(url, username, password);
    Statement st=con.createStatement(
    		ResultSet.TYPE_SCROLL_INSENSITIVE,
    		ResultSet.CONCUR_UPDATABLE
    		);   
    ResultSet rs = st.executeQuery("SELECT flight_id,flight_name, passanger_name, destination, departure_time, arrival_time, duration, seat_capacity, available_seats, fare, status FROM pass");

    if(rs.last()) {
    	System.out.println("Last user"+rs.getString("flight_name"));
    }
    if(rs.absolute(3)) {
    	rs.updateInt("seat_capacity",3);
    	rs.updateRow();
    	System.out.println("third row is updated");
    }
    con.close();
}
    		
public static void main(String[] args) throws Exception{
scrollingpass();
}
}

