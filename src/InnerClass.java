public class InnerClass {
    public static void main(String[] args) {
        OuterC outer = new OuterC();   // Outer Class
        OuterC.Inner inner = outer.new Inner();    // Outer.Inner inner = new Outer().new Inner();
        inner.fun();

    }
}
class OuterC{
    int x = 10;
    class Inner{
        int x = 20;
        void fun(){
            System.out.println("Hello");
            System.out.println(x);
            System.out.println(OuterC.this.x);
        }

    }
}
