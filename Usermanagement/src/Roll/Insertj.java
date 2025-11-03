package Roll;
import java.sql.*;
public class Insertj {
	
	public  static void insertj() throws Exception{
		String url = "jdbc:mysql://127.0.0.1:3306/lists";
		String username = "root";
		String password = "1234";
		
		Connection con = DriverManager.getConnection(url, username, password);
		con.setAutoCommit(false);
		try {
			String Queryin="insert into name values(?,?,?)";
			String Queryup="update name set name=? where id=?";
		    PreparedStatement pst = con.prepareStatement(Queryin);
		    PreparedStatement pst2 = con.prepareStatement(Queryup);
		    pst.setInt(1, 101);
		    pst.setString(2, "test2");
		    pst.setInt(3,20);
		    pst.executeUpdate();
		    
		    pst2.setString(1, "Dhiwa");
		    pst2.setInt(2, 101);
		    pst2.executeUpdate();
		    con.commit();
		    System.out.println("Transaction successfull");
		    
		}catch(SQLException e) {
			con.rollback();
			System.out.println("Transaction failed");
			e.printStackTrace();
		}finally{
			con.setAutoCommit(true);
		}
	}
public static void main(String[] args) throws Exception{
	insertj();
}
}