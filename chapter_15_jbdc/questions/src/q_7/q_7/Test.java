package q_7;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Test {
    public static void read(Connection conn) throws SQLException {
        String sql = "SELECT * FROM names";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            System.out.println(String.format("id:%d, name:%s", rs.getObject(1), rs.getString(3)));
        }
    }

    public static void main(String[] args) throws SQLException {
        var sql = "UPDATE names SET name = 'Animal'";
        String url = "jdbc:hsqldb:file:data/q_7/q_7";
        try (var conn = DriverManager.getConnection(url)) {
            var ps = conn.prepareStatement(sql);
            var result = ps.executeUpdate();
            System.out.println(result);
            read(conn);
        } 
    }
    
}
