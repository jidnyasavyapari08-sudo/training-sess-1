public class Methodoverloading {
    public static void main(String[] args) {
        overload obj = new overload();
        System.out.println(obj.addition(10, 20));
        System.out.println(obj.addition(10, 20, 30));
        System.out.println(obj.addition(10, 20, 30, 40));
        System.out.println(obj.addition(10.5f, 20.5f, 30.5f));
    }
}

class overload {
    int addition(int a, int b) {
        return a + b;
    }

    int addition(int a, int b, int c) {
        return a + b + c;
    }

    double addition(int a, int b, int c, int d) {
        return a + b + c + d;
    }

    double addition(float a, float b, float c) {
        return a + b + c;
    }
}
    