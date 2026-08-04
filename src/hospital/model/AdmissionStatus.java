package hospital.model;

/**
 * Enum representing the admission status of a patient.
 * 
 * Valid transitions:
 *   NOT_ADMITTED → ADMITTED → DISCHARGED
 * 
 * Any other transition is considered invalid and should
 * be prevented by the service layer using custom exceptions.
 */
public enum AdmissionStatus {

    NOT_ADMITTED("Not Admitted"),
    ADMITTED("Admitted"),
    DISCHARGED("Discharged");

    private final String displayName;

    AdmissionStatus(String displayName) {
        this.displayName = displayName;
    }

    /**
     * Returns a human-readable display name for this status.
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Checks whether a transition from this status to the given
     * target status is valid according to the state machine:
     *   NOT_ADMITTED → ADMITTED → DISCHARGED
     *
     * @param target the desired next status
     * @return true if the transition is allowed, false otherwise
     */
    public boolean canTransitionTo(AdmissionStatus target) {
        switch (this) {
            case NOT_ADMITTED:
                return target == ADMITTED;
            case ADMITTED:
                return target == DISCHARGED;
            case DISCHARGED:
                return false; // terminal state
            default:
                return false;
        }
    }

    @Override
    public String toString() {
        return displayName;
    }
}
