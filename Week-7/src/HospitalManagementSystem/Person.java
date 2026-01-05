package HospitalManagementSystem;

/**
 * Base class representing a person in the hospital management system.
 * This class serves as the parent for Patient and Doctor classes.
 */
public class Person {
    protected String personID;
    protected String name;
    protected int age;
    protected String gender;
    protected String address;
    protected String contactDetails;

    /**
     * Constructs a new Person with the specified details.
     * @param personID The unique identifier assigned to the person.
     * @param name The full name of the person.
     * @param age The age of the person in years.
     * @param gender The gender of the person (e.g., Male, Female).
     * @param address The residential address of the person.
     * @param contactDetails The phone number or email for contacting the person.
     */
    public Person(String personID, String name, int age, String gender, String address, String contactDetails) {
        this.personID = personID;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.address = address;
        this.contactDetails = contactDetails;
    }

    /**
     * Displays all personal details of the person to the console.
     * Outputs personID, name, age, gender, address, and contact details.
     * @return void
     */
    public void viewPersonalDetails() {
        System.out.println("Person ID: " + personID);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Address: " + address);
        System.out.println("Contact Details: " + contactDetails);
    }
}
