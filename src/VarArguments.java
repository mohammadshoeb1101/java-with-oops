public class VarArguments {
//    static int sum(int a, int b){
//        return a + b;
//    }
//    static int sum(int a, int b, int c){
//        return a + b + c;
//    }
//    static int sum(int a , int b, int c, int d){
//        return a + b + c + d;
//    }
    static int sum(int ...arr) {     // Here we're passing arguments in the arr
        // Available as int [] arr;
        int result=0;
        for (int a : arr){
            result+=a;
        }
        return result;
    }
    public static void main(String[] args) {
        System.out.println("Welcome to varargs Tutorial:");
        System.out.println("Sum of nothing is:"+sum());
        System.out.println("Sum of 1 is:"+sum(1));
        System.out.println("Sum of 4 and 5 is:"+sum(4, 5));
        System.out.println("Sum of 2 , 3 and 7 is:"+sum(2,3,7));
        System.out.println("Sum of 1 , 2, 3 and 4 is:"+sum(1,2,3,4));
        System.out.println(("Sum of 10, 20 , 30 , 40 and 50:"+sum(10,20,30,40,50)));
        System.out.println(("Sum of 10, 20 , 30 , 40,50 and 60:"+sum(10,20,30,40,50,60)));
        System.out.println(("Sum of 10, 20 , 30 , 40 ,50,60 and 70:"+sum(10,20,30,40,50,60,70)));





    }
}
