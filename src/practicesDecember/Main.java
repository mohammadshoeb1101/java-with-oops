package practicesDecember;
class Student {
    int rollNum;
    String name;
    int age;
    String std;

    Student(int rollNum, String name, int age, String std) {
        this.rollNum = rollNum;
        this.name = name;
        this.age = age;
        this.std = std;
    }

    public String checkAttendance() {
        return name + " is attending classes.";
    }

    public void displayDetails() {
        System.out.println("\n==== Student Details ====");
        System.out.println("Student Name: " + name);
        System.out.println("Roll Number: " + rollNum);
        System.out.println("Student Age: " + age);
        System.out.println("Student Class: " + std);
        System.out.println("Check Attendance: " + checkAttendance());
        System.out.println("Check Age: " + ageCheck());
        System.out.println("=============================================");
    }

    String ageCheck() {
        if (age >= 18) {
            return "Eligible (Age: " + age + ")";
        } else {
            return "Not eligible (Age: " + age + ")";
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Afnan", 23, "MCA");
        s1.displayDetails();

        Student s2 = new Student(102, "Omar", 21, "BCA");
        s2.displayDetails();

        Student s3 = new Student(103, "Ali", 12, "CA");
        s3.displayDetails();
    }
}