package q_5.correct_2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {

    public static void run() throws IOException {
        Path path = Path.of("./q_5/animals");
        try(var z = Files.find(path, 5, (p, a) -> !p.equals(path) && a.isDirectory())){
            boolean b = z
                .findFirst().isPresent();
            System.out.print(b ? "No Sub": "Has Sub");
        } 
    }

    public static void main(String[] args) throws IOException {
        run();
    }

    
}
