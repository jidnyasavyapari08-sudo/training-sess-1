public class Additionss {
    public static void main(String[] args) {
        int sum = 0;
        Arithmetic obj = new Arithmetic(30, 40);
        sum = obj.addition(10, 20);
        System.out.println("Addition of two numbers is: " + sum);
    }
}

class Arithmetic {
    int multiply = 1;

    Arithmetic() {
        System.out.println(" Inside default constructor");
    }

    Arithmetic(int x, int y) {
        System.out.println("Inside parameterized constructor");
    }

    int addition(int a, int b) {
        return a + b;
    }
}
  