public class StaticKeyword {
    public static void main(String[] args) {
        A a = new B();
        a.fun();

    }
}

// Static -->>> They belong to class and not to objects.
// Private methods can be overriden.
// Final methods cannot be overriden.
// Fields / variables they cannot be polymorphic.
class A{
    static void fun(){
        System.out.println("Hello!");
    }
    private void fun2(){
        System.out.println("Hello!");
    }
    final void fun3(){
        System.out.println("Hello!");
    }
}
class B extends A{
    static void fun(){
        System.out.println("Bye");
    }
    private void fun2(){

    }

}
