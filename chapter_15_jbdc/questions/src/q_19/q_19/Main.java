package q_19;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {
    
    public static void main(String[] args) throws Exception {
        String url = "jdbc:hsqldb:file:data/q_19/q_19";
        try (Connection conn = DriverManager.getConnection(url);
            Statement stmt = conn.createStatement()) {
 
            dropExisting(conn);
            createTables(conn);
 
            printCount(conn, "SELECT count(*) FROM habitats");
        }
    }

    private static void dropExisting(Connection conn) throws SQLException {
        run(conn, "DROP TABLE habitats IF EXISTS");
    }
 
    private static void createTables(Connection conn) throws SQLException {
        run(conn, """
                CREATE TABLE habitats (
                  id INTEGER PRIMARY KEY,
                  environment VARCHAR(255))""");
 
        run(conn, "INSERT INTO habitats VALUES (1, 'snow')");
        run(conn, "INSERT INTO habitats VALUES (2, 'water')");
        run(conn, "INSERT INTO habitats VALUES (3, 'mud')");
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
