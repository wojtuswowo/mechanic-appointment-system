package pl.polsl.Lab.model;

/**
 * Immutable record representing a summarized view of an appointment.
 * <p>
 * This record is intended for displaying appointment information in
 * a compact form, such as in a table view. It combines details from
 * the appointment, the associated vehicle, and its owner.
 * </p>
 *
 * <ul>
 *   <li>{@code vehicleNumberPlate} – the vehicle's registration number</li>
 *   <li>{@code vehicleBrand} – the brand of the vehicle</li>
 *   <li>{@code vehicleModel} – the model of the vehicle</li>
 *   <li>{@code ownerFullName} – full name of the vehicle's owner</li>
 *   <li>{@code date} – date and time of the appointment</li>
 *   <li>{@code title} – short description or title of the appointment</li>
 *   <li>{@code description} – additional notes about the appointment</li>
 * </ul>
 *
 * @author Wojciech
 * @version 1.0
 */
public record AppointmentSummary(
        String vehicleNumberPlate,
        String vehicleBrand,
        String vehicleModel,
        String ownerFullName,
        String date,
        String title,
        String description
) {}
