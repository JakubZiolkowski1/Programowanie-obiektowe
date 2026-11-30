package zad_06;

public class Main {
    public static void main(String[] args) {
        int minimumLength = 5;
        // Zmienna jest effectively final, jeżeli po inicjalizacji nie jest już ponownie przypisywana.

//        minimumLength = 10; // java: local variables referenced from an inner class must be final or effectively final
        class Validator {

            public boolean isValid(
                    String value
            ) {
                return value != null
                        && value.length()
                        >= minimumLength;
            }
        }

        Validator validator = new Validator();

        System.out.println(validator.isValid("1"));
    }
}
