package Functions;
class CalculatorAssignment {
    int add;
    int sub;
    int mul;
    int div;
    int mod;
    int average;

    int add(int... numbers) {
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return sum;
    }

    // Subtraction
    int sub(int... numbers) {
        int sub = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            sub -= numbers[i];
        }
        return sub;
    }

    int mul(int... numbers) {
        int mul = 1;
        for (int num : numbers) {
            mul *= num;
        }
        return mul;
    }

    int div(int a, int b) {
        int div = 0;
        if (a / b == 0) {
            System.out.println("Division by zero is not allowed.");
        }
        return a / b;
    }

    double average(int... numbers ){
       int sum = this.add(numbers);
       double average = sum / numbers.length;
        return average;


    }
}
public class Calculator {
    public static void main(String[] args) {
        CalculatorAssignment c1 = new CalculatorAssignment();
        System.out.println("Addition:"+c1.add( 4 ,2, 7, 8));
        System.out.println("Subtraction: "+c1.sub(20,10));
        System.out.println("Multiplication :"+c1.mul(4 ,2));
        System.out.println("Division :"+c1.div(10 ,2));
        System.out.println("Average: "+ c1.average(23, 54,34,10));



    }
}
