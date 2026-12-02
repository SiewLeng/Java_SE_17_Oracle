package q_8.incorrect;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class Main {
    public void printData(Path path) throws IOException {
        Files.readAllLines(path)
            .flatMap(p -> Stream.of(p.split(",")))
            .map(q -> q.toUpperCase())
            .forEach(System.out::println);
    }

    public static void main(String[] args) throws IOException {
        new Main().printData(Path.of("./q_8/fox/food- schedule.csv"));
    }
    
}
