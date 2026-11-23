package zad_04;

public class Main {
    public static void main(String[] args) {
        Printable[] elements = {
                new Invoice(),
                new Report(),
                new Ticket()
        };

        for (Printable printable : elements) {
            printable.print();
        }
    }
}
