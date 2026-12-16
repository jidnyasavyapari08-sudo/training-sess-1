public class RectangleClass {
    public static void main(String[] args) {
        RectangleWithPerimeter firstRectangle = new RectangleWithPerimeter(5, 3);
        RectangleWithPerimeter secondRectangle = new RectangleWithPerimeter(7, 4);

        System.out.println("First rectangle area: " + firstRectangle.calculateArea());
        System.out.println("First rectangle perimeter: " + firstRectangle.calculatePerimeter());
        System.out.println("Second rectangle area: " + secondRectangle.calculateArea());
        System.out.println("Second rectangle perimeter: " + secondRectangle.calculatePerimeter());
    }
}

class RectangleWithPerimeter {
    private double length;
    private double breadth;

    RectangleWithPerimeter(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    double calculateArea() {
        return length * breadth;
    }

    double calculatePerimeter() {
        return 2 * (length + breadth);
    }
}