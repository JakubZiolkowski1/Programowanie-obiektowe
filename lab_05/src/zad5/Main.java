package zad5;

import zad1.Animal;
import zad1.Dog;

public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog();
        Animal animal = dog;

        dog.digHole();
        dog.makeSound();

        System.out.println();
        System.out.println(dog.name);

        animal.makeSound();
        animal.name = "Changed";

        System.out.println(animal.name);
        System.out.println(dog.name);
        // Czy upcasting tworzy nowy obiekt? Nie
    }
}
