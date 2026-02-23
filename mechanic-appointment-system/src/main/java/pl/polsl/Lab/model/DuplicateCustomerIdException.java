package pl.polsl.Lab.model;

/**
 * Exception thrown when attempting to create or register a customer
 * with an identifier that already exists in the system.
 * 
 * @author Wojciech Korga
 * @version 2.0
 */
public class DuplicateCustomerIdException extends Exception {

    /**
     * Creates a new exception indicating duplicated customer identifier.
     * 
     * @param message detailed information about the cause of the exception
     */
    public DuplicateCustomerIdException(String message) {
        super(message);
    }
}
