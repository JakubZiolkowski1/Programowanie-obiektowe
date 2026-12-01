package zad_10;

public class NonBlankValidator implements Validator {

    public boolean isValid(
            String text
    ) {
        return text != null
                && !text.isBlank();
    }
}
