package zad_14;

public class Student extends Person {

    private int albumNumber;

    public Student(String name, int albumNumber) {
        super(name); // Brak podania name do nadklasy
        this.albumNumber = albumNumber;
    }

    @Override
    public void identify() {
        System.out.println(
                getName()
                        + " / "
                        + albumNumber
        );
    }
}
