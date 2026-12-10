package q_10;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {

    public static void main(String[] args) throws Exception {
        String url = "jdbc:hsqldb:file:data/q_10/q_10";
        try (Connection conn = DriverManager.getConnection(url);
            Statement stmt = conn.createStatement()) {
 
            dropExisting(conn);
            createTables(conn);

            printCount(conn, "SELECT count(*) FROM food");
        }
    }

    private static void dropExisting(Connection conn) throws SQLException {
        run(conn, "DROP TABLE food IF EXISTS");
        
    }
 
    private static void createTables(Connection conn) throws SQLException {
        run(conn, """
                CREATE TABLE food (
                  id INTEGER PRIMARY KEY,
                  name VARCHAR(255),
                  amount DECIMAL(4,1))""");
 
        run(conn, "INSERT INTO food VALUES (1, 'banana', 100.5)");
        run(conn, "INSERT INTO food VALUES (2, 'apple', 200.5)");
        run(conn, "INSERT INTO food VALUES (3, 'cherry', 300.5)");
        run(conn, "INSERT INTO food VALUES (4, 'orange', 400.5)");
        run(conn, "INSERT INTO food VALUES (5, 'watermelon', 500.5)");
        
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