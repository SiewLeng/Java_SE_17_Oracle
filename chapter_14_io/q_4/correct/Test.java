package q_4.correct;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Test {

    public void removeBadFile(Path path) throws IOException {
        if (Files.isDirectory(path)) {
            System.out.println(Files.deleteIfExists(path)? "Success" : "Try Again");
        }
    }

    public static void main(String[] args) throws IOException {
        Path emptyFolder = Path.of("./q_4/empty_folder");
        Path nonEmptyFolder = Path.of("./q_4/non_empty_folder");
        Path nonExistingFolder = Path.of("./q_4/non_existing");
        Test t = new Test();
        // t.removeBadFile(emptyFolder);
        // t.removeBadFile(nonEmptyFolder);
        t.removeBadFile(nonExistingFolder);
    }
}
