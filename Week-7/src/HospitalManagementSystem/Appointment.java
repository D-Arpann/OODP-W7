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
     * @param appointmentID The unique identifier for tracking the appointment.
     * @param appointmentDate The scheduled date of the appointment (e.g., "2026-01-15").
     * @param appointmentTime The scheduled time of the appointment (e.g., "10:30 AM").
     */
    public Appointment(String appointmentID, String appointmentDate, String appointmentTime) {
        this.appointmentID = appointmentID;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
    }

    /**
     * Reschedules the appointment to a new date and time.
     * Displays a confirmation message after rescheduling.
     * @return void
     */
    public void rescheduleAppointment() {
        System.out.println("Appointment " + appointmentID + " rescheduled.");
    }

    /**
     * Cancels the scheduled appointment.
     * Displays a confirmation message after cancellation.
     * @return void
     */
    public void cancelAppointment() {
        System.out.println("Appointment " + appointmentID + " cancelled.");
    }

    /**
     * Displays all details of the appointment to the console.
     * Outputs appointmentID, date, and time information.
     * @return void
     */
    public void viewAppointmentDetails() {
        System.out.println("Appointment ID: " + appointmentID);
        System.out.println("Date: " + appointmentDate);
        System.out.println("Time: " + appointmentTime);
    }
}
