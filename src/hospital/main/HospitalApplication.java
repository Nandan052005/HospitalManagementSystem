package hospital.main;

import hospital.exception.*;
import hospital.model.Patient;
import hospital.model.Staff;
import hospital.report.ReportGenerator;
import hospital.service.HospitalService;

import java.util.Scanner;

/**
 * Entry point for the Hospital Management System.
 * 
 * Provides a menu-driven console interface that loops until
 * the user selects "Exit". All user interaction happens through
 * the Scanner class and System.out.
 */
public class HospitalApplication {

    private static final HospitalService service = new HospitalService();
    private static final Scanner scanner = new Scanner(System.in);

    // ── ANSI-style separators (pure ASCII for cross-platform) ──────
    private static final String SEPARATOR = "════════════════════════════════════════════";
    private static final String THIN_SEP  = "--------------------------------------------";

    public static void main(String[] args) {
        System.out.println("\n" + SEPARATOR);
        System.out.println("   HOSPITAL MANAGEMENT SYSTEM");
        System.out.println(SEPARATOR);
        System.out.println("   Welcome! Type a menu number to begin.\n");

        boolean running = true;

        while (running) {
            displayMenu();
            int choice = readIntInput("Enter your choice: ");

            try {
                switch (choice) {
                    case 1:
                        registerPatient();
                        break;
                    case 2:
                        registerStaff();
                        break;
                    case 3:
                        admitPatient();
                        break;
                    case 4:
                        assignStaff();
                        break;
                    case 5:
                        dischargePatient();
                        break;
                    case 6:
                        viewPatient();
                        break;
                    case 7:
                        viewStaff();
                        break;
                    case 8:
                        viewAllPatients();
                        break;
                    case 9:
                        viewAllStaff();
                        break;
                    case 10:
                        running = false;
                        System.out.println("\n  Thank you for using Hospital Management System.");
                        System.out.println("  Goodbye!\n");
                        break;
                    default:
                        System.out.println("\n  [!] Invalid option. Please choose between 1 and 10.\n");
                }
            } catch (PatientAlreadyAdmittedException | PatientNotAdmittedException
                    | StaffUnavailableException | DuplicatePatientException
                    | DuplicateStaffException e) {
                System.out.println("\n  [ERROR] " + e.getMessage() + "\n");
            } catch (IllegalArgumentException e) {
                System.out.println("\n  [VALIDATION ERROR] " + e.getMessage() + "\n");
            }
        }

        scanner.close();
    }

    // ══════════════════════════════════════════════════════════════════
    //  MENU DISPLAY
    // ══════════════════════════════════════════════════════════════════

    private static void displayMenu() {
        System.out.println(SEPARATOR);
        System.out.println("          MAIN MENU");
        System.out.println(SEPARATOR);
        System.out.println("  1.  Register Patient");
        System.out.println("  2.  Register Staff");
        System.out.println("  3.  Admit Patient");
        System.out.println("  4.  Assign Staff to Patient");
        System.out.println("  5.  Discharge Patient");
        System.out.println("  6.  View Patient");
        System.out.println("  7.  View Staff");
        System.out.println("  8.  View All Patients");
        System.out.println("  9.  View All Staff");
        System.out.println("  10. Exit");
        System.out.println(THIN_SEP);
    }

    // ══════════════════════════════════════════════════════════════════
    //  MENU ACTIONS
    // ══════════════════════════════════════════════════════════════════

    /**
     * Menu option 1 — Register a new patient.
     */
    private static void registerPatient() throws DuplicatePatientException {
        System.out.println("\n" + THIN_SEP);
        System.out.println("  >> Register New Patient");
        System.out.println(THIN_SEP);

        String id = readStringInput("  Patient ID   : ");
        String name = readStringInput("  Patient Name : ");
        int age = readIntInput("  Age          : ");
        String gender = readStringInput("  Gender       : ");
        String disease = readStringInput("  Disease      : ");

        service.registerPatient(id, name, age, gender, disease);
        System.out.println("\n  [✓] Patient '" + name + "' registered successfully with ID: " + id + "\n");
    }

    /**
     * Menu option 2 — Register a new staff member.
     */
    private static void registerStaff() throws DuplicateStaffException {
        System.out.println("\n" + THIN_SEP);
        System.out.println("  >> Register New Staff");
        System.out.println(THIN_SEP);

        String id = readStringInput("  Staff ID     : ");
        String name = readStringInput("  Staff Name   : ");
        String dept = readStringInput("  Department   : ");
        String desig = readStringInput("  Designation  : ");

        service.registerStaff(id, name, dept, desig);
        System.out.println("\n  [✓] Staff '" + name + "' registered successfully with ID: " + id + "\n");
    }

    /**
     * Menu option 3 — Admit a registered patient.
     */
    private static void admitPatient() throws PatientAlreadyAdmittedException {
        System.out.println("\n" + THIN_SEP);
        System.out.println("  >> Admit Patient");
        System.out.println(THIN_SEP);

        String id = readStringInput("  Patient ID : ");
        service.admitPatient(id);
        System.out.println("\n  [✓] Patient '" + id + "' has been admitted.\n");
    }

    /**
     * Menu option 4 — Assign a staff member to a patient.
     */
    private static void assignStaff() throws PatientNotAdmittedException, StaffUnavailableException {
        System.out.println("\n" + THIN_SEP);
        System.out.println("  >> Assign Staff to Patient");
        System.out.println(THIN_SEP);

        String patientId = readStringInput("  Patient ID : ");
        String staffId = readStringInput("  Staff ID   : ");
        service.assignStaffToPatient(patientId, staffId);
        System.out.println("\n  [✓] Staff '" + staffId + "' assigned to Patient '" + patientId + "'.\n");
    }

    /**
     * Menu option 5 — Discharge an admitted patient.
     */
    private static void dischargePatient() throws PatientNotAdmittedException {
        System.out.println("\n" + THIN_SEP);
        System.out.println("  >> Discharge Patient");
        System.out.println(THIN_SEP);

        String id = readStringInput("  Patient ID : ");
        service.dischargePatient(id);
        System.out.println("\n  [✓] Patient '" + id + "' has been discharged.\n");
    }

    /**
     * Menu option 6 — View a single patient's report.
     */
    private static void viewPatient() {
        System.out.println("\n" + THIN_SEP);
        System.out.println("  >> View Patient Details");
        System.out.println(THIN_SEP);

        String id = readStringInput("  Patient ID : ");
        Patient patient = service.getPatient(id);
        System.out.println();
        System.out.println(ReportGenerator.generatePatientReport(patient));
    }

    /**
     * Menu option 7 — View a single staff member's report.
     */
    private static void viewStaff() {
        System.out.println("\n" + THIN_SEP);
        System.out.println("  >> View Staff Details");
        System.out.println(THIN_SEP);

        String id = readStringInput("  Staff ID : ");
        Staff staff = service.getStaff(id);
        System.out.println();
        System.out.println(ReportGenerator.generateStaffReport(staff));
    }

    /**
     * Menu option 8 — View all patients summary report.
     */
    private static void viewAllPatients() {
        System.out.println();
        System.out.println(ReportGenerator.generateAllPatientsReport(service.getAllPatients()));
    }

    /**
     * Menu option 9 — View all staff summary report.
     */
    private static void viewAllStaff() {
        System.out.println();
        System.out.println(ReportGenerator.generateAllStaffReport(service.getAllStaff()));
    }

    // ══════════════════════════════════════════════════════════════════
    //  INPUT HELPERS
    // ══════════════════════════════════════════════════════════════════

    /**
     * Reads a non-empty trimmed string from the console.
     *
     * @param prompt the prompt to display
     * @return trimmed user input
     */
    private static String readStringInput(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        return input;
    }

    /**
     * Reads an integer from the console, re-prompting on invalid input.
     *
     * @param prompt the prompt to display
     * @return a valid integer
     */
    private static int readIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("  [!] Please enter a valid number.\n");
            }
        }
    }
}
