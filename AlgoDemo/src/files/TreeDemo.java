package files;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class TreeDemo {

    public static void main(String[] args) throws IOException {

        Files.walk(Path.of("C:\\Users\\monic\\eclipse-workspace\\Hexaware_Foundation_Training\\src"))
                .toList()
                .forEach(System.out::println);

    }
}