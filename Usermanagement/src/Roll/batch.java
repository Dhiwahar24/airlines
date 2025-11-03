package Roll;
import java.sql.*;
public class batch {
	
	public  static void batch() throws Exception{
		String url = "jdbc:mysql://127.0.0.1:3306/lists";
		String username = "root";
		String password = "1234";
		
		Connection con = DriverManager.getConnection(url, username, password);
		con.setAutoCommit(false);
		try(Statement st = con.createStatement()) {
			st.addBatch("insert into name values(104,'test4',20)");
			st.addBatch("insert into name values(105,'test5',30)");
			st.addBatch("insert into name values(106,'test6',40)");
			
			int [] results = st.executeBatch();
		    System.out.println("Batch Sucessfully : "+results.length);
		    con.commit();
		    
		}catch(SQLException e) {
			con.rollback();
			System.out.println("Batch Failed");
			e.printStackTrace();
		}finally{
			con.setAutoCommit(true);
		}
	}
public static void main(String[] args) throws Exception{
	batch();
}
}