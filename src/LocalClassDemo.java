public class LocalClassDemo {
    public static void main(String[] args) {
        OuterClass outer = new OuterClass();
        outer.greet();

    }
}
class OuterClass{
    void greet(){
        class Local{
            void sayHello(){
                System.out.println("Howdy");

            }


        }
        Local local = new Local();
        local.sayHello();
    }
}

