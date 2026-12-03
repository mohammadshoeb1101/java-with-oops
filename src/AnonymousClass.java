public class AnonymousClass {
    public static void main(String[] args) {
        Person p2 = new Person(){
            @Override
            void introduce(){
                System.out.println("Hey, I am a guest.");
            }
        };
        p2.introduce();


    }
}
class Person{
    void introduce(){
        System.out.println("Hey, I am a person.");
    }
}
//class Guest extends Person{
//    @Override
//    void introduce(){
//        System.out.println("Hey, I am a guest.");
//    }
//}
