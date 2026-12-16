public class RectangleOverload {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(5);
        Rectangle r2 = new Rectangle(4, 6);

        System.out.println(r1.calculateArea());
        System.out.println(r2.calculateArea());
    }
}

class Rectangle {
    private double length;
    private double breadth;

    Rectangle() {
        this(1.0, 1.0);
    }

    Rectangle(double side) {
        this(side, side);
    }

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    double calculateArea() {
        return length * breadth;
    }
}