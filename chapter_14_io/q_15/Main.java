package q_15;

import java.io.File;
import java.nio.file.Path;

public class Main {
    public static void run() {
        // workingDirectoryPath is equal to /weather in question 
        // q_15 is equal to winter folder in question
        String workingDirectoryPath = "C:/Users/LENOVO/code/Java_SE_17_Oracle/chapter_14_io"; 

        // option B
        File f1 = new File(workingDirectoryPath + "/q_15/snow.dat");
        System.out.println("f1: " + f1.getAbsolutePath());
        
        // option D
        File f2 = new File("chapter_14_io", "/q_15/snow.dat");
        // child is always relative to parent, child path with or without slash is okay.
        System.out.println("f2: " + f2.getAbsolutePath());
        
        // option E
        String parentPath = workingDirectoryPath + "/q_15";
        File f3 = new File(new File(parentPath), "snow.dat");
        // child is always relative to parent, child path with or without slash is okay.
        System.out.println("f3: " + f3.getAbsolutePath());

        // option F
        File f4 = Path.of(workingDirectoryPath + "/q_15/snow.dat").toFile();
        System.out.println("f4: " + f4.getAbsolutePath());

    }

    public static void main(String[] args) {
        run();
    }
    
}
