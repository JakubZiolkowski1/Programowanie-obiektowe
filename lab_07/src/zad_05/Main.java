package zad_05;

public class Main {
    public static void main(String[] args) {
        String[] names = {"Adam", "Jakub", "", null, " s"};
        validateNames(names);

    }

    private static void validateNames(String[] names){
        class NameValidator {
            public boolean isValid(String name) {
                if (name == null) return false;
                if (name.isEmpty())return false;
                if (name.length() < 3)return false;
                return true;
            }
        }

        NameValidator nameValidator = new NameValidator();
        for (String name : names) {
            if (nameValidator.isValid(name)){
                System.out.println("Nazwa " + name + " jest poprawna");
            } else {
                System.out.println("Nazwa " + name + " jest niepoprawna");
            }
        }
    }
}
