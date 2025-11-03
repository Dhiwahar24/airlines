import java.sql.*;
public class getuser {
public static void get()throws Exception{
	String url="jdbc:mysql://127.0.0.1:3306/student";
	String username="root";
	String password="1234";
	String Query="select*from list where id=102";
	Connection con = DriverManager.getConnection(url,username,password);
	Statement st=con.createStatement();
	ResultSet rs=st.executeQuery(Query);
	while(rs.next()) {
		System.out.println("user id:"+rs.getInt(1));
		System.out.println("user name:"+rs.getString(2));
		System.out.println("user email:"+rs.getString(3));
	}
}
public static void main (String[]args)throws Exception{
	get();
}
}
