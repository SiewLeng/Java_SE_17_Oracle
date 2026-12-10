package q_20.incorrect;

import java.sql.Connection;
import java.sql.DriverManager;

public class Test {

    public static void main(String[] args) throws Exception {
        String url = "jdbc:hsqldb:file:data/q_20/q_20";
        try (Connection conn = DriverManager.getConnection(url)) {
            var ps = conn.prepareStatement();
            var rs = ps.executeQuery("SELECT * FROM names");
            while (rs.next()) {
                System.out.println(rs.getInteger(1));
            }
        }
    }
    
}
