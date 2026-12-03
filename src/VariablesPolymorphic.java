public class VariablesPolymorphic {
    public static void main(String[] args) {
        A1 a = new B1();
        System.out.println(a.x);

    }
}
class A1{
    int x = 10;
}
class B1 extends A1{
    int x = 20;
}
