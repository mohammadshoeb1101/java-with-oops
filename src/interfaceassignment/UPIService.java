package interfaceassignment;



public class UPIService implements PaymentService, PaymentStatus {
    @Override
    public void pay(double amount){
        System.out.println("Paid using UPI");
    }

    @Override
    public void refund(double amount){
        System.out.println("You paid " + amount + "refunded to UPI account.");
    }

    @Override
    public void checkStatus(){
        System.out.println("Payment status");
    }

}
