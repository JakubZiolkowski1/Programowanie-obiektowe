package zad6;

import zad1.Animal;
import zad1.Cat;
import zad1.Dog;

public class Main {
    public static void main(String[] args) {
        Animal first = new Dog();
        Animal second = new Cat();


        Dog dog = (Dog) first;
        dog.digHole();


        Cat cat = (Cat) second;
        cat.climb();



//        Dog dog1 = (Dog) second; // ClassCastException
//        dog1.digHole();
    }
}
