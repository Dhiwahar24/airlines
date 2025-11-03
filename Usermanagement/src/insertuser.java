import java.sql.*;
public class insertuser {
public static void insert() throws Exception{
	String url="jdbc:mysql://127.0.0.1:3306/student";
	String username="root";
	String password="1234";
	String Query="insert into list values(?,?,?)";
	Connection con=DriverManager.getConnection(url,username,password);
    PreparedStatement pst= con.prepareStatement(Query);
    pst.setInt(1, 103);
    pst.setString(2, "test5");
    pst.setString(3,"dardhiwa@gmail.com");
    pst.executeUpdate();
    con.close();
}
public static void main(String[]args)throws Exception{
	insert();
}
}
