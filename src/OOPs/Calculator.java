package OOPs;
class Calculatorr{
    int sum;
    int subtraction;
    int mult;
    int div;
    int mod;

    // Constructor
    Calculatorr (int sum, int subtraction, int mult, int div, int mod){
        this.sum = sum;
        this.subtraction = subtraction;
        this.mult = mult;
        this.div = div;
        this.mod = mod;
    }

}

public class Calculator {
    public static void main(String[] args) {
        Calculatorr c1 = new Calculatorr(4+2,33-5,4*2, 4/2, 10%2);
//        c1.sum = 5 + 5;
//        c1.subtraction = 5-3;
//        c1.mult = 4 * 4;
//        c1.div = 10 / 2;
//        c1.mod= 20 % 2;
        System.out.println("Sum:"+c1.sum);
        System.out.println("Subtraction:"+c1.subtraction);
        System.out.println("Multlipication:"+c1.mult);
        System.out.println("Division:"+c1.div);
        System.out.println("Modulus:"+c1.mod);

    }
}
