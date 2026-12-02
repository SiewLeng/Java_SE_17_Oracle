package q_8.correct_1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class Main {
    public void printData(Path path) throws IOException {
        Files.lines(path)
            .flatMap(p -> {
                // System.out.println("flatMap: " + p);
                return Stream.of(p.split(",")); 
                // p.split(",") return array of String
                // Stream(array of String) return Stream<String>
            })
            .map(q -> q.toUpperCase())
            .forEach(System.out::println);
    }

    public static void main(String[] args) throws IOException {
        new Main().printData(Path.of("./q_8/fox/food- schedule.csv"));
    }
    
}
