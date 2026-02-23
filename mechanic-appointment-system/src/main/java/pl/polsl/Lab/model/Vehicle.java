package pl.polsl.Lab.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Represents a vehicle with basic information such as number plate,
 * brand, model, production year and its owner.
 *
 * @author Wojciech Korga
 * @version 2.0
 */
@Setter
@Getter
@ToString
public class Vehicle {

    /** Vehicle registration number. */
    private String numberPlate;

    /** Vehicle model name. */
    private String model;

    /** Year when the vehicle was produced. */
    private int yearOfProduction;

    /** Manufacturer brand of the vehicle. */
    private String brand;

    /** Owner of the vehicle. */
    private Customer owner;

    /**
     * Constructs a new Vehicle object.
     *
     * @param numberPlate registration plate of the vehicle
     * @param model model name of the vehicle
     * @param yearOfProduction year when the vehicle was produced
     * @param brand brand/manufacturer of the vehicle
     * @param owner owner of the vehicle
     */
    public Vehicle(String numberPlate, String model, int yearOfProduction, String brand, Customer owner) {
        this.numberPlate = numberPlate;
        this.model = model;
        this.yearOfProduction = yearOfProduction;
        this.brand = brand;
        this.owner = owner;
    }

}
