package zad_04;

public interface Printable {
    void print();

    default void printHeader() {
        System.out.println("Printing header");
    }
}
