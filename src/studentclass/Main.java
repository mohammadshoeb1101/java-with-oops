package studentclass;

import java.util.Scanner;

class Student {
    int rollNumber;
    String name;
    String course;
    int year;
    String city;

    void readDetails(Scanner sc) {
        do {
            System.out.print("Roll Number (positive): ");
            rollNumber = sc.nextInt();
        } while (rollNumber <= 0);
        sc.nextLine();


            System.out.print("Name: ");
            name = sc.nextLine();



            System.out.print("Course: ");
            course = sc.nextLine();


        System.out.print("Year: ");
        year = sc.nextInt();
        sc.nextLine();

        System.out.print("City: ");
        city = sc.nextLine();
    }

    void displayProfile() {
        System.out.println("--- Student Profile ---");
        System.out.println("Roll No : " + rollNumber);
        System.out.println("Name    : " + name);
        System.out.println("Course  : " + course);
        System.out.println("Year    : " + year);
        System.out.println("City    : " + city);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();

        s1.readDetails(sc);
        s2.readDetails(sc);
        s3.readDetails(sc);

        s1.displayProfile();
        s2.displayProfile();
        s3.displayProfile();

        sc.close();
    }
}
