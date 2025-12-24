import java.io.*;
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        String filename = "studentsGroup1.txt";

        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("File not found! Looked for: " + file.getAbsolutePath());
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length != 3) continue; // skip malformed lines
                String name = parts[0].trim();
                String surname = parts[1].trim();
                int score = Integer.parseInt(parts[2].trim());
                students.add(new Student(name, surname, score));
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        if (students.isEmpty()) {
            System.out.println("No students loaded from: " + filename);
            return;
        }

        System.out.println("Students with score 5:");
        students.stream()
                .filter(s -> s.getScore() == 5)
                .forEach(System.out::println);

        double average = students.stream()
                .mapToInt(Student::getScore)
                .average()
                .orElse(0);
        System.out.println("Average score: " + average);

        long count = students.stream()
                .filter(s -> s.getScore() == 5)
                .count();
        System.out.println("Number of students with score 5: " + count);
    }
}
