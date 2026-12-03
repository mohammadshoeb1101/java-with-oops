package practices;
class Student{
    // Instance Variables
    String name;
    int age;
    double fees;
    String schoolName;
    boolean isActive;

    void write(){
        System.out.println("A student is able to write.");
    }
    void read(){
        System.out.println("A student is able to read.");
    }
    void markAttendance(){
        System.out.println("Student is conducting attendance.");
    }
}
public class Abstraction {
    public static void main(String[] args){
        Student mystudent = new Student();
        mystudent.name= "Shuaib";
        mystudent.age= 23;
        mystudent.fees= 50000.00;
        mystudent.schoolName= "Noble School";
        mystudent.isActive= true;

        System.out.println(mystudent.name);
        System.out.println(mystudent.age);
        System.out.println(mystudent.fees);
        System.out.println(mystudent.schoolName);
        System.out.println(mystudent.isActive);

        // Methods Calling
        mystudent.write();
        mystudent.read();
        mystudent.write();
        mystudent.markAttendance();
        





    }
    
}
