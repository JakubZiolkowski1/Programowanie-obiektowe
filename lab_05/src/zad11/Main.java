package zad11;

public class Main {
    public static void main(String[] args) {
        Animal animal = new GuideDog();

        System.out.println(animal instanceof Animal); // true
        System.out.println(animal instanceof Dog); // true
        System.out.println(animal instanceof GuideDog);// true
        System.out.println(animal.getClass() == Animal.class); // false
        System.out.println(animal.getClass() == Dog.class); // false
        System.out.println(animal.getClass() == GuideDog.class); // true
    }
}
