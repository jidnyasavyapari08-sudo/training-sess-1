public class ThisKeyword {
    public static void main(String[] args) {
        Demo obj = new Demo(10, 20);
        obj.display();
    }
}

class Demo {
    int c;
    int d;

    Demo(int c, int d) {
        this.c = c;
        this.d = d;
    }

    void display() {
        System.out.println("Value of c is: " + c + " and value of d is: " + d);
    }
}