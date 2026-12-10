package q_16;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Test {

    public static void update(Connection conn) throws SQLException {
        var sql = "INSERT INTO toys VALUES(?, ?, ?)";
        try(var ps = conn.prepareStatement(sql)) {
            ps.setObject(3, "red");
            ps.setInt(2, 8);
            ps.setString(1, "ball");
            int num = ps.executeUpdate();
            System.out.println("num of rows inserted: " + num);
        }
    }

    public static void read(Connection conn) throws SQLException {
        String sql = "SELECT * FROM toys";
        try(PreparedStatement ps = conn.prepareCall(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println(String.format("name: %s, id: %d, color: %s", rs.getString(1), rs.getInt(2), rs.getString(3)));
            }
        }
    }

    public static void main(String[] args) throws SQLException {
        String url = "jdbc:hsqldb:file:data/q_16/q_16";
        try (Connection conn = DriverManager.getConnection(url)) {
            read(conn);
            update(conn);
            System.out.println("-----------------------");
            read(conn);
        }
    }
    
}
