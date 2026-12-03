package interfaceassignment;



public class WalletService implements PaymentService,PaymentStatus {
    @Override
    public void pay(double amount){
        System.out.println(amount + "paid using Wallet.");
    }

    @Override
    public void refund(double amount){
        System.out.println(amount + "refunded to wallet.");
    }

    @Override
    public void checkStatus(){
        System.out.println("Payment Status: " );
    }
}
