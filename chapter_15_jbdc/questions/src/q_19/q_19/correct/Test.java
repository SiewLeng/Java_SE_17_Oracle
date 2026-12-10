package q_19.correct;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Test {
    public static void read(Connection conn) throws SQLException {
        String sql = "SELECT * FROM habitats";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            System.out.println(String.format("id:%d, enviroment:%s", rs.getObject(1), rs.getString(2)));
        }
    }

    public static void update(Connection conn) throws SQLException {
        var sql = "UPDATE habitats SET environment = null WHERE environment = ?";
        try(var ps = conn.prepareStatement(sql)) {
            ps.setString(1, "snow");
            int num = ps.executeUpdate();
            System.out.println("num of rows updated: " + num);
        }
    }

    public static void main(String[] args) throws SQLException {
        String url = "jdbc:hsqldb:file:data/q_19/q_19";
        try (var conn = DriverManager.getConnection(url)) {
            read(conn);
            update(conn);
            System.out.println("--------------------");
            read(conn);
        } 
    }
    
}
