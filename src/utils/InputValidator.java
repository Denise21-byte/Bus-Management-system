package utils;

public class InputValidator {

    public static boolean isNullOrEmpty(String input) {
        return input == null || input.trim().isEmpty();
    }

    public static boolean isPositiveInteger(String input) {
        try {
            return Integer.parseInt(input.trim()) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isPositiveDouble(String input) {
        try {
            return Double.parseDouble(input.trim()) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isValidPhone(String phone) {
        return phone != null && phone.trim().matches("^\\+?[0-9]{10,15}$");
    }

    public static boolean isValidEmail(String email) {
        return email != null && email.trim().matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");
    }

    public static boolean isValidId(String id) {
        return id != null && id.trim().matches("^[A-Za-z0-9\\-]+$");
    }

    public static boolean isValidBusType(String type) {
        return type != null && type.trim().matches("(?i)city|express|luxury|school|tourist|electric");
    }

    public static String validate(String input, String fieldName) {
        if (isNullOrEmpty(input)) {
            System.out.println("Error: " + fieldName + " cannot be empty.");
            return null;
        }
        return input.trim();
    }

    public static Integer validatePositiveInt(String input, String fieldName) {
        if (isNullOrEmpty(input)) { System.out.println("Error: " + fieldName + " cannot be empty."); return null; }
        if (!isPositiveInteger(input)) { System.out.println("Error: " + fieldName + " must be a positive integer."); return null; }
        return Integer.parseInt(input.trim());
    }

    public static Double validatePositiveDouble(String input, String fieldName) {
        if (isNullOrEmpty(input)) { System.out.println("Error: " + fieldName + " cannot be empty."); return null; }
        if (!isPositiveDouble(input)) { System.out.println("Error: " + fieldName + " must be a positive number."); return null; }
        return Double.parseDouble(input.trim());
    }
}
