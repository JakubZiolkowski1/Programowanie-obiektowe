package zad7;

public class Main {
    public static void main(String[] args) {
        Laptop laptop = new Laptop("Lenovo", 16, 70);

        laptop.turnOn();
        laptop.showAvailableRam();
        laptop.checkBattery();
    }
}
