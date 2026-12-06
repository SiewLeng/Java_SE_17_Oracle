package q_18;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;

public class Main {
    public static void runDoesNotSupportMark() throws IOException {
        try (var reader = new FileInputStream("./q_18/data.txt")) {
            var sb = new StringBuilder();
            sb.append((char)reader.read());
            reader.mark(10);
            for (int i = 0; i < 2; i++) {
                sb.append((char)reader.read());
                reader.skip(2);
            }
            reader.reset();
            reader.skip(0);
            sb.append((char)reader.read());
            System.out.println(sb.toString());
        } 
    }

    public static void runSupportMark() throws IOException {
        try (var reader = new BufferedInputStream(
                new FileInputStream("./q_18/data.txt"))) {
            var sb = new StringBuilder();
            sb.append((char)reader.read());
            reader.mark(10);
            for (int i = 0; i < 2; i++) {
                sb.append((char)reader.read());
                reader.skip(2);
            }
            reader.reset();
            reader.skip(0);
            sb.append((char)reader.read());
            System.out.println(sb.toString());
        } 
    }

    public static void main(String[] args) throws IOException {
        // runSupportMark();
        runDoesNotSupportMark();
    }
    
}
