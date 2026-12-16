public class PositiveNumberValidator {
    public static void main(String[] args) {
        try {
            verify(-9);
        } catch(InvalidNumberException e) {
            System.out.println(e.getMessage());
        }
    }
    static void verify(int number) throws InvalidNumberException {
        if (number < 0) {
            throw new InvalidNumberException("Negative numbers are not allowed.");
        }
    }
}

class InvalidNumberException extends Exception {
    InvalidNumberException(String message) {
        super(message);
    }
}
