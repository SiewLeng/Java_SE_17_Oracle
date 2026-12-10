package q_8;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class Test {

public static void read(Connection conn) throws SQLException {
        String sql = "{call learn(?)}";
        try (var cs = conn.prepareCall(sql)) {
            cs.setString(1, "Zoe");
            try (var rs = cs.executeQuery()) {
                while(rs.next()) 
                    System.out.println(rs.getString(3));
            }
        }
    }

    public static void main(String[] args) throws SQLException {
        String url = "jdbc:hsqldb:file:data/q_8/q_8";
        try (Connection conn = DriverManager.getConnection(url)) {
            read(conn);
        }
    
    }

}
