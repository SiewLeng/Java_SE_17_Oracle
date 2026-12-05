package q_10.incorrect;

import java.nio.file.FileSystem;
import java.nio.file.Path;

public class Main {
    public static void run() {
        Path p1 = new Path("jaguar.txt");
        Path p2 = Path.get("cats","lynx.txt");
        Path p3 = new FileSystem().getPath("lion");
    }

    public static void main(String[] args) {
        run();
    }
    
}
