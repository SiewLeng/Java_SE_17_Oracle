package q_16;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {

    public static void main(String[] args) throws SQLException {
        String url = "jdbc:hsqldb:file:data/q_16/q_16";
        try (Connection conn = DriverManager.getConnection(url);
            Statement stmt = conn.createStatement()) {
 
            dropExisting(conn);
            createTables(conn);
 
            printCount(conn, "SELECT count(*) FROM toys");
        }
    }

    private static void dropExisting(Connection conn) throws SQLException {
        run(conn, "DROP TABLE toys IF EXISTS");
    }
 
    private static void createTables(Connection conn) throws SQLException {
        run(conn, """
                CREATE TABLE toys (
                    name VARCHAR(255),
                    id INTEGER PRIMARY KEY,
                    color VARCHAR(255))""");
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
