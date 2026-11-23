package zad_08;

public class TextDocument implements  ReadWrite{
    @Override
    public void read() {
        System.out.println("Read");
    }

    @Override
    public void write() {
        System.out.println("Write");
    }
}
