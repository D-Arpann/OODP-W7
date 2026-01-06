package HospitalManagementSystem;

/**
 * Represents a doctor in the hospital management system.
 * Extends Person class and adds doctor-specific functionality.
 */
public class Doctor extends Person {
    private String doctorID;
    private String department;

    /**
     * Constructs a new Doctor with the specified details.
     */
    public Doctor(String personID, String name, int age, String gender, String address, String contactDetails, String doctorID, String department) {
        super(personID, name, age, gender, address, contactDetails);
        this.doctorID = doctorID;
        this.department = department;
    }

    /**
     * Allows the doctor to view details of a patient.
     */
    public void seePatientDetails() {
        System.out.println("Viewing patient details...");
    }

    /**
     * Prescribes a treatment or medication for a patient.
     */
    public void prescribeTreatment() {
        System.out.println("Treatment prescribed by Dr. " + name);
    }
}



