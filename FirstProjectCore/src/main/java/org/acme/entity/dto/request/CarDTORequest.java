package org.acme.entity.dto.request;

import lombok.*;

/**
 * Data Transfer Object (DTO) representing a request for car-related operations.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class CarDTORequest {
    /**
     * The brand of the car.
     */
    protected String brand;

    /**
     * The name of the car.
     */
    protected String name;

    /**
     * The fuel capacity of the car.
     */
    protected Double fuelCap;

    /**
     * The number of wheels on the car.
     */
    protected Integer wheelsNum;

    /**
     * The unique plate number of the car.
     */
    protected String plate;

    /**
     * The email of the driver associated with the car.
     */
    protected String emailDriver;
}
