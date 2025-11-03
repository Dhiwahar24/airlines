package Airlines;
import java.sql.*;

public class updateair {

    public static void updateair() throws Exception {
        String url = "jdbc:mysql://127.0.0.1:3306/airline";
        String username = "root";
        String password = "1234";

        Connection con = DriverManager.getConnection(url, username, password);
        con.setAutoCommit(false);

        try (Statement st = con.createStatement()) {
            st.addBatch("insert into flight values(3,'emirates','linga','japan','2025-12-01 01:00:00','2025-12-01 02:00:00','1h 00m','100','10','10.00','Schedule')");
            st.addBatch("insert into flight values(4,'emirates','sparky','japan','2025-12-01 01:00:00','2025-12-01 02:00:00','1h 00m','100','10','10.00','Schedule')");
            
            int[] results = st.executeBatch();
            System.out.println("Batch Successfully Executed: " + results.length);
            con.commit();

        } catch (SQLException e) {
            con.rollback();
            System.out.println("Batch Failed");
            e.printStackTrace();
        } finally {
            con.setAutoCommit(true);
        }
    }

    public static void main(String[] args) throws Exception {
        updateair();
    }
}