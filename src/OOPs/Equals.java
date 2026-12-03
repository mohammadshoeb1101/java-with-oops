package OOPs;

public class Equals {
    public static void main(String[] args) {
//        int a = 100;
//        int b = 100;
//        System.out.println(a == b);

        Integer x = 200;
        Integer y = 200;
        System.out.println(x.intValue() == y.intValue());    // x.equals(y)
    }
}
/*POJO Class
public class Student {
    private int id;
    private String name;
    private double marks;

    // Public no-argument constructor
    public Student() {
    }

    // Parameterized constructor (optional, suvidha ke liye)
    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    // Getters aur Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }
}*/
