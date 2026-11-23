package zad_12;

public class TransferPayment implements  PaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " via transfer");
    }
}
