package interfaceassignment;



public class CreditCardService implements PaymentService,PaymentStatus {

    @Override
    public void pay(double amount){
        System.out.println(amount + " " + "paid.");
    }

    @Override
    public void refund(double amount){
        System.out.println(amount + " " + "refunded.");
    }

    @Override
    public void checkStatus(){
        System.out.println("Payment status is :" );

    }
}
