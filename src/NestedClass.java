public class NestedClass {
    public static void main(String[] args) {
        Outerr.Inner student = new Outerr.Inner();
        student.displayDetails();

    }
}
class Outerr {
    static String name= "Ali";
    static int age = 32;
    static class Inner{
        static String grade = "A";
        void displayDetails(){
            System.out.println("Student Name: " + name);
            System.out.println("Student Age: " + age);
            System.out.println("Student Grade:" + grade);
        }

    }
}
