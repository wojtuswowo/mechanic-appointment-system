package pl.polsl.Lab.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lombok.Getter;

/**
 * Stores application data including customers, vehicles and appointments.
 * Ensures unique customer IDs and number plates for vehicles.
 *
 * @author Wojciech
 * @version 2.0v
 */
@Getter
public class Calendar {

    /** List of registered customers. */
    private final List<Customer> customers = new ArrayList<>();
    
    /** List of vehicles owned by customers. */
    private final List<Vehicle> vehicles = new ArrayList<>();

    /** List of scheduled appointments. */
    private final List<Appointment> appointments = new ArrayList<>();


    /**
     * Adds a new vehicle to the system. Number plate must be unique.
     *
     * @param vehicle vehicle to add
     * @throws DuplicateVehicleNumberPlateException if number plate already exists
     */
    public void addVehicle(Vehicle vehicle) throws DuplicateVehicleNumberPlateException {

        boolean exists = vehicles.stream()
                .anyMatch(v -> v.getNumberPlate().equals(vehicle.getNumberPlate()));

        if (exists) {
            throw new DuplicateVehicleNumberPlateException(
                    "Vehicle number plate already exists: " + vehicle.getNumberPlate()
            );
        }

        vehicles.add(vehicle);
    }


    /**
    * Adds multiple customers at once using varargs.
    * Performs duplicate ID validation both against existing customers
    * and within the provided list.
    *
    * @param customersToAdd customers to be added
    * @throws DuplicateCustomerIdException if any ID already exists
    *         in the system or within the varargs list
    */
    public void addCustomer(Customer... customersToAdd) throws DuplicateCustomerIdException {

        // 1. Check duplicates inside the provided list
        for (int i = 0; i < customersToAdd.length; i++) {
            for (int j = i + 1; j < customersToAdd.length; j++) {
                if (customersToAdd[i].getId() == customersToAdd[j].getId()) {
                    throw new DuplicateCustomerIdException(
                            "Duplicate ID inside argument list: " + customersToAdd[i].getId()
                    );
                }
            }
        }

        // 2. Check duplicates against existing customers in the calendar
        for (Customer newCustomer : customersToAdd) {
            for (Customer existing : customers) {
                if (existing.getId() == newCustomer.getId()) {
                    throw new DuplicateCustomerIdException(
                            "Customer ID already exists: " + newCustomer.getId()
                    );
                }
            }
        }

        // 3. Add all customers (safe because validation already passed)
        for (Customer customer : customersToAdd) {
            customers.add(customer);
        }
    }


    /**
     * Adds a new appointment.
     *
     * @param appointment appointment to add
     */
    public void addAppointment(Appointment appointment) {
        appointments.add(appointment);
    }

    /**
     * Returns a customer by its ID.
     *
     * @param id customer identifier
     * @return matching customer or null if not found
     */
    public Customer getCustomerById(int id) {
        for (Customer customer : customers) {
            if (customer.getId() == id) {
                return customer;
            }
        }
        return null;
    }

    /**
     * Returns a vehicle by its number plate.
     *
     * @param numberPlate vehicle number plate
     * @return matching vehicle or null if not found
     */
    public Vehicle getVehicleByNumberPlate(String numberPlate) {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getNumberPlate().equals(numberPlate)) {
                return vehicle;
            }
        }
        return null;
    }

    /**
     * Deletes a customer if they exist and do not own any vehicles.
     *
     * @param customer customer to delete
     * @return true if removed, false otherwise
     */
    public boolean deleteCustomerById(Customer customer) {
        if (customer == null) return false;

        for (Vehicle v : vehicles) {
            if (v.getOwner() == customer) {
                return false;
            }
        }
        return customers.remove(customer);
    }

    /**
     * Deletes a vehicle if it is not assigned to any appointment.
     *
     * @param vehicle vehicle to delete
     * @return true if removed, false otherwise
     */
    public boolean deleteVehicleByNumberPlate(Vehicle vehicle) {
        if (vehicle == null) return false;

        for (Appointment a : appointments) {
            if (a.getVehicle().equals(vehicle)) {
                return false;
            }
        }
        return vehicles.remove(vehicle);
    }

    /**
     * Deletes an appointment from the system.
     *
     * @param appointment appointment to delete
     * @return true if removed, false if not found
     */
    public boolean deleteAppointment(Appointment appointment) {
        return appointments.remove(appointment);
    }
    
    public AppointmentSummary buildAppointmentSummary(Appointment a) {

        var vehicle = a.getVehicle();
        var owner = vehicle.getOwner();

        return new AppointmentSummary(
            vehicle.getNumberPlate(),
            vehicle.getBrand(),
            vehicle.getModel(),
            owner.getName() + " " + owner.getSurname(),
            a.getDate().toString(),
            a.getTitle(),
            a.getDescription()
    );
}

}
