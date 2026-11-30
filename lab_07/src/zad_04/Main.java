package zad_04;

public class Main {
    public static void main(String[] args) {
        PasswordValidator validator = new PasswordValidator();

        validator.validate("Hasło1234");
        System.out.println( validator.getResult());
    }
}
