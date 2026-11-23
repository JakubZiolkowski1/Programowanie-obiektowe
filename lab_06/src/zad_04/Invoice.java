package zad_04;

public class Invoice implements Printable {

    @Override
    public void print() {
        System.out.println("Invoice");
    }

    @Override
    public void printHeader() {
        System.out.println("Printing Invoice Header");
    }
}
