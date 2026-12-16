public class CalculatorMethods {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        double firstNumber = 20;
        double secondNumber = 5;

        System.out.println("Addition: " + calculator.add(firstNumber, secondNumber));
        System.out.println("Subtraction: " + calculator.subtract(firstNumber, secondNumber));
        System.out.println("Multiplication: " + calculator.multiply(firstNumber, secondNumber));

        try {
            System.out.println("Division: " + calculator.divide(firstNumber, secondNumber));
            calculator.divide(firstNumber, 0);
        } catch (ArithmeticException exception) {
            System.out.println(exception.getMessage());
        }
    }
}

class Calculator {
    double add(double firstNumber, double secondNumber) {
        return firstNumber + secondNumber;
    }

    double subtract(double firstNumber, double secondNumber) {
        return firstNumber - secondNumber;
    }

    double multiply(double firstNumber, double secondNumber) {
        return firstNumber * secondNumber;
    }

    double divide(double firstNumber, double secondNumber) {
        if (secondNumber == 0) {
            throw new ArithmeticException("Cannot divide by zero.");
        }
        return firstNumber / secondNumber;
    }
}
