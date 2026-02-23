package pl.polsl.Lab.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Represents a customer storing personal data such as name, surname,
 * identifier and phone number. A customer may own multiple vehicles.
 *
 * @author Wojciech
 * @version 2.0v
 */
@Setter
@Getter
@ToString
public class Customer {

    /** Customer's first name. */
    private String name;

    /** Customer's surname. */
    private String surname;

    /** Unique identifier of the customer. */
    private int id;

    /** Customer's contact phone number. */
    private int phoneNumber;

    /**
     * Creates a new Customer instance.
     *
     * @param name customer's first name
     * @param surname customer's surname
     * @param id unique customer ID
     * @param phoneNumber customer's phone number
     */
    public Customer(String name, String surname, int id, int phoneNumber) {
        this.name = name;
        this.surname = surname;
        this.id = id;
        this.phoneNumber = phoneNumber;
    }
}
