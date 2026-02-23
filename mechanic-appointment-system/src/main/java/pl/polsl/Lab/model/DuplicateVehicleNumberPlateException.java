package pl.polsl.Lab.model;

/**
 * Exception thrown when attempting to add a vehicle whose number plate
 * already exists in the system.
 *
 * @author Wojciech
 * @version 2.0v
 */
public class DuplicateVehicleNumberPlateException extends Exception {

    /**
     * Creates a new exception indicating duplicate vehicle number plate.
     *
     * @param message detail message describing the error
     */
    public DuplicateVehicleNumberPlateException(String message) {
        super(message);
    }
}
