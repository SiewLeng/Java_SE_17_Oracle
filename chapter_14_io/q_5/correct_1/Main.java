package q_5.correct_1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {

    public static void run() throws IOException {
        Path path = Path.of("./q_5/animals");
        try(var z = Files.walk(path)){
            boolean b = z
                .peek(p -> System.out.println(p))
                .filter(p -> !path.equals(p) && Files.isDirectory(p))
                .findFirst().isPresent();
            System.out.print(b ? "No Sub": "Has Sub");
        } 
    }

    public static void main(String[] args) throws IOException {
        run();
    }

    
}
