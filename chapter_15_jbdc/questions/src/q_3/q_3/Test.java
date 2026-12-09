package q_3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Test {

    public static void update(Connection conn) throws SQLException {
        var sql = """
                UPDATE habitats SET environment = null 
                WHERE environment = ? """;
        try (var ps = conn.prepareStatement(sql)) {
            ps.setString(1, "snow");
            ps.executeUpdate();
        } 
    }

     public static void read(Connection conn) throws SQLException {
        var sql = """
            SELECT * FROM habitats""";
        try (var ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                System.out.println(String.format(
                    "key: %d, enviroment: %s", rs.getInt(1), rs.getString(2)
                ));
            }
        } 
    }

    public static void main(String[] args) throws SQLException {
        String url = "jdbc:hsqldb:file:data/q_3/q_3";
        try (Connection conn = DriverManager.getConnection(url)) {
            read(conn);
            update(conn);
            System.err.println("-----------------------");
            read(conn);
        } 
    }
    
}
