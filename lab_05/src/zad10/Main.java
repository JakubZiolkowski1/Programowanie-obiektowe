package zad10;

import zad1.Animal;
import zad1.Dog;

public class Main {
    public static void main(String[] args) {
        Animal animal = new Dog();

        identify(animal);
        animal.makeSound();

        // którą wersję identify() wybierze kompilator, // tą z Animal
        //którą wersję makeSound() wykona JVM, // Dog.makeSound()
        //dlaczego te dwa wywołania zachowują się inaczej.
        // bo przy identify występuje Przeciążanie a przy makeSound wystepuje Nadpisywanie
    }

    static void identify(Animal animal) {
        System.out.println("Animal");
    }

    static void identify(Dog dog) {
        System.out.println("Dog");
    }
}
