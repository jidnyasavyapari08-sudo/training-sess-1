import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class studentRecord {
    private static final Path RECORDS_FILE = Paths.get("students.txt");

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println(
                "Records use simple comma-separated fields. Avoid commas in values; "
                    + "production applications should use proper CSV escaping or a database."
            );

            while (true) {
                displayMenu();
                String choice = scanner.nextLine().trim();

                switch (choice) {
                    case "1":
                        addRecord(scanner);
                        break;
                    case "2":
                        viewAllRecords();
                        break;
                    case "3":
                        searchById(scanner);
                        break;
                    case "4":
                        System.out.println("Goodbye.");
                        return;
                    default:
                        System.out.println("Invalid option. Enter 1, 2, 3 or 4.");
                }
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\n--- Student Record File Manager ---");
        System.out.println("1. Add record");
        System.out.println("2. View all records");
        System.out.println("3. Search by ID");
        System.out.println("4. Exit");
        System.out.print("Choose an option: ");
    }

    private static void addRecord(Scanner scanner) {
        int id = readPositiveId(scanner);
        String name = readRequiredField(scanner, "Enter student name: ");
        String email = readRequiredField(scanner, "Enter student email: ");
        String course = readRequiredField(scanner, "Enter course: ");
        Student student = new Student(id, name, email, course);

        try (BufferedWriter writer = Files.newBufferedWriter(
            RECORDS_FILE,
            StandardCharsets.UTF_8,
            StandardOpenOption.CREATE,
            StandardOpenOption.APPEND
        )) {
            writer.write(student.toCsv());
            writer.newLine();
            System.out.println("Student record added.");
        } catch (IOException e) {
            System.out.println("Could not save the student record: " + e.getMessage());
        }
    }

    private static void viewAllRecords() {
        try {
            List<Student> students = readRecords();
            if (students.isEmpty()) {
                System.out.println("No student records found.");
                return;
            }

            for (Student student : students) {
                displayStudent(student);
            }
        } catch (IOException e) {
            System.out.println("Could not read student records: " + e.getMessage());
        }
    }

    private static void searchById(Scanner scanner) {
        int searchId = readPositiveId(scanner);
        try {
            List<Student> students = readRecords();
            for (Student student : students) {
                if (student.getId() == searchId) {
                    displayStudent(student);
                    return;
                }
            }
            System.out.println("No student record found for ID " + searchId + ".");
        } catch (IOException e) {
            System.out.println("Could not read student records: " + e.getMessage());
        }
    }

    private static List<Student> readRecords() throws IOException {
        List<Student> students = new ArrayList<>();
        if (!Files.exists(RECORDS_FILE)) {
            return students;
        }

        try (BufferedReader reader = Files.newBufferedReader(
            RECORDS_FILE,
            StandardCharsets.UTF_8
        )) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                String[] fields = line.split(",", -1);
                if (fields.length != 4) {
                    System.out.println(
                        "Skipping malformed record at line " + lineNumber + "."
                    );
                    continue;
                }

                try {
                    int id = Integer.parseInt(fields[0].trim());
                    students.add(new Student(
                        id,
                        fields[1].trim(),
                        fields[2].trim(),
                        fields[3].trim()
                    ));
                } catch (NumberFormatException e) {
                    System.out.println(
                        "Skipping record with an invalid ID at line " + lineNumber + "."
                    );
                }
            }
        }
        return students;
    }

    private static int readPositiveId(Scanner scanner) {
        while (true) {
            System.out.print("Enter student ID: ");
            String input = scanner.nextLine().trim();
            try {
                int id = Integer.parseInt(input);
                if (id > 0) {
                    return id;
                }
                System.out.println("Student ID must be greater than zero.");
            } catch (NumberFormatException e) {
                System.out.println("Student ID must be a whole number.");
            }
        }
    }

    private static String readRequiredField(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (value.isEmpty()) {
                System.out.println("This field cannot be empty.");
            } else if (value.contains(",")) {
                System.out.println("Commas are not supported in this simple file format.");
            } else {
                return value;
            }
        }
    }

    private static void displayStudent(Student student) {
        System.out.println(
            "ID: " + student.getId()
                + " | Name: " + student.getName()
                + " | Email: " + student.getEmail()
                + " | Course: " + student.getCourse()
        );
    }
}

class Student {
    private final int id;
    private final String name;
    private final String email;
    private final String course;

    Student(int id, String name, String email, String course) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
    }

    int getId() {
        return id;
    }

    String getName() {
        return name;
    }

    String getEmail() {
        return email;
    }

    String getCourse() {
        return course;
    }

    String toCsv() {
        return id + "," + name + "," + email + "," + course;
    }
}
