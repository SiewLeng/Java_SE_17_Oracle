package q_15;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Test {

    public static void main(String[] args) throws SQLException {
        String url = "jdbc:hsqldb:file:data/q_15/q_15";
        try (Connection conn = DriverManager.getConnection(url)) {
            conn.setAutoCommit(false);
            var larry = conn.setSavepoint();
            var curly = conn.setSavepoint();
            var moe = conn.setSavepoint();
            var shemp = conn.setSavepoint();

            conn.rollback(shemp);
            conn.rollback(moe);
            conn.rollback(curly);
            // conn.rollback(curly); // cannot rollback same savepoint twice
            conn.rollback(larry);
        }
    }
    
}
