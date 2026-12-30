package playground.java.exceptions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileReading {
    static void main() {
        try {
            String content = readFile("README.md");
            System.out.println(content);
        } catch (IOException e) {
            System.out.println("파일을 읽을 수 없습니다.");
        }

    }

    static String readFile(String path) throws IOException {
        return Files.readString(Path.of(path));
    }
}
