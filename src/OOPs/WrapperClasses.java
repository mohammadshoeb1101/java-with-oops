package OOPs;

public class WrapperClasses {
    public static void main(String[] args) {
//        // Autoboxing
//        int x = 10;
//        Integer y = Integer.valueOf(x);    // no need
//        // Integer y = x;   autoboxing
//        System.out.println(x);
//        System.out.println(y);         // Unboxing
//
//        // Unboxing
//        Integer a = Integer.valueOf(20);   //Autoboxing
//        int b = a;                         //Unboxing
//
//        System.out.println(a);       // Unboxing
//        System.out.println(b);


        // Null Pointer Exception
        Integer z = null;
        int y = z;
        System.out.println(z);


        Integer a = 10;       // Integer.valueOf(a)
        Integer b = 20;
        int sum = a + b;
        System.out.println(sum);

        Integer x = 50;
        printInteger(x);

    }
        static void printInteger(int x){
            System.out.println(x);



    }
}
// (1) Assignments
// (2) Method Call
// (3) Arithmetic Operations