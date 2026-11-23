package zad_12;

public class OrderService {
    private final PaymentMethod paymentMethod;

    public OrderService(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void checkout(double amount){
        paymentMethod.pay(amount);
    }
}
