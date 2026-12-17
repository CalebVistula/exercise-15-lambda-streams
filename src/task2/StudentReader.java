package task2;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class StudentReader {

    public static List<Student> readStudents(String fileName) {
        List<Student> students = new ArrayList<>();
        Path path = Path.of(fileName);

        try {
            Charset charset = detectCharset(path);

            try (BufferedReader reader = Files.newBufferedReader(path, charset)) {
                String line;
                while ((line = reader.readLine()) != null) {
                    line = line.replace("\uFEFF", "").trim();
                    if (line.isBlank()) {
                        continue;
                    }

                    String[] parts = line.split("\\t+|;|,");
                    if (parts.length < 3) {
                        parts = line.split("\\s+");
                    }
                    if (parts.length < 3) {
                        System.out.println("Skipped incorrect line: " + line);
                        continue;
                    }

                    try {
                        String surname = parts[0].trim();
                        String name = parts[1].trim();
                        int score = Integer.parseInt(parts[parts.length - 1].trim());
                        students.add(new Student(name, surname, score));
                    } catch (NumberFormatException e) {
                        System.out.println("Skipped line with incorrect score: " + line);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error while reading the file: " + e.getMessage());
        }

        return students;
    }

    private static Charset detectCharset(Path path) throws IOException {
        byte[] bytes = Files.readAllBytes(path);
        if (bytes.length >= 2) {
            boolean littleEndianBom = bytes[0] == (byte) 0xFF && bytes[1] == (byte) 0xFE;
            boolean bigEndianBom = bytes[0] == (byte) 0xFE && bytes[1] == (byte) 0xFF;
            if (littleEndianBom || bigEndianBom) {
                return StandardCharsets.UTF_16;
            }
        }
        return StandardCharsets.UTF_8;
    }
}