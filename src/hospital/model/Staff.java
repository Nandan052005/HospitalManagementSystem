package hospital.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a staff member in the hospital system.
 * 
 * All fields are private. The assigned-patients list is protected
 * and only exposed as an unmodifiable view.
 */
public class Staff {

    private final String staffId;
    private final String staffName;
    private final String department;
    private final String designation;
    private boolean available;
    private final List<String> assignedPatientIds;

    /**
     * Constructs a new Staff member. By default, the staff is
     * marked as available and has no patients assigned.
     *
     * @param staffId     unique identifier for the staff member
     * @param staffName   full name of the staff member
     * @param department  department the staff belongs to
     * @param designation job title / designation
     */
    public Staff(String staffId, String staffName, String department, String designation) {
        this.staffId = staffId;
        this.staffName = staffName;
        this.department = department;
        this.designation = designation;
        this.available = true;
        this.assignedPatientIds = new ArrayList<>();
    }

    // ── Controlled mutation methods ────────────────────────────────────

    /**
     * Assigns a patient (by ID) to this staff member.
     *
     * @param patientId the ID of the patient to assign
     */
    public void assignPatient(String patientId) {
        if (!assignedPatientIds.contains(patientId)) {
            assignedPatientIds.add(patientId);
        }
    }

    /**
     * Removes a patient (by ID) from this staff member's assignments.
     *
     * @param patientId the ID of the patient to remove
     */
    public void removePatient(String patientId) {
        assignedPatientIds.remove(patientId);
    }

    /**
     * Marks this staff member as available for new assignments.
     */
    public void markAvailable() {
        this.available = true;
    }

    /**
     * Marks this staff member as unavailable for new assignments.
     */
    public void markUnavailable() {
        this.available = false;
    }

    // ── Read-only accessors ────────────────────────────────────────────

    public String getStaffId() {
        return staffId;
    }

    public String getStaffName() {
        return staffName;
    }

    public String getDepartment() {
        return department;
    }

    public String getDesignation() {
        return designation;
    }

    public boolean isAvailable() {
        return available;
    }

    /**
     * Returns an unmodifiable view of the assigned patient IDs.
     *
     * @return immutable list of patient IDs
     */
    public List<String> getAssignedPatientIds() {
        return Collections.unmodifiableList(assignedPatientIds);
    }

    // ── Report ─────────────────────────────────────────────────────────

    /**
     * Generates a formatted, human-readable report for this staff member.
     *
     * @return multi-line string containing all staff details
     */
    public String getStaffReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("╔══════════════════════════════════════════╗\n");
        sb.append("║           STAFF REPORT                   ║\n");
        sb.append("╠══════════════════════════════════════════╣\n");
        sb.append(String.format("  Staff ID        : %s%n", staffId));
        sb.append(String.format("  Name            : %s%n", staffName));
        sb.append(String.format("  Department      : %s%n", department));
        sb.append(String.format("  Designation     : %s%n", designation));
        sb.append(String.format("  Available       : %s%n", available ? "Yes" : "No"));
        sb.append("  Assigned Patients:\n");
        if (assignedPatientIds.isEmpty()) {
            sb.append("    (none)\n");
        } else {
            for (int i = 0; i < assignedPatientIds.size(); i++) {
                sb.append(String.format("    %d. %s%n", i + 1, assignedPatientIds.get(i)));
            }
        }
        sb.append("╚══════════════════════════════════════════╝\n");
        return sb.toString();
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | Dept: %s | %s | Available: %s",
                staffId, staffName, department, designation, available ? "Yes" : "No");
    }
}
