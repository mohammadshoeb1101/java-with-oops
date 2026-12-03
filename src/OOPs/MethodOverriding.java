package OOPs;
class Payment{
    void processPayment(double amount){
        System.out.println("Processing Payment: " + amount);
    }

}

class CreditCardPayment extends Payment{
    @Override
    void processPayment(double amount){
        double charge = amount * 0.02;
        double finalAmount = amount + charge;
    }



}

class UPIPayment extends Payment{
    void processPayment(double amount){
        System.out.println("UPI Payment :" + amount);
    }

}

class CashPayment extends Payment{
    @Override
    void processPayment(double amount){
        double discount = amount * 0.01;
        double finalAmount = amount - discount;
        System.out.println("===Cash Payment:===");
        System.out.println("Amount: "+amount);
        System.out.println("Discount :" +discount);
        System.out.println("Final Amount: " +finalAmount);

    }


}
public class MethodOverriding {
    public static void main(String[] args) {
        double payAmount = 1000.00;
        Payment payment = new CreditCardPayment();
        payment.processPayment(payAmount);

        Payment pay = new UPIPayment();
        pay.processPayment(payAmount);

        Payment p = new CashPayment();
        p.processPayment(payAmount);

    }
}
