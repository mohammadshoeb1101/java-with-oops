package practices;
class Studentt{
    // Instance Variables
    String name;
    int age;
    double fees;
    String schoolName;
    boolean isActive;

    Studentt(String name,int age,double fees,String schoolName,boolean isActive){
         this.name = name;
         this.age =  age;
        this.fees = fees;
         this.schoolName = schoolName;
        this.isActive = isActive;



    }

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
public class Constructor {
    public static void main(String[] args){
        Studentt mystudent = new Studentt("Saif",12,40000.87,"Sana School",true);
        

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


