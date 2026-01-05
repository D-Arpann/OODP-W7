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
     * @param personID The unique identifier inherited from Person.
     * @param name The full name of the doctor.
     * @param age The age of the doctor in years.
     * @param gender The gender of the doctor.
     * @param address The residential address of the doctor.
     * @param contactDetails The phone number or email for contacting the doctor.
     * @param doctorID The unique doctor identifier used in the hospital system.
     * @param department The medical department where the doctor works (e.g., Cardiology, Neurology).
     */
    public Doctor(String personID, String name, int age, String gender, String address, String contactDetails, String doctorID, String department) {
        super(personID, name, age, gender, address, contactDetails);
        this.doctorID = doctorID;
        this.department = department;
    }

    /**
     * Allows the doctor to view details of a patient.
     * Displays patient information for consultation purposes.
     * @return void
     */
    public void seePatientDetails() {
        System.out.println("Viewing patient details...");
    }

    /**
     * Prescribes a treatment or medication for a patient.
     * Records the prescription under the doctor's name.
     * @return void
     */
    public void prescribeTreatment() {
        System.out.println("Treatment prescribed by Dr. " + name);
    }
}
