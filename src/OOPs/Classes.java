package OOPs;

public class Classes {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Shuaib";
        s1.age = 23;
        s1.rollNumber = 101;
        s1.college = "IIT Delhi";

        Student s2 = new Student();
        s2.name= "Omar";
        s2.age = 20;
        s2.rollNumber = 102;
        s2.college = "IIT Guwahati";


        s1.markAttendance();
        s2.markAttendance();

        s1.print();
        s2.print();


    }
}
class Student{
    // Characteristics
    String name;
    int age;
    int rollNumber;
    String college;

    // Behavior
    void markAttendance(){

        System.out.println("Attendance marked by:"+name);
    }
    void print(){

        System.out.println(name + " , " + age + " , " + rollNumber + " , " + college);
    }

}
