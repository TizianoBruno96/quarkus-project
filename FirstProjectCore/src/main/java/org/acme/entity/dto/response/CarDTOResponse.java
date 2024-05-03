package org.acme.entity.dto.response;

import lombok.*;

/**
 * Data Transfer Object (DTO) representing a response for car-related operations.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class CarDTOResponse {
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
     * The license plate of the car (unique identifier).
     */
    protected String plate;
}
