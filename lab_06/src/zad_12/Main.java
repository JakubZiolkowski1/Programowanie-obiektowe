package zad_12;

public class Main {
    public static void main(String[] args) {
        OrderService blikService = new OrderService(new BlikPayment());
        blikService.checkout(40.30);

        OrderService cardService = new OrderService(new CardPayment());
        cardService.checkout(40.40);

        OrderService transferService = new OrderService(new TransferPayment());
        transferService.checkout(40.50);
    }
}
