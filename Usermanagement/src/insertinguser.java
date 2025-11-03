import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.*;
public class insertinguser {
	
	public  static void insertinguser() throws Exception{
		String url = "jdbc:mysql://127.0.0.1:3306/college";
		String username = "root";
		String password = "1234";
		String Query = "insert into note values(?,?,?)";
		Connection con=DriverManager.getConnection(url,username,password);
	    PreparedStatement pst= con.prepareStatement(Query);
	    pst.setInt(1, 103);
	    pst.setString(2, "dhi3");
	    pst.setString(3,"dhi3@gmail.com");
	    pst.executeUpdate();
	    con.close();
	}
public static void main(String[] args) throws Exception{
	insertinguser();
}
}