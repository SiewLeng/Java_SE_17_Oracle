package q_18.correct;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Test {

    public static void update(Connection conn) throws SQLException {
        String insert = "INSERT INTO species VALUES (3, 'Ant', .05)";
        String select = "SELECT count(*) FROM species";
        try (var ps = conn.prepareStatement(insert)) {
            ps.executeUpdate();
        }
        try (var ps = conn.prepareStatement(select)) {
            var rs = ps.executeQuery();
            while (rs.next())
                System.out.println(rs.getInt(1));
        }
    }

    public static void main(String[] args) throws SQLException {
        String url = "jdbc:hsqldb:file:data/q_18/q_18";
        try (Connection conn = DriverManager.getConnection(url)) {
            update(conn);
        }
    }
    
}
