import java.util.Scanner;

class Rect {
    double length, breadth;

    Rect() {
        length = 0;
        breadth = 0;
    }

    Rect(double l, double b) {
        length = l;
        breadth = b;
    }

    void area() {
        System.out.println("Area = " + (length * breadth));
    }
}

class RectAreaDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        double l = sc.nextDouble();

        System.out.print("Enter breadth: ");
        double b = sc.nextDouble();

        Rect r = new Rect(l, b);
        r.area();
    }
}