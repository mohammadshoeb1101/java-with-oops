package ClassesPracticePDF;

import java.util.Scanner;

class Student{
    int rollNum;
    String studentName;
    double engMarks;
    double urduMarks;
    double sciMarks;

    Student(int rollNum, String studentName,double engMarks, double urduMarks, double sciMarks){
        this.rollNum = rollNum;
        this.studentName = studentName;
        this.engMarks = engMarks;
        this.urduMarks = urduMarks;
        this.sciMarks = sciMarks;
    }
    double engMarks(){
        return engMarks;
    }

    double urduMarks(){
        return urduMarks;
    }

    double sciMarks(){
        return sciMarks;
    }

    double totalMarks(){
        return 300.0;
    }

    double percentage(){
        return ((engMarks() + urduMarks() + sciMarks()) / totalMarks()) * 100;

    }

    String assignGrade(){
        double pct = percentage();
        if (pct >= 80.0) {
            return "A";
        } else if (pct >= 60.0) {
            return "B";
        } else if (pct >= 40.0) {
            return "C";
        } else {
            return "Fail";
        }

    }

    void displayResult(){
        System.out.println();
        System.out.println("Student Result:");
        System.out.println("Roll Number : " + this.rollNum);
        System.out.println("Name : " + this.studentName);
        System.out.println("Percentage  : "+ percentage());
        System.out.println("Grade : " + assignGrade());
    }
}


public class Assignment1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Roll Number: ");

        int rollNum = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String studentName = sc.nextLine();

        System.out.print("Enter English Marks: ");
        double engMarks = sc.nextDouble();

        System.out.print("Enter Urdu Marks: ");
        double urduMarks = sc.nextDouble();

        System.out.print("Enter Science Marks: ");
        double sciMarks = sc.nextDouble();

        Student s1 = new Student(rollNum, studentName, engMarks, urduMarks, sciMarks);
        s1.displayResult();

        sc.close();






    }
}