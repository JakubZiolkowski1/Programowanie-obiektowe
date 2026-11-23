package zad_12;

public class BlikPayment implements PaymentMethod{

    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " via BLIK");
    }
}
