package q_10.correct;

import java.io.File;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {

    public static void run() {
        Path p1 = FileSystems.getDefault().getPath("puma.txt");
        Path p2 = new File("tiger.txt").toPath();
        Path p3 = Paths.get("ocelot.txt");
        Path p4 = Path.of(Path.of(".").toUri());
        System.out.println(p1 + " " + p2 + " " + p3 + " " + p4);
    }

    public static void main(String[] args) {
        run();
    }
    
}