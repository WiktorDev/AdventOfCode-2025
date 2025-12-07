package pl.ycode.aoc.utils;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FileUtils {
    public static InputStream loadFile(String fileName) {
        try {
            InputStream inputStream = Thread.currentThread()
                    .getContextClassLoader()
                    .getResourceAsStream(fileName);
            if (inputStream != null) return inputStream;

            Path path = Path.of(fileName);
            if (Files.exists(path)) {
                return Files.newInputStream(path);
            }

            throw new FileNotFoundException("File not found! " + fileName);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static List<String> readLines(String fileName)  {
        try (InputStream inputStream = loadFile(fileName)) {
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            List<String> lines = new ArrayList<>();
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
            return lines;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String readLine(String fileName)  {
        try (InputStream inputStream = loadFile(fileName)) {
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            return reader.readLine();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
