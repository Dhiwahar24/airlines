import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.*;
public class updatinguser {
	
	public  static void updatinguser() throws Exception{
		String url = "jdbc:mysql://127.0.0.1:3306/college";
		String username = "root";
		String password = "1234";
		String Query = "update note set email='test123@gmail.com'where id=101";
		Connection con=DriverManager.getConnection(url,username,password);
	    PreparedStatement pst= con.prepareStatement(Query);
	    pst.executeUpdate();
	    con.close();
	}
public static void main(String[] args) throws Exception{
	updatinguser();
}
}