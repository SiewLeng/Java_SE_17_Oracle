package q_9;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {

    public static void main(String[] args) throws Exception {
        String url = "jdbc:hsqldb:file:data/q_9/q_9";
        try (Connection conn = DriverManager.getConnection(url);
            Statement stmt = conn.createStatement()) {
 
            dropExisting(conn);
            createTables(conn);
 
            printCount(conn, "SELECT count(*) FROM enrichments");
        }
    }

    private static void dropExisting(Connection conn) throws SQLException {
        run(conn, "DROP TABLE enrichments IF EXISTS");
        
    }
 
    private static void createTables(Connection conn) throws SQLException {
        run(conn, """
                CREATE TABLE enrichments (
                  id INTEGER PRIMARY KEY,
                  toy VARCHAR(255),
                  animal VARCHAR(255))""");
 
        run(conn, "INSERT INTO enrichments VALUES (1, 'lego', 'bat')");
        run(conn, "INSERT INTO enrichments VALUES (2, 'lego', 'rat')");
        run(conn, "INSERT INTO enrichments VALUES (3, 'lego', 'snake')");
    }
 
    private static void run(Connection conn, String sql) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.executeUpdate();
        }
    }
 
    private static void printCount(Connection conn, String sql) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            rs.next();
            System.out.println(rs.getInt(1));
        }
    }
    
}
