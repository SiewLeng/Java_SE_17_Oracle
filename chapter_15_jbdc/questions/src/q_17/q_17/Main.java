package q_17;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {

    public static void main(String[] args) throws Exception {
        String url = "jdbc:hsqldb:file:data/q_17/q_17";
        try (Connection conn = DriverManager.getConnection(url);
            Statement stmt = conn.createStatement()) {
 
            dropExisting(conn);
            createTables(conn);

            printCount(conn, "SELECT count(*) FROM counts");
        }
    }

    private static void dropExisting(Connection conn) throws SQLException {
        run(conn, "DROP TABLE counts IF EXISTS");
        
    }
 
    private static void createTables(Connection conn) throws SQLException {
        run(conn, """
                CREATE TABLE counts (
                  num INTEGER PRIMARY KEY)""");
 
        run(conn, "INSERT INTO counts VALUES (1)");
        run(conn, "INSERT INTO counts VALUES (2)");
        run(conn, "INSERT INTO counts VALUES (3)");
        run(conn, "INSERT INTO counts VALUES (4)");
        run(conn, "INSERT INTO counts VALUES (5)");
        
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
