package zad3;

import zad1.Animal;
import zad1.Cat;
import zad1.Cow;
import zad1.Dog;

public class Main {
    public static void main(String[] args) {
        present(new Dog());
        present(new Cat());
        present(new Cow());
        // Dlaczego nie potrzebujemy trzech różnych metod present()?
        // bo present bierze klase Animal
    }

    public static void present(
            Animal animal
    ) {
        System.out.println(animal.getClass().getSimpleName());
        animal.makeSound();
        System.out.println();
    }
}
