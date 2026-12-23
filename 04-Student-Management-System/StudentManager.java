import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class StudentManager {
    private Map<Integer, Student> students = new HashMap<>();
    private final String fileName = "students_records.txt";

    public StudentManager() {
        loadFromFile();
    }

    public void addStudent(Student student) throws InvalidStudentDataException {
        if (students.containsKey(student.getId())) {
            throw new InvalidStudentDataException("Student ID " + student.getId() + " already exists.");
        }
        if (student.getMarks() < 0 || student.getMarks() > 100) {
            throw new InvalidStudentDataException("Marks must be between 0 and 100.");
        }
        students.put(student.getId(), student);
        saveToFile();
        System.out.println("Student added successfully.");
    }

    public void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        for (Student s : students.values()) {
            System.out.println(s);
        }
    }

    public void updateStudent(int id, String newName, String newCourse, double newMarks)
            throws InvalidStudentDataException {
        Student s = students.get(id);
        if (s == null) {
            throw new InvalidStudentDataException("Student ID " + id + " not found.");
        }
        if (newMarks < 0 || newMarks > 100) {
            throw new InvalidStudentDataException("Marks must be between 0 and 100.");
        }
        s.setName(newName);
        s.setCourse(newCourse);
        s.setMarks(newMarks);
        saveToFile();
        System.out.println("Student updated successfully.");
    }

    public void deleteStudent(int id) throws InvalidStudentDataException {
        if (students.remove(id) == null) {
            throw new InvalidStudentDataException("Student ID " + id + " not found.");
        }
        saveToFile();
        System.out.println("Student deleted successfully.");
    }

    private void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Student s : students.values()) {
                writer.write(s.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving records: " + e.getMessage());
        }
    }

    private void loadFromFile() {
        File file = new File(fileName);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    String course = parts[2];
                    double marks = Double.parseDouble(parts[3]);
                    students.put(id, new Student(id, name, course, marks));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading records: " + e.getMessage());
        }
    }
}
