package pl.polsl.Lab;

import java.time.LocalDateTime;
import javax.swing.SwingUtilities;
import pl.polsl.Lab.controller.ControllerGUI;
import pl.polsl.Lab.model.Appointment;
import pl.polsl.Lab.model.Calendar;
import pl.polsl.Lab.model.Customer;
import pl.polsl.Lab.model.DuplicateCustomerIdException;
import pl.polsl.Lab.model.DuplicateVehicleNumberPlateException;
import pl.polsl.Lab.model.Vehicle;
import pl.polsl.Lab.view.JFrameView;

/**
 * Main entry point of the mechanic service application.
 *
 * <p>This class initializes the core application components, creates example
 * data (customers, vehicles, appointments), sets up the graphical user
 * interface (Swing-based JFrameView), and connects the GUI with the controller
 * (ControllerGUI).</p>
 *
 * <p>This is the only class containing the {@code main()} method in the project,
 * as required by the specification.</p>
 *
 * <p>The application uses a GUI; all interactions, validations, and error messages
 * are handled via the GUI. No console input/output is used.</p>
 *
 * @author Wojciech Korga
 * @version 2.0
 */
public class Mechanic {

    /**
     * Main method launching the application.
     *
     * This method performs the following steps:
     * <ol>
     *   <li>Initializes the {@link Calendar} model, which stores customers, vehicles, and appointments.</li>
     *   <li>Adds sample customers to the calendar for demonstration purposes.</li>
     *   <li>Adds sample vehicles linked to the example customers.</li>
     *   <li>Adds sample appointments associated with the vehicles.</li>
     *   <li>Creates the main GUI window {@link JFrameView} and launches it on the
     *       Swing Event Dispatch Thread.</li>
     *   <li>Instantiates {@link ControllerGUI} to bind the model and view, and
     *       populates the combo boxes with customer IDs and vehicle number plates.</li>
     * </ol>
     * 
     *
     * <p>All sample data additions are wrapped in try-catch blocks for duplicate checks.
     * Exceptions are ignored because the sample data is guaranteed to be valid.</p>
     *
     * @param args command-line arguments (not used in version 2.0, kept for compatibility)
     */
    public static void main(String[] args) {

        // Initialize the main calendar model
        Calendar calendar = new Calendar();

        // Create example customers
        try {
            calendar.addCustomer(new Customer("Jakub", "Nowak", 1, 321321321),
                                 new Customer("Adam", "Kowalski", 2, 123123123));
        } catch (DuplicateCustomerIdException e) {
            // Ignored because example data is unique
        }

        // Create example vehicles owned by the customers
        try {
            calendar.addVehicle(new Vehicle("SG 123123", "C4", 2015, "Citroen",
                    calendar.getCustomers().get(0)));
            calendar.addVehicle(new Vehicle("SK 5432", "Partner", 2004, "Peugeot",
                    calendar.getCustomers().get(1)));
        } catch (DuplicateVehicleNumberPlateException e) {
            // Ignored because example data is unique
        }

        // Create example appointments for the vehicles
        calendar.addAppointment(new Appointment(
                calendar.getVehicles().get(0),
                LocalDateTime.parse("2025-01-26T10:00:00"),
                "mala naprawa",
                " "
        ));

        calendar.addAppointment(new Appointment(
                calendar.getVehicles().get(1),
                LocalDateTime.parse("2025-01-28T08:00:00"),
                "wymiana opon",
                "opony zimowe"
        ));

        // Initialize the main GUI window
        JFrameView jFrameView = new JFrameView(calendar);

        // Launch GUI on Swing Event Dispatch Thread for thread safety
        SwingUtilities.invokeLater(() -> jFrameView.setVisible(true));

        // Connect controller with model and view
        ControllerGUI controllerGUI = new ControllerGUI(jFrameView, calendar);

        // Populate combo boxes in the GUI with customer IDs and vehicle number plates
        controllerGUI.loadOwnerIds();
        controllerGUI.loadVehiclesNumberPlate();
    }
}
