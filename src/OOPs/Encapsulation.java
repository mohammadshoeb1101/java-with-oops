package OOPs;
class Student_{
    int age;
    int rollNum;
    String college;
    double fees;

    Student_(int age,int rollNum,String college, double fees){
        this.age= age;
        this.rollNum= rollNum;
        this.college = college;
        this.fees = fees;


    }

}

class BankAccount{
    double balance;
    double deposit;
    double withdraw;

    BankAccount(double balance, double deposit, double withdraw){
        this.balance=balance;
        this.deposit = deposit;
        this.withdraw = withdraw;
    }

    void checkBalance(double balance){
        this.balance = balance;
    }

    double deposit(double amount){
        return amount +=amount;

    }
    double withdraw(double amount){
        return amount -=amount;
    }
}
public class Encapsulation {
    public static void main(String[] args) {
        Student_ s1 = new Student_(12,101, "ITM", 30000);
        System.out.println(s1.age);
        System.out.println(s1.rollNum);
        System.out.println(s1.college);
        System.out.println(s1.fees);




    }
}
