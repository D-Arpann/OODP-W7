package HospitalManagementSystem;

/**
 * Represents an appointment in the hospital management system.
 * Stores appointment scheduling information between patients and doctors.
 */
public class Appointment {
    private String appointmentID;
    private String appointmentDate;
    private String appointmentTime;

    /**
     * Constructs a new Appointment with the specified details.
     */
    public Appointment(String appointmentID, String appointmentDate, String appointmentTime) {
        this.appointmentID = appointmentID;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
    }

    /**
     * Reschedules the appointment to a new date and time.
     */
    public void rescheduleAppointment() {
        System.out.println("Appointment " + appointmentID + " rescheduled.");
    }

    /**
     * Cancels the scheduled appointment.
     */
    public void cancelAppointment() {
        System.out.println("Appointment " + appointmentID + " cancelled.");
    }

    /**
     * Displays all details of the appointment to the console.
     */
    public void viewAppointmentDetails() {
        System.out.println("Appointment ID: " + appointmentID);
        System.out.println("Date: " + appointmentDate);
        System.out.println("Time: " + appointmentTime);
    }
}


