package q_9.incorrect;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Test {

    public static void read(Connection conn) throws SQLException {
        String sql = "SELECT toy FROM enrichment WHERE animal = ?";
        try (var ps = conn.prepareStatement(sql)) {
            try (var rs = ps.executeQuery()) {
                while(rs.next()) 
                    System.out.println(rs.getString(1));
            }
        }
    }

    public static void main(String[] args) throws SQLException {
        String url = "jdbc:hsqldb:file:data/q_9/q_9";
        try (Connection conn = DriverManager.getConnection(url)) {
            read(conn);
        }
    }

    
}
