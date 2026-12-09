package q_4.correct;

import java.sql.DriverManager;
import java.sql.SQLException;

public class Test {

    public static void read() throws SQLException {
        String url = "jdbc:hsqldb:file:data/q_4/q_4";
        var conn = DriverManager.getConnection(url);
        var ps = conn.prepareStatement(
            "SELECT count(*) FROM animals");
        var rs = ps.executeQuery();
        if (rs.next()) System.out.println(rs.getInt(1)); 
    }

    public static void main(String[] args) throws SQLException {
        read();
    }
    
}