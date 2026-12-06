package q_20;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class Main {

    public static void run() throws IOException {
        System.out.println("working directory: " + Path.of(".").toRealPath());
        String workingDirectory = "C:/Users/LENOVO/code/Java_SE_17_Oracle/chapter_14_io";
        Files.move(
            Path.of("monkey.txt"),
            Paths.get(workingDirectory + "/q_20/animals"),
            StandardCopyOption.ATOMIC_MOVE,
            LinkOption.NOFOLLOW_LINKS
        );
    }

    public static void main(String[] args) throws IOException {
        run();
    }

}