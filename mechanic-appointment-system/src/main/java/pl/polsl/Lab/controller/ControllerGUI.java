package pl.polsl.Lab.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import pl.polsl.Lab.model.Appointment;
import pl.polsl.Lab.model.Calendar;
import pl.polsl.Lab.model.Customer;
import pl.polsl.Lab.model.DuplicateCustomerIdException;
import pl.polsl.Lab.model.DuplicateVehicleNumberPlateException;
import pl.polsl.Lab.model.Vehicle;
import pl.polsl.Lab.view.AppointmentsSummaryTableModel;
import pl.polsl.Lab.view.AppointmentsTableModel;
import pl.polsl.Lab.view.CustomerTableModel;
import pl.polsl.Lab.view.JFrameView;
import pl.polsl.Lab.view.VehicleTableModel;

/**
 * Controller for the GUI-based mechanic service application.
 *
 * <p>This class handles all user interactions from the Swing GUI and connects
 * them with the application model (Calendar). It processes actions such as adding
 * and deleting customers, vehicles, and appointments, validates input data, and
 * updates the corresponding table models in the GUI.</p>
 *
 * <p>All user input validation, error handling, and updates to combo boxes
 * for owners and vehicles are handled within this controller.</p>
 * 
 * @author Wojciech
 * @version 2.0
 */
public class ControllerGUI {

    /** Main GUI window of the application. */
    private final JFrameView jFrameView;

    /** Central data model storing customers, vehicles, and appointments. */
    private final Calendar calendar;

    /**
     * Constructs the controller and registers GUI event listeners for all buttons.
     *
     * @param jFrameView the main GUI window
     * @param calendar the application data model
     */
    public ControllerGUI(JFrameView jFrameView, Calendar calendar) {
        this.jFrameView = jFrameView;
        this.calendar = calendar;

        // Register button actions
        this.jFrameView.getAddCustomerButton().addActionListener(evt -> addCustomer(evt));
        this.jFrameView.getAddVehicleButton().addActionListener(evt -> addVehicle(evt));
        this.jFrameView.getAddAppoinmentButton().addActionListener(evt -> addAppointment(evt));
        this.jFrameView.getDeleteCustomerButton().addActionListener(evt -> deleteSelectedCustomer(evt));
        this.jFrameView.getDeleteVehicleButton().addActionListener(evt -> deleteSelectedVehicle(evt));
        this.jFrameView.getDeleteAppointmentButton().addActionListener(evt -> deleteSelectedAppointment(evt));
        this.jFrameView.getRefreshAppointmentsSummaryButton().addActionListener(evt -> refreshAppointmentsSummary(evt));

    }
    
    /**
    * Refreshes the appointments summary table displayed in the UI.
    * <p>
    * This method retrieves the current {@link AppointmentsSummaryTableModel}
    * from the summary table component and triggers its {@code refresh()} method,
    * causing the table to rebuild the list of summary records and update its view.
    * </p>
    *
    * @param evt the action event that triggered the refresh operation
    */
   public void refreshAppointmentsSummary(ActionEvent evt) {
       ((AppointmentsSummaryTableModel) jFrameView.getjTable4().getModel()).refresh();
   }

    
    
    /**
     * Adds a new customer after validating user input.
     *
     * @param evt the action event triggered by the "Add Customer" button
     */
    public void addCustomer(ActionEvent evt) {
        String name = jFrameView.getNameTextField().getText().trim();
        String surname = jFrameView.getSurnameTextField().getText().trim();
        String idText = jFrameView.getIdTextField().getText().trim();
        String phoneText = jFrameView.getPhoneNumberTextField().getText().trim();

        // Validation
        if (name.isEmpty() || surname.isEmpty() || idText.isEmpty() || phoneText.isEmpty()) {
            jFrameView.showError("All fields are required.");
            return;
        }
        if (!name.matches("[A-Za-zÀ-ž]+")) {
            jFrameView.showError("Name may only contain letters.");
            return;
        }
        if (!surname.matches("[A-Za-zÀ-ž-]+")) {
            jFrameView.showError("Surname may only contain letters and dashes.");
            return;
        }

        int parsedId, parsedPhone;
        try {
            parsedId = Integer.parseInt(idText);
        } catch (NumberFormatException e) {
            jFrameView.showError("ID must be a number.");
            return;
        }
        try {
            parsedPhone = Integer.parseInt(phoneText);
        } catch (NumberFormatException e) {
            jFrameView.showError("Phone number must be a number.");
            return;
        }

        if (parsedId <= 0) {
            jFrameView.showError("ID must be greater than zero.");
            return;
        }
        if (parsedPhone < 100000000 || parsedPhone > 999999999) {
            jFrameView.showError("Phone number must have 9 digits.");
            return;
        }

        // Add customer to calendar
        try {
            calendar.addCustomer(new Customer(name, surname, parsedId, parsedPhone));
        } catch (DuplicateCustomerIdException e) {
            jFrameView.showError(e.getMessage());
            return;
        }

        // Refresh table and update owner combo box
        ((CustomerTableModel) jFrameView.getjTable1().getModel()).refresh();
        loadOwnerIds();
    }

    /**
     * Adds a new vehicle after validating input.
     *
     * @param evt the action event triggered by the "Add Vehicle" button
     */
    public void addVehicle(ActionEvent evt) {
        String numberPlate = jFrameView.getNumberPlateTextField().getText().trim();
        String model = jFrameView.getModelTextField().getText().trim();
        String yearText = jFrameView.getYearOfProductionTextField().getText().trim();
        String brand = jFrameView.getBrandTextField().getText().trim();
        Object ownerItem = jFrameView.getOwnerComboBox().getSelectedItem();

        if (numberPlate.isEmpty() || model.isEmpty() || yearText.isEmpty() || brand.isEmpty() || ownerItem == null) {
            jFrameView.showError("All fields must be filled.");
            return;
        }
        if (!numberPlate.matches("[A-Z0-9 ]+")) {
            jFrameView.showError("Number plate must contain only upper case letters, digits, and spaces.");
            return;
        }
        if (!model.matches("[A-Za-z0-9 -]+")) {
            jFrameView.showError("Model may contain only letters, digits, spaces, and dashes.");
            return;
        }
        if (!brand.matches("[A-Za-z0-9 -]+")) {
            jFrameView.showError("Brand may contain only letters, digits, spaces, and dashes.");
            return;
        }

        int parsedYear;
        try {
            parsedYear = Integer.parseInt(yearText);
        } catch (NumberFormatException e) {
            jFrameView.showError("Year of production must be a number.");
            return;
        }
        if (parsedYear < 1900 || parsedYear > java.time.LocalDate.now().getYear()) {
            jFrameView.showError("Year of production must be between 1900 and the current year.");
            return;
        }

        int ownerId;
        try {
            ownerId = Integer.parseInt(ownerItem.toString());
        } catch (NumberFormatException e) {
            jFrameView.showError("Selected owner ID is invalid.");
            return;
        }
        Customer owner = calendar.getCustomerById(ownerId);
        if (owner == null) {
            jFrameView.showError("Owner not found.");
            return;
        }

        // Add vehicle to calendar
        try {
            calendar.addVehicle(new Vehicle(numberPlate, model, parsedYear, brand, owner));
        } catch (DuplicateVehicleNumberPlateException e) {
            jFrameView.showError(e.getMessage());
            return;
        }

        ((VehicleTableModel) jFrameView.getjTable2().getModel()).refresh();
        loadVehiclesNumberPlate();
    }

    /**
     * Adds a new appointment for the selected vehicle.
     *
     * @param evt the action event triggered by the "Add Appointment" button
     */
    public void addAppointment(ActionEvent evt) {
        Object dateObj = jFrameView.getSelectedDateTime().getValue();
        String title = jFrameView.getTitleTextField().getText().trim();
        String description = jFrameView.getDescriptionTextField().getText().trim();
        Object vehicleItem = jFrameView.getVehicleComboBox().getSelectedItem();

        if (title.isEmpty()) {
            jFrameView.showError("Appointment title cannot be empty.");
            return;
        }
        if (vehicleItem == null) {
            jFrameView.showError("You must select a vehicle.");
            return;
        }
        if (dateObj == null || !(dateObj instanceof Date)) {
            jFrameView.showError("Invalid or missing appointment date.");
            return;
        }

        Date chosenDate = (Date) dateObj;
        LocalDateTime appointmentDate = LocalDateTime.ofInstant(chosenDate.toInstant(), ZoneId.systemDefault());
        String vehiclePlate = vehicleItem.toString().trim();
        Vehicle vehicle = calendar.getVehicleByNumberPlate(vehiclePlate);

        if (vehicle == null) {
            jFrameView.showError("Vehicle not found in the system.");
            return;
        }

        calendar.addAppointment(new Appointment(vehicle, appointmentDate, title, description));
        ((AppointmentsTableModel) jFrameView.getjTable3().getModel()).refresh();
    }

    /** Deletes the currently selected customer from the table and calendar. */
    public void deleteSelectedCustomer(ActionEvent evt) {
        int row = jFrameView.getjTable1().getSelectedRow();
        if (row == -1) return;

        CustomerTableModel model = (CustomerTableModel) jFrameView.getjTable1().getModel();
        Customer customer = model.getCustomerAt(row);
        calendar.deleteCustomerById(customer);

        model.refresh();
        loadOwnerIds();
    }

    /** Deletes the currently selected vehicle from the table and calendar. */
    public void deleteSelectedVehicle(ActionEvent evt) {
        int row = jFrameView.getjTable2().getSelectedRow();
        if (row == -1) return;

        VehicleTableModel model = (VehicleTableModel) jFrameView.getjTable2().getModel();
        calendar.deleteVehicleByNumberPlate(model.getVehicleAt(row));

        model.refresh();
        loadOwnerIds();
        loadVehiclesNumberPlate();

    }

    /** Deletes the currently selected appointment from the table and calendar. */
    public void deleteSelectedAppointment(ActionEvent evt) {
        int row = jFrameView.getjTable3().getSelectedRow();
        if (row == -1) return;

        AppointmentsTableModel model = (AppointmentsTableModel) jFrameView.getjTable3().getModel();
        Appointment appointment = model.getAppointmentAt(row);
        calendar.deleteAppointment(appointment);

        model.refresh();
        loadOwnerIds();
        loadVehiclesNumberPlate();
    }

    /** Loads all customer IDs into the owner combo box in the GUI. */
    public void loadOwnerIds() {
        var combo = jFrameView.getOwnerComboBox();
        combo.removeAllItems();
        for (var customer : calendar.getCustomers()) {
            combo.addItem(String.valueOf(customer.getId()));
        }
    }

    /** Loads all vehicle number plates into the vehicle combo box in the GUI. */
    public void loadVehiclesNumberPlate() {
        var combo = jFrameView.getVehicleComboBox();
        combo.removeAllItems();
        for (var vehicle : calendar.getVehicles()) {
            combo.addItem(String.valueOf(vehicle.getNumberPlate()));
        }
    }
}
