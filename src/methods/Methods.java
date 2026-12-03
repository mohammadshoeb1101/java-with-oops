package methods;

public class Methods {
//     String greetings(){            // Method without parameter
//        return "Hello";
//    }

    static int sum(){                     // Method without parameter
        int a = 10;
        int b = 20;
        return a + b;
    }
    static int subt(){                    // Method without parameter
        int x = 10;
        int y = 5;
        return x - y;
    }
    static double priceInDouble(){        // Method without parameter
        double price = 99.99;
        return price;

    }
    static char grade(){                  // Method without parameter
        return 'A';
    }
    static int mySum(int a , int b){
        int c = a + b;// Method with Parameter
        return c;
    }
    static int mySub(int a , int  b){
        int c = a - b;
        return c;
    }
    static double myMul(double m , double n){
        return m * n;
    }





   public static void main(String[] args) {
       System.out.println("Method Calling:");
       //System.out.println( "Greetings:"+greetings());
       System.out.println("Sum:"+sum());
       System.out.println("Subtraction:"+subt());
       System.out.println("Price in Double:"+priceInDouble());
       System.out.println(grade());
       System.out.println("Method with Parameter:");
       System.out.println("Sum provided by parameter:"+mySum(10,20));
       System.out.println("Subtraction provided by parameter:"+mySub(20,10));
       System.out.println("Multiplication provided by parameter:"+myMul(5.3,6.4));
//       Methods obj = new Methods();     // Object Creation
//       String a = obj.greetings();


    }
}
