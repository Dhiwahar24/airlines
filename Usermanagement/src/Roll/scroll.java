package Roll;
import java.sql.*;
public class scroll {
	
	public  static void scroll() throws Exception{
		String url = "jdbc:mysql://127.0.0.1:3306/lists";
		String username = "root";
		String password = "1234";
		
		Connection con = DriverManager.getConnection(url, username, password);
		DatabaseMetaData dbmd=con.getMetaData();
		System.out.println("Database:"+dbmd.getDatabaseProductName());
		System.out.println("Version:"+dbmd.getDatabaseProductVersion());
		System.out.println("Driver:"+dbmd.getDriverName());
		System.out.println("user:"+dbmd.getUserName());
		System.out.println("Driver Version:"+dbmd.getDriverVersion());
	    Statement st=con.createStatement(
	    		ResultSet.TYPE_SCROLL_INSENSITIVE,
	    		ResultSet.CONCUR_UPDATABLE
	    		);
	    ResultSet rs=st.executeQuery("SELECT id, name, age FROM name");
	    
	    if(rs.last()) {
	    	System.out.println("Last user"+rs.getString("name"));
	    }
	    if(rs.first()) {
	    	rs.updateInt("age",55);
	    	rs.updateRow();
	    	System.out.println("First row is updated");
	    }
	    con.close();
	}
	    		
public static void main(String[] args) throws Exception{
	scroll();
}
}