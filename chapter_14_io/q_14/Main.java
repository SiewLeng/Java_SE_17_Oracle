package q_14;

import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {

    public static void run() {
        var p1 = Path.of("/zoo/./bear", "../food.txt");
        var p5 = p1.normalize().relativize(Path.of("/lion"));
        System.out.println("p1:  " + p1);
        System.out.println("p5:  " + p5);

        var p2 = Path.of("/zoo/animals/bear/koala/food.txt");
        System.out.println("p2.subpath(1,3).getName(1): " + p2.subpath(1,3).getName(1));
        
        var p3 = Path.of("/pets/../cat.txt"); // absolute path 
        var p4 = Paths.get("./dog.txt"); // relative path
        System.out.println("p4.resolve(p3): " + p4.resolve(p3));
    }

    public static void main(String[] args) {
        run();
    }
    
}
