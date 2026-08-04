package hospital.exception;

/**
 * Thrown when attempting to admit a patient who is already
 * in the ADMITTED state.
 */
public class PatientAlreadyAdmittedException extends Exception {

    public PatientAlreadyAdmittedException(String message) {
        super(message);
    }
}
