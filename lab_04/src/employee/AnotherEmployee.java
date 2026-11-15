package employee;

import person.Person;

public class AnotherEmployee  {

    public void test() {
        Person person = new Person("Adam", "Małysz");
        System.out.println(person.getFirstName());
//        System.out.println(person.lastName);
    }
}
