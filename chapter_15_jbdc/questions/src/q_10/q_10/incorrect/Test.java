package q_10.incorrect;

import java.sql.Connection;
import java.sql.DriverManager;

public class Test {

    public static void main(String[] args)  {
        String url = "jdbc:hsqldb:file:data/q_10/q_10";
        String sql = "UPDATE food SET amount = amount + 1";
        try (Connection conn = DriverManager.getConnection(url)) {
            var ps = conn.prepareStatement(sql);
            var result = ps.executeUpdate();
            System.out.println(result);
        }
    }

}
