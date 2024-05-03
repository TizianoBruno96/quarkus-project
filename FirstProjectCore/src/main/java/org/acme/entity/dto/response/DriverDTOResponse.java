package org.acme.entity.dto.response;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Data Transfer Object (DTO) representing a response for driver-related operations.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class DriverDTOResponse {

    /**
     * The name of the driver.
     */
    protected String name;

    /**
     * The surname of the driver.
     */
    protected String surname;

    /**
     * The email address of the driver (unique identifier).
     */
    protected String email;

    /**
     * List of cars associated with the driver.
     */
    protected List<CarDTOResponse> cars = new ArrayList<>();

    /**
     * List of cities associated with the driver.
     */
    protected List<CityDTOResponse> cities = new ArrayList<>();
}
