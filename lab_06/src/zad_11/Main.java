package zad_11;

public class Main {
    public static void main(String[] args) {
        Car car = new Car();
        car.start();
        // Dlaczego dziedziczenie byłoby tutaj błędem modelowania?
        // Bo Samochód nie jest silnikiem ani skrzynią biegów tylko ma silnik i skrzynię biegów
    }
}
