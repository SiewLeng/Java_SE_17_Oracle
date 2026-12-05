package q_12.correct;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.BasicFileAttributes;

public class Main {
    public static void run() throws IOException {
        var p = Paths.get("q_12/sloth.schedule");
        var a = Files.readAttributes(p, BasicFileAttributes.class);
        Files.createDirectories(p.resolve(".backup"));
        if (a.size() > 0 && a.isDirectory()) {
            var b = Files.getFileAttributeView(p, BasicFileAttributeView.class);
            b.setTimes(null, null, null);
        }
    }

    public static void main(String[] args) throws IOException {
        run();
    }
    
}
