package zad_10;

public class Main {
    public static void main(String[] args) {
        Validator first = new NonBlankValidator();
        Validator second = new NonBlankValidator();

        System.out.println(first.isValid("Tekst"));
        System.out.println(second.isValid("    "));
    }
}
