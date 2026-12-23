import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;

public class CollectionsDemo {
    public static void main(String[] args) {
        ArrayList<String> subjects = new ArrayList<>();
        subjects.add("Java");
        subjects.add("SQL");
        subjects.add("Data Structures");
        Collections.sort(subjects);
        System.out.println("Sorted Subjects (ArrayList): " + subjects);

        HashSet<String> uniqueEmails = new HashSet<>();
        uniqueEmails.add("arun@example.com");
        uniqueEmails.add("priya@example.com");
        uniqueEmails.add("arun@example.com");
        System.out.println("Unique Emails (HashSet): " + uniqueEmails);

        HashMap<Integer, String> studentMap = new HashMap<>();
        studentMap.put(101, "Arun");
        studentMap.put(102, "Priya");
        studentMap.put(103, "Karthik");
        System.out.println("Student 102 (HashMap): " + studentMap.get(102));
    }
}
