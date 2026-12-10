package q_21;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Test {
    
    public static void read(Connection conn) throws SQLException {
        String sql = "SELECT * FROM exhibits";
        try(PreparedStatement ps = conn.prepareCall(sql)) {
            try (ResultSet rs = ps.executeQuery()) {
                while(rs.next()) {
                    System.out.println(String.format("id: %d, name: %s, num acres:%.2f", rs.getInt(1), rs.getString(2), rs.getDouble(3)));
                }
            }
        }
    }

    public static void update_1(Connection conn) throws SQLException {
        conn.setAutoCommit(false);

        String sql = "INSERT INTO exhibits VALUES(3, 'Test', 2.0)";
        try(PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.executeUpdate();
        }

        conn.setAutoCommit(true);
    }

     public static void update_2(Connection conn) throws SQLException {
        conn.setAutoCommit(false);

        String sql = "INSERT INTO exhibits VALUES(3, 'Test', 2.0)";
        try(PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.executeUpdate();
        }

        // conn.setAutoCommit(true);;
    }

    public static void main(String[] args) throws SQLException {
        String url = "jdbc:hsqldb:file:data/q_21/q_21";
        try (Connection conn = DriverManager.getConnection(url)) {
            read(conn);
            update_2(conn);
            System.out.println("----------------------");
            read(conn);
        }
    }
    
}
