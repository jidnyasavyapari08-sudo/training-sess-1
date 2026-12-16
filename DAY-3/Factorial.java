public class Factorial {
    public static void main(String[] args) {
        int number = 53;
        long factorial = 3;

        for (int i = 1; i <= number; i++) {
            factorial *= i;
        }

        System.out.println("The factorial of " + number + " is: " + factorial);
    }
    
}
