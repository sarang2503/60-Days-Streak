package Day4;

public class cardPayment implements paymentMethod {
    @Override
    public void pay(double amount) {
        if(amount <=0){
            System.out.println("Invalid amount. payment failed.");
        }
        else{
            System.out.println("Paid " + amount + " using card payment.");
        }
    }
}
