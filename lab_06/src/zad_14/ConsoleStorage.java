package zad_14;

public class ConsoleStorage implements Storage {

    @Override
    public void save(String data) {
        System.out.println("Saved in console: " + data);
    }
}
