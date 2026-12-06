package q_19;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {

    public static void run() throws IOException{
        var p1 = Path.of("./q_19/lizard", ".").resolve(Path.of("walking.txt"));
        var p2 = new File("./q_19/lizard/././actions/../walking.txt").toPath();
        System.out.print(Files.isSameFile(p1,p2)); // can throw NoSuchFileException 
        System.out.print(" ");
        System.out.print(p1.equals(p2));
        System.out.print(" ");
        System.out.print(Files.mismatch(p2, p2));
    }

    public static void main(String[] args) throws IOException {
        run();
    }
    
}
