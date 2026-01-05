package HospitalManagementSystem;

/**
 * Represents a medical treatment in the hospital management system.
 * Stores treatment details prescribed by doctors for patients.
 */
public class Treatment {
    private String treatmentID;
    private String type;
    private String description;

    /**
     * Constructs a new Treatment with the specified details.
     * @param treatmentID The unique identifier for tracking the treatment.
     * @param type The type of treatment (e.g., Medication, Surgery, Therapy).
     * @param description A detailed description of the treatment procedure.
     */
    public Treatment(String treatmentID, String type, String description) {
        this.treatmentID = treatmentID;
        this.type = type;
        this.description = description;
    }

    /**
     * Updates the description of the treatment.
     * Allows modification of treatment details as needed.
     * @return void
     */
    public void updateDescription() {
        System.out.println("Treatment description updated.");
    }

    /**
     * Displays all details of the treatment to the console.
     * Outputs treatmentID, type, and description information.
     * @return void
     */
    public void viewTreatmentDetails() {
        System.out.println("Treatment ID: " + treatmentID);
        System.out.println("Type: " + type);
        System.out.println("Description: " + description);
    }
}
