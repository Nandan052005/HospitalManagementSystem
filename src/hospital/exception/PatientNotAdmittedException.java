package hospital.exception;

/**
 * Thrown when attempting to discharge or assign staff to a patient
 * who is not currently admitted.
 */
public class PatientNotAdmittedException extends Exception {

    public PatientNotAdmittedException(String message) {
        super(message);
    }
}
