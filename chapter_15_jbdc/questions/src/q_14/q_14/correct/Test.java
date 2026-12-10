package q_14.correct;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Types;

public class Test {

    public static void read(Connection conn) throws SQLException {
        String sql = "{?= call learn(?,?)}";
        try (var cs = conn.prepareCall(sql)) {
            cs.setInt(1, 5);
            cs.registerOutParameter(2, Types.INTEGER);
            cs.execute();
            System.out.println(cs.getInt(2));
        }
    }

    public static void main(String[] args) throws SQLException {
        String url = "jdbc:hsqldb:file:data/q_14/q_14";
        try (Connection conn = DriverManager.getConnection(url)) {
            read(conn);
        }
        
    }
    
}
