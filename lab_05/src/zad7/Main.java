package zad7;

import zad1.Animal;
import zad1.Cat;
import zad1.Dog;

public class Main {
    public static void main(String[] args) {

    }

    public static void specialAction(
            Animal animal
    ) {
        if (animal instanceof Dog dog) {
            dog.digHole();
        } else if (animal instanceof Cat cat) {
            cat.climb();
        }
    }
}
