package zad_14;

public class DatabaseStorage implements Storage {
    @Override
    public void save(String data) {
        System.out.println("Saved in Database: " + data);
    }
}
