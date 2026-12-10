package q_10.correct;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Test {
    public static void read(Connection conn) throws SQLException {
        String sql = "SELECT * FROM food";
        try(PreparedStatement ps = conn.prepareStatement(sql)) {
            try (ResultSet rs = ps.executeQuery()) {
                while(rs.next()) {
                    System.out.println(String.format("id:%d, name:%s, amount:%.2f", rs.getInt(1), rs.getString(2), rs.getDouble(3)));
                }
            }
        }
    }


    public static void main(String[] args) throws SQLException  {
        String url = "jdbc:hsqldb:file:data/q_10/q_10";
        String sql = "UPDATE food SET amount = amount + 1";
        try (Connection conn = DriverManager.getConnection(url)) {
            var ps = conn.prepareStatement(sql);
            var result = ps.executeUpdate();
            System.out.println(result);
            read(conn);
        }
    }

}
