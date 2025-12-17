import java.util.Scanner;

class Student {
    int roll;
    String name;
    double cgpa;

    void read(Scanner sc) {
        System.out.print("Roll No: ");
        roll = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        name = sc.nextLine();

        System.out.print("CGPA: ");
        cgpa = sc.nextDouble();
    }

    void display() {
        System.out.println(roll + " " + name + " " + cgpa);
    }
}

class StudentDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        Student[] s = new Student[n];
        double minCgpa;
        int minIndex = 0;

        for (int i = 0; i < n; i++) {
            s[i] = new Student();
            s[i].read(sc);
        }

        minCgpa = s[0].cgpa;
        for (int i = 1; i < n; i++) {
            if (s[i].cgpa < minCgpa) {
                minCgpa = s[i].cgpa;
                minIndex = i;
            }
        }

        System.out.println("\nStudent Details:");
        for (int i = 0; i < n; i++) {
            s[i].display();
        }

        System.out.println("\nStudent with lowest CGPA: " + s[minIndex].name);
    }
}