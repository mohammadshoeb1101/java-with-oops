package ClassesPracticePDF;
class Employee{
    // Instance Variables
    protected int employeeID;
    protected String employeeType;
    protected String name;
    protected double basicSalary;
    Employee(int employeeID,String employeeType, String name, double basicSalary){      // Parameterized Constructor
        this.employeeID = employeeID;
        this.employeeType = employeeType;
        this.name = name;
        this.basicSalary = basicSalary;
    }
    // Method
    public void employeeDetails(){
        System.out.println("Employee ID: " + employeeID);
        System.out.println("Employee Name:" + name);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Employee Type: " + employeeType);


    }

}

// Child Classes
class Developer extends Employee{
   private String programmingLanguage;

   Developer(int employeeID,String employeeType, String name, double basicSalary, String programmingLanguage){
       super(employeeID,employeeType,name,basicSalary);
       this.programmingLanguage = programmingLanguage;
   }


    public void developerDetails(){
       employeeDetails();
        System.out.println(name + " " + "is using " + " " + programmingLanguage);
    }

}
class Tester extends Employee{
    private String testingTool;

    public Tester(int employeeID,String employeeType, String name, double basicSalary,String testingTool) {
        super(employeeID,employeeType,name,basicSalary);
        this.testingTool= testingTool;
    }
    public void testApplication(){
        System.out.println(name + " " + "is using" + testingTool);
    }
    public void testerDetails(){
        employeeDetails();
        System.out.println(name + " " +  "is using"+ " " + testingTool);
    }
}
class Manager extends Employee{
    int teamSize;
    Manager(int employeeID,String employeeType, String name, double basicSalary,int teamSize){
        super(employeeID,employeeType,name,basicSalary);
        this.teamSize = teamSize;

    }
    public void conductMeeting(){
        employeeDetails();
        System.out.println(name + "is conducting meeting & the " + teamSize + "is");
    }
    public void managerDetails(){
        employeeDetails();
        System.out.println(name + " " + "has "+ " " + teamSize + " " + "members.");
    }
}
public class Inheritance {
    public static void main(String[] args) {
        Employee e1 = new Employee(1231,"Employee","Ali",50000.00);
        e1.employeeDetails();
        System.out.println();

        Developer d1 = new Developer(5431,"Developer", "Danish",70000.00, "Java");
        d1.developerDetails();
        System.out.println();

        Tester t1 = new Tester(7843,"Tester","Talib",60000.75, "API Testing");
        t1.testerDetails();
        System.out.println();

        Manager m1 = new Manager(1987,"Manager","Mubeen",150000.74,100);
        m1.managerDetails();


    }
}
