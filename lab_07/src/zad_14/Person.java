package zad_14;

public class Person {

    private String name;

    public Person(String name) {
        this.name = name;
    }

    protected String getName() {
        return this.name;
    }

    public void identify() { // metoda nie moze byc final jezeli ją nadpisujemy
        System.out.println(
                "Person: " + this.name
        );
    }
}