package hospital.util;

/**
 * Utility class providing static validation methods for
 * user input throughout the hospital management system.
 * 
 * All methods throw IllegalArgumentException with a
 * descriptive message when validation fails.
 */
public class Validator {

    // Prevent instantiation
    private Validator() {
    }

    /**
     * Validates that the given string is not null and not empty
     * after trimming whitespace.
     *
     * @param value     the string to validate
     * @param fieldName the name of the field (used in the error message)
     * @throws IllegalArgumentException if the value is null or blank
     */
    public static void validateNotEmpty(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be null or empty.");
        }
    }

    /**
     * Validates that the given age is within a reasonable range (0–150).
     *
     * @param age the age to validate
     * @throws IllegalArgumentException if the age is out of range
     */
    public static void validateAge(int age) {
        if (age <= 0 || age > 150) {
            throw new IllegalArgumentException("Age must be between 1 and 150. Provided: " + age);
        }
    }

    /**
     * Validates that a given ID string is not null or empty.
     *
     * @param id        the ID to validate
     * @param fieldName the name of the ID field
     * @throws IllegalArgumentException if the ID is null or blank
     */
    public static void validateId(String id, String fieldName) {
        validateNotEmpty(id, fieldName);
    }

    /**
     * Validates that a menu choice falls within the expected range.
     *
     * @param choice the user's menu selection
     * @param min    minimum valid choice (inclusive)
     * @param max    maximum valid choice (inclusive)
     * @throws IllegalArgumentException if the choice is out of range
     */
    public static void validateMenuChoice(int choice, int min, int max) {
        if (choice < min || choice > max) {
            throw new IllegalArgumentException(
                    String.format("Invalid menu option: %d. Please enter a number between %d and %d.", choice, min, max));
        }
    }
}
