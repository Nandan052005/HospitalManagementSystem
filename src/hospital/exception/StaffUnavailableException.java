package hospital.exception;

/**
 * Thrown when attempting to assign a staff member who is
 * marked as unavailable.
 */
public class StaffUnavailableException extends Exception {

    public StaffUnavailableException(String message) {
        super(message);
    }
}
