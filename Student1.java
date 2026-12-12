import java.io.*;
import java.util.*;

class Student1 {
    private final String name;
    private final int marks;

    Student1(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public String toCsv() {
        return name + "," + marks;
    }

    @Override
    public String toString() {
        return name + " (marks: " + marks + ")";
    }

    static Student fromCsv(String line) {
        String[] fields = line.split(",", -1);

        if (fields.length != 2) {
            throw new IllegalArgumentException("Expected name and marks");
        }

        String name = fields[0].trim();
        if (name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        int marks;
        try {
            marks = Integer.parseInt(fields[1].trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Marks must be a whole number");
        }

        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100");
        }

        return new Student1(name, marks);
    }
}

public class CsvPractical {
    private static final String FILE_NAME = "students.csv";

    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student1("Asha", 88));
        students.add(new Student1("Ravi", 76));
        students.add(new Student1("Mina", 95));

        // Export collection to CSV
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            writer.write("name,marks");
            writer.newLine();

            for (Student student : students) {
                writer.write(student.toCsv());
                writer.newLine();
            }

            System.out.println("Exported students to " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Export failed: " + e.getMessage());
            return;
        }

        // Import and validate CSV rows into a collection
        List<Student> importedStudents = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            boolean firstLine = true;

            while ((line = reader.readLine()) != null) {
                if (firstLine) { // Skip the header
                    firstLine = false;
                    continue;
                }

                try {
                    importedStudents.add(Student.fromCsv(line));
                } catch (IllegalArgumentException e) {
                    System.out.println("Skipping invalid row: " + line
                            + " — " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Import failed: " + e.getMessage());
            return;
        }

        System.out.println("Imported students:");
        for (Student student : importedStudents) {
            System.out.println(student);
        }
    }
}