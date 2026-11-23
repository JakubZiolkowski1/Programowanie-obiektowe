package zad_14;

public class FileStorage implements Storage {

    @Override
    public void save(String data) {
        System.out.println("Saved in file: " + data);
    }
}
