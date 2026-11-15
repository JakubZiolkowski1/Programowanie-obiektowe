package zad1;

public class Main {
    public static void main(String[] args) {
        Animal first = new Dog();

        // Jaki jest typ referencji first? Animal
        //Jaki jest rzeczywisty typ obiektu? Dog
        //Która wersja makeSound() zostanie wykonana? Dog
        //Czy przez first można wywołać metodę występującą wyłącznie w Dog? Nie

        first.makeSound();
        //first.digHole();
        Animal second = new Cat();
    }
}
