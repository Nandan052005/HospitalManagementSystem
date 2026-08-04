package hospital.service;

import hospital.exception.*;
import hospital.model.AdmissionStatus;
import hospital.model.Patient;
import hospital.model.Staff;
import hospital.util.Validator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Core service class containing all business logic for the
 * Hospital Management System.
 * 
 * Patients and staff are stored in HashMaps keyed by their
 * respective IDs for O(1) lookup.
 */
public class HospitalService {

    /** Patients stored by Patient ID */
    private final Map<String, Patient> patients;

    /** Staff stored by Staff ID */
    private final Map<String, Staff> staffMembers;

    public HospitalService() {
        this.patients = new HashMap<>();
        this.staffMembers = new HashMap<>();
    }

    // ══════════════════════════════════════════════════════════════════
    //  PATIENT OPERATIONS
    // ══════════════════════════════════════════════════════════════════

    /**
     * Registers a new patient in the system.
     *
     * @param patientId   unique ID
     * @param patientName full name
     * @param age         patient age
     * @param gender      patient gender
     * @param disease     primary diagnosis
     * @throws DuplicatePatientException if the ID already exists
     * @throws IllegalArgumentException  if any input is invalid
     */
    public void registerPatient(String patientId, String patientName, int age, String gender, String disease)
            throws DuplicatePatientException {
        // Validate inputs
        Validator.validateId(patientId, "Patient ID");
        Validator.validateNotEmpty(patientName, "Patient Name");
        Validator.validateAge(age);
        Validator.validateNotEmpty(gender, "Gender");
        Validator.validateNotEmpty(disease, "Disease");

        if (patients.containsKey(patientId)) {
            throw new DuplicatePatientException("Patient with ID '" + patientId + "' already exists.");
        }

        Patient patient = new Patient(patientId, patientName, age, gender, disease);
        patients.put(patientId, patient);
    }

    /**
     * Admits a patient (transition: NOT_ADMITTED → ADMITTED).
     *
     * @param patientId the patient to admit
     * @throws PatientAlreadyAdmittedException if the patient is already admitted or discharged
     * @throws IllegalArgumentException        if the patient ID is not found
     */
    public void admitPatient(String patientId) throws PatientAlreadyAdmittedException {
        Patient patient = findPatientOrThrow(patientId);

        if (!patient.getAdmissionStatus().canTransitionTo(AdmissionStatus.ADMITTED)) {
            if (patient.getAdmissionStatus() == AdmissionStatus.ADMITTED) {
                throw new PatientAlreadyAdmittedException(
                        "Patient '" + patientId + "' is already admitted.");
            } else {
                throw new PatientAlreadyAdmittedException(
                        "Patient '" + patientId + "' has already been discharged and cannot be re-admitted.");
            }
        }

        patient.admit();
        patient.addMedicalHistory("Admitted on " + patient.getAdmissionDate());
    }

    /**
     * Discharges an admitted patient (transition: ADMITTED → DISCHARGED).
     *
     * @param patientId the patient to discharge
     * @throws PatientNotAdmittedException if the patient is not currently admitted
     * @throws IllegalArgumentException    if the patient ID is not found
     */
    public void dischargePatient(String patientId) throws PatientNotAdmittedException {
        Patient patient = findPatientOrThrow(patientId);

        if (!patient.getAdmissionStatus().canTransitionTo(AdmissionStatus.DISCHARGED)) {
            throw new PatientNotAdmittedException(
                    "Patient '" + patientId + "' is not currently admitted. Current status: "
                            + patient.getAdmissionStatus().getDisplayName());
        }

        // Remove patient from assigned staff's list, if any
        if (patient.getAssignedStaff() != null) {
            patient.getAssignedStaff().removePatient(patientId);
        }

        patient.discharge();
        patient.addMedicalHistory("Discharged on " + patient.getDischargeDate());
    }

    /**
     * Assigns a staff member to an admitted patient.
     *
     * @param patientId the patient ID
     * @param staffId   the staff ID
     * @throws PatientNotAdmittedException if the patient is not admitted
     * @throws StaffUnavailableException   if the staff is unavailable
     * @throws IllegalArgumentException    if patient or staff ID is not found
     */
    public void assignStaffToPatient(String patientId, String staffId)
            throws PatientNotAdmittedException, StaffUnavailableException {
        Patient patient = findPatientOrThrow(patientId);
        Staff staff = findStaffOrThrow(staffId);

        if (patient.getAdmissionStatus() != AdmissionStatus.ADMITTED) {
            throw new PatientNotAdmittedException(
                    "Cannot assign staff. Patient '" + patientId + "' is not currently admitted. Status: "
                            + patient.getAdmissionStatus().getDisplayName());
        }

        if (!staff.isAvailable()) {
            throw new StaffUnavailableException(
                    "Staff member '" + staffId + "' (" + staff.getStaffName() + ") is currently unavailable.");
        }

        // Remove from previous staff if reassigning
        if (patient.getAssignedStaff() != null) {
            patient.getAssignedStaff().removePatient(patientId);
        }

        patient.assignStaff(staff);
        staff.assignPatient(patientId);
        patient.addMedicalHistory("Assigned to Dr./Staff " + staff.getStaffName() + " (" + staffId + ")");
    }

    /**
     * Retrieves a patient by ID.
     *
     * @param patientId the patient ID
     * @return the Patient object
     * @throws IllegalArgumentException if not found
     */
    public Patient getPatient(String patientId) {
        return findPatientOrThrow(patientId);
    }

    /**
     * Returns an unmodifiable list of all registered patients.
     *
     * @return immutable list of patients
     */
    public List<Patient> getAllPatients() {
        return Collections.unmodifiableList(new ArrayList<>(patients.values()));
    }

    // ══════════════════════════════════════════════════════════════════
    //  STAFF OPERATIONS
    // ══════════════════════════════════════════════════════════════════

    /**
     * Registers a new staff member in the system.
     *
     * @param staffId     unique ID
     * @param staffName   full name
     * @param department  department name
     * @param designation job title
     * @throws DuplicateStaffException  if the ID already exists
     * @throws IllegalArgumentException if any input is invalid
     */
    public void registerStaff(String staffId, String staffName, String department, String designation)
            throws DuplicateStaffException {
        Validator.validateId(staffId, "Staff ID");
        Validator.validateNotEmpty(staffName, "Staff Name");
        Validator.validateNotEmpty(department, "Department");
        Validator.validateNotEmpty(designation, "Designation");

        if (staffMembers.containsKey(staffId)) {
            throw new DuplicateStaffException("Staff member with ID '" + staffId + "' already exists.");
        }

        Staff staff = new Staff(staffId, staffName, department, designation);
        staffMembers.put(staffId, staff);
    }

    /**
     * Retrieves a staff member by ID.
     *
     * @param staffId the staff ID
     * @return the Staff object
     * @throws IllegalArgumentException if not found
     */
    public Staff getStaff(String staffId) {
        return findStaffOrThrow(staffId);
    }

    /**
     * Returns an unmodifiable list of all registered staff members.
     *
     * @return immutable list of staff
     */
    public List<Staff> getAllStaff() {
        return Collections.unmodifiableList(new ArrayList<>(staffMembers.values()));
    }

    // ══════════════════════════════════════════════════════════════════
    //  PRIVATE HELPERS
    // ══════════════════════════════════════════════════════════════════

    /**
     * Looks up a patient by ID and throws if not found.
     */
    private Patient findPatientOrThrow(String patientId) {
        Validator.validateId(patientId, "Patient ID");
        Patient patient = patients.get(patientId);
        if (patient == null) {
            throw new IllegalArgumentException("No patient found with ID: " + patientId);
        }
        return patient;
    }

    /**
     * Looks up a staff member by ID and throws if not found.
     */
    private Staff findStaffOrThrow(String staffId) {
        Validator.validateId(staffId, "Staff ID");
        Staff staff = staffMembers.get(staffId);
        if (staff == null) {
            throw new IllegalArgumentException("No staff member found with ID: " + staffId);
        }
        return staff;
    }
}
