package pl.polsl.Lab.model;

import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Represents an appointment assigned to a specific vehicle,
 * storing date, title, and related details.
 *
 * @author Wojciech
 * @version 2.0v
 */
@Setter
@Getter
@ToString
public class Appointment {

    /** Vehicle associated with this appointment. */
    private Vehicle vehicle;

    /** Date and time of the appointment. */
    private LocalDateTime date;

    /** Short title describing the appointment. */
    private String title;

    /** Additional description of the appointment. */
    private String description;

    /**
     * Creates a new Appointment instance.
     *
     * @param vehicle vehicle linked to the appointment
     * @param date appointment date and time
     * @param title short appointment title
     * @param description detailed appointment information
     */
    public Appointment(Vehicle vehicle, LocalDateTime date, String title, String description) {
        this.vehicle = vehicle;
        this.date = date;
        this.title = title;
        this.description = description;
    }

    
}
