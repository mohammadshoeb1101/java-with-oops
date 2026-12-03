package practices;
class Student1{    // Parent Class
    String name;
    int age;
    double height;
    void write(){
        System.out.println("Student can write.");
    }
}

// Child Class
class EngineeringStudent extends Student1{
    String branch;


    void read(){
        System.out.println("Student can read.");
        System.out.println(super.height);
    }
}
public class Inheritance {
    public static void main(String[] args) {
        EngineeringStudent myengineeringStudent = new EngineeringStudent();   // Object
        myengineeringStudent.name = "Ali";
        myengineeringStudent.age=12;
        myengineeringStudent.height = 5.6;
        myengineeringStudent.branch = "Computer Science";
        System.out.println(myengineeringStudent.name);
        System.out.println(myengineeringStudent.age);
        System.out.println(myengineeringStudent.height);
        System.out.println(myengineeringStudent.branch);



    }
}
