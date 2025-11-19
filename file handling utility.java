
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class FileOperationsDemo {

    public static void main(String[] args) {
        Path filePath = Path.of("example.txt");

        try {
            // ---- 1. WRITE INITIAL CONTENT ----
            String initialContent = "Hello! This file was created by Java.\n";
            Files.writeString(filePath, initialContent);
            System.out.println("Initial content written to file.");

            // ---- 2. READ CONTENT ----
            System.out.println("\n--- Reading File ---");
            List<String> lines = Files.readAllLines(filePath);
            lines.forEach(System.out::println);

            // ---- 3. APPEND CONTENT ----
            String additionalContent = "\nThis line was appended to the file.";
            Files.writeString(filePath, additionalContent, StandardOpenOption.APPEND);
            System.out.println("\nAdditional content appended.");

            // ---- 4. MODIFY / OVERWRITE ENTIRE FILE ----
            String modifiedContent = """
                    FILE MODIFIED!
                    All previous content has been replaced.
                    This demonstrates overwriting the file.
                    """;
            Files.writeString(filePath, modifiedContent, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println("\nFile content overwritten.");

            // ---- 5. READ MODIFIED CONTENT ----
            System.out.println("\n--- Reading Modified File ---");
            Files.readAllLines(filePath).forEach(System.out::println);

        } catch (IOException e) {
            System.err.println("An error occurred while working with the file.");
            e.printStackTrace();
        }
    }
}