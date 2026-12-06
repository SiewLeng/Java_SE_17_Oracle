package q_24;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class Main {

    void copyIntoFlipDirectory(Path source) throws IOException {
        var dolphinDir = Path.of("./q_24/flip");
        dolphinDir = Files.createDirectories(dolphinDir);
        var n = Paths.get("sounds.txt");
        Files.copy(source, dolphinDir.resolve(n), StandardCopyOption.REPLACE_EXISTING);
        // Files.copy(source, dolphinDir.resolve(n)); // can throw FileAlreadyExistsException
    }

    public static void main(String[] args) throws IOException {
        new Main().copyIntoFlipDirectory(Path.of("./q_24/source.txt"));
    }
    
}
