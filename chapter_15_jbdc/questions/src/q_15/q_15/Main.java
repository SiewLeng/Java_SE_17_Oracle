package q_15;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {

    public static void main(String[] args) throws SQLException {
        String url = "jdbc:hsqldb:file:data/q_15/q_15";
        try (Connection conn = DriverManager.getConnection(url);
            Statement stmt = conn.createStatement()) {
 
            dropExisting(conn);
            createTables(conn);
            createStoredProcedures(conn);
 
            printCount(conn, "SELECT count(*) FROM names");
        }
    }

    private static void dropExisting(Connection conn) throws SQLException {
        run(conn, "DROP PROCEDURE learn IF EXISTS");
        run(conn, "DROP TABLE names IF EXISTS");
        run(conn, "DROP TABLE exhibits IF EXISTS");
    }
 
    private static void createTables(Connection conn) throws SQLException {
        run(conn, """
                CREATE TABLE exhibits (
                  id INTEGER PRIMARY KEY,
                  name VARCHAR(255),
                  num_acres DECIMAL(4,1))""");
 
        run(conn, """
                CREATE TABLE names (
                   id INTEGER PRIMARY KEY,
                   species_id integer REFERENCES exhibits (id),
                   name VARCHAR(255))""");
        
 
        run(conn, "INSERT INTO exhibits VALUES (1, 'African Elephant', 7.5)");
        run(conn, "INSERT INTO exhibits VALUES (2, 'Zebra', 1.2)");
 
        run(conn, "INSERT INTO names VALUES (1, 1, 'Elsa')");
        run(conn, "INSERT INTO names VALUES (2, 2, 'Zelda')");
        run(conn, "INSERT INTO names VALUES (3, 1, 'Ester')");
        run(conn, "INSERT INTO names VALUES (4, 1, 'Eddie')");
        run(conn, "INSERT INTO names VALUES (5, 2, 'Zoe')");
    }
 
    private static void createStoredProcedures(Connection conn) throws SQLException {
        String inAndOutParam = """
                CREATE PROCEDURE learn(IN inNum INT, OUT outNum INT) 
                READS SQL DATA 
                BEGIN ATOMIC 
                    DECLARE v_db_species_id INT;
                    SELECT species_id 
                        INTO v_db_species_id
                        FROM names
                        WHERE id = inNum;
                    SET outNum = v_db_species_id; 
                END""";

        run(conn, inAndOutParam);
    }
 
    private static void run(Connection conn, String sql) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.executeUpdate();
        }
    }
 
    private static void printCount(Connection conn, String sql) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            rs.next();
            System.out.println(rs.getInt(1));
        }
    }
    
}