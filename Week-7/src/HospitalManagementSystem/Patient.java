package HospitalManagementSystem;

/**
 * Represents a patient in the hospital management system.
 * Extends Person class and adds patient-specific functionality.
 */
public class Patient extends Person {
    private String patientID;

    /**
     * Constructs a new Patient with the specified details.
     * @param personID The unique identifier inherited from Person.
     * @param name The full name of the patient.
     * @param age The age of the patient in years.
     * @param gender The gender of the patient.
     * @param address The residential address of the patient.
     * @param contactDetails The phone number or email for contacting the patient.
     * @param patientID The unique patient identifier used for medical records.
     */
    public Patient(String personID, String name, int age, String gender, String address, String contactDetails, String patientID) {
        super(personID, name, age, gender, address, contactDetails);
        this.patientID = patientID;
    }

    /**
     * Books a new appointment for the patient with a doctor.
     * Displays a confirmation message upon successful booking.
     * @return void
     */
    public void bookAppointment() {
        System.out.println("Appointment booked for patient: " + name);
    }
}
