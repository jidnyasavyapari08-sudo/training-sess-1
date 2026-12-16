public class Finally {
    public static void main(String[] args) {
        try {
            System.out.println("Opening operation");
            int answer = 10 / 2;
            System.out.println("Result: " + answer);
        } catch (ArithmeticException e) {
            System.out.println("Calculation failed");
        } finally {
            System.out.println("Cleanup step");
        }
    }
}
