class Subtract {

    void sub(int a, int b) {
        System.out.println("Result = " + (a - b));
    }

    void sub(int a, int b, int c) {
        System.out.println("Result = " + (a - b - c));
    }

    void sub(double a, double b) {
        System.out.println("Result = " + (a - b));
    }
}

class SubDemo {
    public static void main(String[] args) {
        Subtract s = new Subtract();

        s.sub(10, 5);
        s.sub(20, 5, 3);
        s.sub(15.5, 5.2);
    }
}