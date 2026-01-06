package HospitalManagementSystem;

/**
 * Represents a patient in the hospital management system.
 * Extends Person class and adds patient-specific functionality.
 */
public class Patient extends Person {
    private String patientID;

    /**
     * Constructs a new Patient with the specified details.
     */
    public Patient(String personID, String name, int age, String gender, String address, String contactDetails, String patientID) {
        super(personID, name, age, gender, address, contactDetails);
        this.patientID = patientID;
    }

    /**
     * Books a new appointment for the patient with a doctor.
     */
    public void bookAppointment() {
        System.out.println("Appointment booked for patient: " + name);
    }
}



