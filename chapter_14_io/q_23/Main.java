package q_23;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {

    public static void run() throws IOException {
        String workingDirectory = "C:/Users/LENOVO/code/Java_SE_17_Oracle/chapter_14_io";
        var x = Path.of(workingDirectory + "/q_23/subfolder/..");  // valid file path
        // var x = Path.of(workingDirectory + "/q_0/subfolder/.."); // invalid file path
        Files.walk(x.toRealPath().getParent()) // x.toRealPath() throws NoSuchFileException
        .map(p -> p.toAbsolutePath().toString())
        .filter(s -> s.endsWith(".java"))
        .forEach(System.out::println);

    }

    public static void main(String[] args) throws IOException {
        run();
    }
    
}
