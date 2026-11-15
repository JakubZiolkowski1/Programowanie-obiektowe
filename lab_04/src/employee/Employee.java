package employee;

import person.Person;

public class Employee extends Person {

    String position;

    public Employee(String firstName, String lastName, String position) {
        super(firstName, lastName);
        this.position = position;
    }

    public void displayData() {
        System.out.println(this.getFirstName() + this.position + this.lastName);
        // dlaczego firstName nie jest bezpośrednio dostępne
        // bo jest private wiec jest dostepne tylko w klasie Person

        // dlaczego lastName jest dostępne
        // bo jest protected wiec jest dostepne w podklasie

        // czy lepszym projektem zawsze będzie protected zamiast private.
        // nie, lepiej dążyć do jak najlepszej hermetyzacji i private jest bezpieczniejszym wyborem
    }

    public void showInformation(){
        System.out.println(this.getFirstName() + this.position + this.lastName);
    }
}
