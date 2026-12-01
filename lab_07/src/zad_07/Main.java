package zad_07;

public class Main {
    public static void main(String[] args) {
        Validator validator = new Validator() {
            @Override
            public boolean isValid(String value) {
                return value != null && value.contains("@") && value.indexOf("@") < value.indexOf(".");
            }
        };

        System.out.println(validator.isValid(null));
        System.out.println(validator.isValid("superemail"));
        System.out.println(validator.isValid("superemail@123"));
        System.out.println(validator.isValid("superemail.pl"));
        System.out.println(validator.isValid("superemail.x@w"));
        System.out.println(validator.isValid("superemail@gmail.com"));
    }
}
