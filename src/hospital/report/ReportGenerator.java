package hospital.report;

import hospital.model.Patient;
import hospital.model.Staff;

import java.util.List;

/**
 * Generates read-only, formatted reports for patients and staff.
 * 
 * All methods accept immutable data (or copies) and produce
 * string output — they never modify the underlying objects.
 */
public class ReportGenerator {

    // Prevent instantiation
    private ReportGenerator() {
    }

    /**
     * Generates a detailed report for a single patient.
     *
     * @param patient the patient to report on
     * @return formatted report string
     */
    public static String generatePatientReport(Patient patient) {
        return patient.getPatientReport();
    }

    /**
     * Generates a detailed report for a single staff member.
     *
     * @param staff the staff member to report on
     * @return formatted report string
     */
    public static String generateStaffReport(Staff staff) {
        return staff.getStaffReport();
    }

    /**
     * Generates a summary report of all registered patients.
     *
     * @param patients list of patients (should be an unmodifiable copy)
     * @return formatted report string
     */
    public static String generateAllPatientsReport(List<Patient> patients) {
        if (patients.isEmpty()) {
            return "  No patients registered in the system.\n";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("╔══════════════════════════════════════════════════════════════════╗\n");
        sb.append("║                  ALL PATIENTS REPORT                            ║\n");
        sb.append("╠══════════════════════════════════════════════════════════════════╣\n");
        sb.append(String.format("  Total Patients: %d%n%n", patients.size()));

        for (int i = 0; i < patients.size(); i++) {
            Patient p = patients.get(i);
            sb.append(String.format("  %d. %-10s | %-20s | Age: %-3d | %-15s | Status: %s%n",
                    i + 1,
                    p.getPatientId(),
                    p.getPatientName(),
                    p.getAge(),
                    p.getDisease(),
                    p.getAdmissionStatus().getDisplayName()));
        }

        sb.append("\n╚══════════════════════════════════════════════════════════════════╝\n");
        return sb.toString();
    }

    /**
     * Generates a summary report of all registered staff members.
     *
     * @param staffList list of staff members (should be an unmodifiable copy)
     * @return formatted report string
     */
    public static String generateAllStaffReport(List<Staff> staffList) {
        if (staffList.isEmpty()) {
            return "  No staff members registered in the system.\n";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("╔══════════════════════════════════════════════════════════════════╗\n");
        sb.append("║                   ALL STAFF REPORT                              ║\n");
        sb.append("╠══════════════════════════════════════════════════════════════════╣\n");
        sb.append(String.format("  Total Staff: %d%n%n", staffList.size()));

        for (int i = 0; i < staffList.size(); i++) {
            Staff s = staffList.get(i);
            sb.append(String.format("  %d. %-10s | %-20s | %-15s | %-15s | Available: %s | Patients: %d%n",
                    i + 1,
                    s.getStaffId(),
                    s.getStaffName(),
                    s.getDepartment(),
                    s.getDesignation(),
                    s.isAvailable() ? "Yes" : "No",
                    s.getAssignedPatientIds().size()));
        }

        sb.append("\n╚══════════════════════════════════════════════════════════════════╝\n");
        return sb.toString();
    }
}
