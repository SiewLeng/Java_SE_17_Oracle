package q_7;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Main {

    public static void run() throws IOException{
        var path = Paths.get("./q_7/kang");
        if (Files.isDirectory(path) && Files.isSymbolicLink(path))
            Files.createDirectory(path.resolve("joey"));
    }

    public static void main(String[] args) throws IOException {
        run();
    }
    
}
