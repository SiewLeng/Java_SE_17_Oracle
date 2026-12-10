package q_6;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Test {

    public static void update(Connection conn) throws SQLException  {
        conn.setAutoCommit(true);

        String sql = "INSERT INTO games VALUES(3, 'Jenga')";

        try (PreparedStatement ps = conn.prepareStatement(sql,
            ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY)) {
            ps.executeUpdate();
        } 

        conn.setAutoCommit(false); 
        // the above statement has been committed. 
        // so rollback has no effect on the above statement
        // the below statement will not be automatically committed

        sql = "INSERT INTO games VALUES(4, 'taichi')";

        try (PreparedStatement ps = conn.prepareStatement(sql,
            ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY)) {
            ps.executeUpdate();
        } 

        conn.rollback(); // cannot rollback statements that already committed
    }

    public static void read(Connection conn) throws SQLException  {
        String sql = "SELECT * FROM games";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs  = ps.executeQuery();
            while (rs.next()) {
                System.out.println(String.format("id:%d, name:%s", rs.getInt(1), rs.getString(2)));
            }
        } 
    }
    
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:hsqldb:file:data/q_6/q_6";
        try (Connection conn = DriverManager.getConnection(url)) {
            update(conn);
            read(conn);
        }
        
    }
}
