public class JavaMath {
   public static void main(String[] args) {

       int negativeNum= -4;
       int positiveNum= Math.abs(negativeNum);
       System.out.println("Negative to Positive:"+positiveNum);
       int a = 20;
       int b= 30;
       int c= a +b;
       System.out.println("Maximum of A & B:"+Math.max(a,b));
       System.out.println(Math.max(4,5));     //5
       System.out.println(Math.min(4,5));     //4
       System.out.println(Math.sqrt(64));     //8
       System.out.println(Math.pow(2,8));     //256.0
       System.out.println(Math.abs(-5));      //5
       System.out.println(Math.round(4.5));

       System.out.println(Math.ceil(4.4));
       System.out.println("Round:"+Math.round(5.7));
       System.out.println(Math.random());
       System.out.println(Math.absExact(23));
       System.out.println(Math.acos(2));
       System.out.println((int)(Math.random() * 10));
       System.out.println("Random Number:"+(int)Math.random()*15);
       System.out.println(Math.nextAfter(1,5));




    }
}
