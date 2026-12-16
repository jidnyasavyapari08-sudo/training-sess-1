import java.util.Scanner;

public class MarksValidation {
    private static class InvalidMarksException extends Exception {
        InvalidMarksException(String message) {
            super(message);
        }
    }

    private static void validateMarks(int marks) throws InvalidMarksException {
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Marks must be between 0 and 100.");
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter marks (0-100): ");
            int marks = scanner.nextInt();
            validateMarks(marks);
            System.out.println("Marks accepted.");
        } catch (InvalidMarksException e) {
            System.out.println(e.getMessage());
        }
    }
}
