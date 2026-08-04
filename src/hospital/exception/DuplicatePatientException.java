package hospital.exception;

/**
 * Thrown when attempting to register a patient with an ID
 * that already exists in the system.
 */
public class DuplicatePatientException extends Exception {

    public DuplicatePatientException(String message) {
        super(message);
    }
}
