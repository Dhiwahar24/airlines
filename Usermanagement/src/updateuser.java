import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
public class updateuser {
public static void update() throws Exception{
	String url="jdbc:mysql://127.0.0.1:3306/student";
	String username="root";
	String password="1234";
	String Query="update list set email='test123@gmail.com'where id=101";
	Connection con=DriverManager.getConnection(url,username,password);
    PreparedStatement pst= con.prepareStatement(Query);
    pst.executeUpdate();
    con.close();
}
public static void main(String[]args)throws Exception{
	update();
}
}

//public class Deleteuser {
//	public  static void delete() throws Exception{
//		String url = "jdbc:mysql://127.0.0.1:3306/jdbcuser";
//		String username = "root";
//		String password = "0211";
//		String Query = "delete from sample  where id = 101";
//		Connection con = DriverManager.getConnection(url, username, password);
//	    PreparedStatement pst = con.prepareStatement(Query);
//	    pst.executeUpdate();
//	    con.close();
//	}
//	public static void main(String[] args) throws Exception{
//		delete();
//	}
//}