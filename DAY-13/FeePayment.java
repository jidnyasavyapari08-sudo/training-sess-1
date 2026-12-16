import java.math.BigDecimal;
import java.util.Scanner;

class InvalidPaymentException extends Exception {
    InvalidPaymentException(String message) {
        super(message);
    }
}

public class FeePayment {
    private static class PaymentSummary {
        private final BigDecimal totalPaid;
        private final BigDecimal remainingBalance;
        private final String status;

        private PaymentSummary(
            BigDecimal totalPaid,
            BigDecimal remainingBalance,
            String status
        ) {
            this.totalPaid = totalPaid;
            this.remainingBalance = remainingBalance;
            this.status = status;
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            String studentId = readRequiredText(scanner, "Enter student ID: ");
            String studentName = readRequiredText(scanner, "Enter student name: ");
            BigDecimal courseFee = readPositiveAmount(scanner, "Enter course fee: ");
            BigDecimal totalPaid = BigDecimal.ZERO;

            if (askYesNo(scanner, "Would you like to make a payment? (y/n): ")) {
                while (totalPaid.compareTo(courseFee) < 0) {
                    BigDecimal outstanding = courseFee.subtract(totalPaid);
                    BigDecimal installment = readPaymentAmount(scanner, outstanding);
                    totalPaid = totalPaid.add(installment);

                    PaymentSummary summary = calculatePayment(courseFee, totalPaid);
                    displayReceipt(studentId, studentName, courseFee, summary);

                    if (summary.remainingBalance.compareTo(BigDecimal.ZERO) == 0
                        || !askYesNo(scanner, "Make another installment? (y/n): ")) {
                        break;
                    }
                }
            } else {
                PaymentSummary summary = calculatePayment(courseFee, totalPaid);
                displayReceipt(studentId, studentName, courseFee, summary);
            }
        }
    }

    private static String readRequiredText(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This value cannot be empty. Please try again.");
        }
    }

    private static BigDecimal readNumericAmount(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return new BigDecimal(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a numeric amount.");
            }
        }
    }

    private static BigDecimal readPositiveAmount(Scanner scanner, String prompt) {
        while (true) {
            BigDecimal amount = readNumericAmount(scanner, prompt);
            try {
                validatePositiveAmount(amount);
                return amount;
            } catch (InvalidPaymentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static BigDecimal readPaymentAmount(Scanner scanner, BigDecimal outstanding) {
        while (true) {
            BigDecimal amount = readNumericAmount(scanner, "Enter installment amount: ");
            try {
                validatePayment(amount, outstanding);
                return amount;
            } catch (InvalidPaymentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static void validatePositiveAmount(BigDecimal amount)
        throws InvalidPaymentException {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidPaymentException("The course fee must be greater than zero.");
        }
    }

    private static void validatePayment(BigDecimal amount, BigDecimal outstanding)
        throws InvalidPaymentException {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidPaymentException("A payment must be greater than zero.");
        }
        if (amount.compareTo(outstanding) > 0) {
            throw new InvalidPaymentException(
                "Payment cannot exceed the outstanding fee of " + formatAmount(outstanding) + "."
            );
        }
    }

    private static boolean askYesNo(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String answer = scanner.nextLine().trim();
            if (answer.equalsIgnoreCase("y")) {
                return true;
            }
            if (answer.equalsIgnoreCase("n")) {
                return false;
            }
            System.out.println("Please enter y or n.");
        }
    }

    private static PaymentSummary calculatePayment(
        BigDecimal courseFee,
        BigDecimal totalPaid
    ) {
        BigDecimal remainingBalance = courseFee.subtract(totalPaid);
        String status;
        if (totalPaid.compareTo(BigDecimal.ZERO) == 0) {
            status = "Pending";
        } else if (remainingBalance.compareTo(BigDecimal.ZERO) == 0) {
            status = "Paid";
        } else {
            status = "Partially Paid";
        }
        return new PaymentSummary(totalPaid, remainingBalance, status);
    }

    private static void displayReceipt(
        String studentId,
        String studentName,
        BigDecimal courseFee,
        PaymentSummary summary
    ) {
        System.out.println("\n--- Fee Payment Receipt ---");
        System.out.println("Student ID: " + studentId);
        System.out.println("Student name: " + studentName);
        System.out.println("Course fee: " + formatAmount(courseFee));
        System.out.println("Total paid so far: " + formatAmount(summary.totalPaid));
        System.out.println("Remaining balance: " + formatAmount(summary.remainingBalance));
        System.out.println("Payment status: " + summary.status);
    }

    private static String formatAmount(BigDecimal amount) {
        return amount.stripTrailingZeros().toPlainString();
    }
}
