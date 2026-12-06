package q_21;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Collectors;

public class Main {

    public static void run(int depth) throws IOException {
        var f = Path.of(".");
        try (var m = 
            Files.find(f, depth, (p, a) -> a.isSymbolicLink())
        ) {
            m.map(s -> s.toString()) //Stream<String>
            .collect(Collectors.toList()) // List<String>
            .stream() // Stream<String>
            .filter(s -> s.endsWith(".txt"))
            .forEach(System.out::println);
        }
    }

    public static void main(String[] args) throws IOException  {
        run(100);
    }
    
}
