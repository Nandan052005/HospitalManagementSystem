package hospital.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a patient in the hospital system.
 * 
 * All fields are private and sensitive information can only be
 * modified through controlled, validated methods:
 *   admit(), discharge(), assignStaff(), addMedicalHistory()
 * 
 * No public setters are exposed for sensitive fields.
 */
public class Patient {

    private final String patientId;
    private final String patientName;
    private final int age;
    private final String gender;
    private final String disease;

    private AdmissionStatus admissionStatus;
    private LocalDate admissionDate;
    private LocalDate dischargeDate;
    private Staff assignedStaff;
    private final List<String> medicalHistory;

    /**
     * Constructs a new Patient with the given details.
     * The patient starts in NOT_ADMITTED status with no staff assigned.
     *
     * @param patientId   unique identifier for the patient
     * @param patientName full name of the patient
     * @param age         age of the patient (must be positive)
     * @param gender      gender of the patient
     * @param disease     primary disease or diagnosis
     */
    public Patient(String patientId, String patientName, int age, String gender, String disease) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;
        this.gender = gender;
        this.disease = disease;
        this.admissionStatus = AdmissionStatus.NOT_ADMITTED;
        this.admissionDate = null;
        this.dischargeDate = null;
        this.assignedStaff = null;
        this.medicalHistory = new ArrayList<>();
    }

    // ── Controlled mutation methods ────────────────────────────────────

    /**
     * Admits this patient. Sets the status to ADMITTED and records
     * the admission date as today.
     * 
     * The caller (service layer) must check the transition validity
     * before invoking this method.
     */
    public void admit() {
        this.admissionStatus = AdmissionStatus.ADMITTED;
        this.admissionDate = LocalDate.now();
        this.dischargeDate = null;
    }

    /**
     * Discharges this patient. Sets the status to DISCHARGED and
     * records the discharge date as today.
     * 
     * The caller (service layer) must check the transition validity
     * before invoking this method.
     */
    public void discharge() {
        this.admissionStatus = AdmissionStatus.DISCHARGED;
        this.dischargeDate = LocalDate.now();
        this.assignedStaff = null;
    }

    /**
     * Assigns a staff member to this patient.
     *
     * @param staff the staff member to assign
     */
    public void assignStaff(Staff staff) {
        this.assignedStaff = staff;
    }

    /**
     * Adds a medical history entry for this patient.
     *
     * @param entry a description of the medical event
     */
    public void addMedicalHistory(String entry) {
        this.medicalHistory.add(entry);
    }

    // ── Read-only accessors ────────────────────────────────────────────

    public String getPatientId() {
        return patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getDisease() {
        return disease;
    }

    public AdmissionStatus getAdmissionStatus() {
        return admissionStatus;
    }

    public LocalDate getAdmissionDate() {
        return admissionDate;
    }

    public LocalDate getDischargeDate() {
        return dischargeDate;
    }

    public Staff getAssignedStaff() {
        return assignedStaff;
    }

    /**
     * Returns an unmodifiable view of the patient's medical history.
     * Callers cannot mutate the internal list through this reference.
     *
     * @return immutable list of medical history entries
     */
    public List<String> getMedicalHistory() {
        return Collections.unmodifiableList(medicalHistory);
    }

    // ── Report ─────────────────────────────────────────────────────────

    /**
     * Generates a formatted, human-readable report for this patient.
     *
     * @return multi-line string containing all patient details
     */
    public String getPatientReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("╔══════════════════════════════════════════╗\n");
        sb.append("║          PATIENT REPORT                  ║\n");
        sb.append("╠══════════════════════════════════════════╣\n");
        sb.append(String.format("  Patient ID      : %s%n", patientId));
        sb.append(String.format("  Name            : %s%n", patientName));
        sb.append(String.format("  Age             : %d%n", age));
        sb.append(String.format("  Gender          : %s%n", gender));
        sb.append(String.format("  Disease         : %s%n", disease));
        sb.append(String.format("  Status          : %s%n", admissionStatus.getDisplayName()));
        sb.append(String.format("  Admission Date  : %s%n", admissionDate != null ? admissionDate : "N/A"));
        sb.append(String.format("  Discharge Date  : %s%n", dischargeDate != null ? dischargeDate : "N/A"));
        sb.append(String.format("  Assigned Staff  : %s%n",
                assignedStaff != null ? assignedStaff.getStaffName() + " (" + assignedStaff.getStaffId() + ")" : "None"));
        sb.append("  Medical History :\n");
        if (medicalHistory.isEmpty()) {
            sb.append("    (no records)\n");
        } else {
            for (int i = 0; i < medicalHistory.size(); i++) {
                sb.append(String.format("    %d. %s%n", i + 1, medicalHistory.get(i)));
            }
        }
        sb.append("╚══════════════════════════════════════════╝\n");
        return sb.toString();
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | Age: %d | Disease: %s | Status: %s",
                patientId, patientName, age, disease, admissionStatus.getDisplayName());
    }
}
