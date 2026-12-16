public class Array {
    public static void main(String[] args) {
        int[] numbers = {15, 19, 29, 10, 28};

        int sum = 0;
        int minimum = numbers[0];
        int maximum = numbers[0];

        for (int number : numbers) {
            sum += number;

            if (number < minimum) {
                minimum = number;
            }
            if (number > maximum) {
                maximum = number;
            }
        }

        double average = (double) sum / numbers.length;

        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
        System.out.println("Minimum: " + minimum);
        System.out.println("Maximum: " + maximum);
    }
}
