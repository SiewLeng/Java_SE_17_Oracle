package q_20.correct;

import java.sql.Connection;
import java.sql.DriverManager;

public class Test {

    public static void main(String[] args) throws Exception {
        String url = "jdbc:hsqldb:file:data/q_20/q_20";
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "SELECT * FROM names";
            var ps = conn.prepareStatement(sql);
            var rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getInt(1));
            }
        }
    }
    
}
