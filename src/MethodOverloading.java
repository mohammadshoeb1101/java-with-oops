class Calculator{
    // Square
    public double calculateArea(int side){
        return side * side;

    }

    // Rectangle
    public double calculateArea(int length, int width){
        return length * width;

    }

    // Circle
    public double calculateArea(double radius){
        return Math.PI * radius * radius;

    }

    // Triangle
    public double calculateArea(double base, double height){
        return 0.5 * base * height;

    }

    // Add methods
    public int add(int a, int b){
        return a + b;
    }

    public int add(int a, int b, int c){
        return a + b + c;
    }

    public double add(double a, double b){
        return a + b;
    }

   public  double add(double a, int b){
        return a + b;
    }
}
public class MethodOverloading {
    public static void main(String[] args) {
        Calculator c = new Calculator();

        System.out.println("Square Area: "+ c.calculateArea(2));
        System.out.println("Rectangle Area: "+ c.calculateArea(2,4));
        System.out.println("Circle Area: "+ c.calculateArea(2.2));
        System.out.println("Square Area: "+ c.calculateArea(3.4,5.2));

        System.out.println("Add Two Integers: " + c.add(2,7));
        System.out.println("Add Three Integers: " + c.add(3,1,8));
        System.out.println("Add Two Decimals: " + c.add(2.4,3.7));
        System.out.println("Add One Integer and One decimal: " + c.add(2.9,7));

    }
}
