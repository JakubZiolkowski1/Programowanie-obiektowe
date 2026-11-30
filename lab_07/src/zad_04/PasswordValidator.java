package zad_04;

public class PasswordValidator {
    private ValidationResult result;

    private class ValidationResult {
        private boolean valid;
        private String message;

        public ValidationResult(boolean valid, String message) {
            this.valid = valid;
            this.message = message;
        }
    }

    public String getResult() {
        return result.message;
    }

    public boolean validate(String password) {
        if (password == null || password.length() < 8) {
            result = new ValidationResult(false, "Hasło musi mieć conajmniej 8 znaków");
            return false;
        }

        if (password.equals("12345678")) {
            result = new ValidationResult(false,"Nice try");
            return false;
        }

        result = new ValidationResult(true,"OK");
        return true;
    }
}
