public class StaticNestedClass {
    public static void main(String[] args) {
        Outer outer = new Outer();
        Outer.Inner inner = new Outer.Inner(outer);
        //inner.fun();

    }
}
class Outer{
    static int x = 4;
    int y;                   // outer class ka object nahi abnaya gaya hai kyunke inner class ko outer class k obj ki zarurat nhi h.
    static class Inner{        // ek static class se non static method ya variable ko access nahi karsakte

        Outer outer ;               // member ka reference
        Inner (Outer outer){    // Outer class constructor
            this.outer = outer;

        }



        void fun(Outer outer){
            System.out.println("Hello!");
            System.out.println(outer.y);
        }

    }
}
class BankAccount{
    private static class InterestCalculator{
        static double calculateYearly(double principal, double rate){
            return principal * rate;
        }
    }
    public double computeInterest(double principal){
        return InterestCalculator.calculateYearly(principal, 0.09);
    }
}
