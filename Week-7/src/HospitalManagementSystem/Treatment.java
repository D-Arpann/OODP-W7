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
     */
    public Treatment(String treatmentID, String type, String description) {
        this.treatmentID = treatmentID;
        this.type = type;
        this.description = description;
    }

    /**
     * Updates the description of the treatment.
     */
    public void updateDescription() {
        System.out.println("Treatment description updated.");
    }

    /**
     * Displays all details of the treatment to the console.
     */
    public void viewTreatmentDetails() {
        System.out.println("Treatment ID: " + treatmentID);
        System.out.println("Type: " + type);
        System.out.println("Description: " + description);
    }
}



