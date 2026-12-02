package q_4.incorrect;

import java.nio.file.Files;
import java.nio.file.Path;

public class Test {

    public void removeBadFile(Path path) {
        if (Files.isDirectory(path)) {
            System.out.println(Files.deleteIfExists(path)? "Success" : "Try Again");
        }
    }

    public static void main(String[] args) {
        Path emptyFolder = Path.of("./q_4/empty_folder");
        Path nonEmptyFolder = Path.of("./q_4/non_empty_folder");
        Test t = new Test();
        t.removeBadFile(emptyFolder);
        t.removeBadFile(nonEmptyFolder);
    }
}
