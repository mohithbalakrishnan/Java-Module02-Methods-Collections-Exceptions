import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ExceptionsAndFileIODemo {

    public static void writeLog(String fileName, String message) throws IOException {
        try (FileWriter writer = new FileWriter(fileName, true)) {
            writer.write(message + System.lineSeparator());
        }
    }

    public static void readLog(String fileName) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            System.out.println("--- File Contents ---");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }

    public static void validateAge(int age) {
        if (age < 17) {
            throw new IllegalArgumentException("Age must be at least 17 for enrollment.");
        }
        System.out.println("Valid student age: " + age);
    }

    public static void main(String[] args) {
        String file = "notes.txt";
        try {
            validateAge(19);
            writeLog(file, "Student enrollment verified.");
            readLog(file);
        } catch (IllegalArgumentException e) {
            System.out.println("Validation Error: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        } finally {
            System.out.println("Execution completed.");
        }
    }
}
