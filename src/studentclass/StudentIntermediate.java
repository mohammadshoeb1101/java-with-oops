package studentclass;
class StudentI {
    int rollNumber;
    String name;
    int[] marks = new int[5];


    public double calculateTotal() {
        int total = 0;
        for (int i = 0; i < marks.length; i++) {
            total += marks[i];
        }
        return total;
    }

    public double calculatePercentage() {

        return calculateTotal() / 5.0;
    }

    String getGrade() {
        double percentage = calculatePercentage();

        if (percentage >= 90) {
            return "A+";
        } else if (percentage >= 80) {
            return "A";
        } else if (percentage >= 70) {
            return "B";
        } else if (percentage >= 60) {
            return "C";
        } else if (percentage >= 50) {
            return "D";
        } else if (percentage >= 35) {
            return "E";
        } else {
            return "F";
        }
    }

    public boolean isPassed() {
        for (int i = 0; i < marks.length; i++) {
            if (marks[i] < 35) {
                return false;
            }
        }
        return true;
    }

    void displayResult() {
        System.out.println("===== Student Result =====");
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Name: " + name);
        System.out.println("Total Marks: " + calculateTotal());
        System.out.println("Percentage: " + calculatePercentage() + "%");
        System.out.println("Grade: " + getGrade());

        if (isPassed()) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }

        System.out.println("\n");
    }
}

public class StudentIntermediate {
    public static void main(String[] args) {
        StudentI student1 = new StudentI();
        student1.rollNumber = 222;
        student1.name = "Ali";
        student1.marks =  new int[] {90,90,78,98,54};
        student1.displayResult();

        StudentI student2 = new StudentI();
        student2.rollNumber = 222;
        student2.name = "Ahmed";
        student2.marks =  new int[] {50,60,78,98,54};
        student2.displayResult();

        StudentI student3 = new StudentI();
        student3.rollNumber = 222;
        student3.name = "Suhail";
        student3.marks =  new int[] {80,60,78,98,54};
        student3.displayResult();


    }
}