package methods;

public class MethodOverloading {
    static int myAdd(int x, int y){
        return x + y;
    }
    static double myAdd(double x, double y){
        return x + y;
    }

    static void greeting(){
        System.out.println("Hello World!");
    }

    static void greeting(int a){
        a = 20;
    }

    // Fixed: Added a return statement (or you can change it to void)
    static int marks(int a, int b) {
        System.out.println("Marks:");
        return 0;
    }

    public static void main(String[] args) {
        int num1 = myAdd(10, 5);
        double num2 = myAdd(4.5, 9.8);

        System.out.println("Integer: " + num1);
        System.out.println("Double: " + num2);

        greeting();
        greeting(2000); // Arguments are actual.
    }
}