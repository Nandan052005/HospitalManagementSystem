package hospital.exception;

/**
 * Thrown when attempting to register a staff member with an ID
 * that already exists in the system.
 */
public class DuplicateStaffException extends Exception {

    public DuplicateStaffException(String message) {
        super(message);
    }
}
