package org.acme.entity.dto.request;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Data Transfer Object (DTO) representing a request for driver-related operations.
 */
@Getter
@Setter
public class DriverDTORequest {

    /**
     * The name of the driver.
     */
    private String name;

    /**
     * The surname of the driver.
     */
    private String surname;

    /**
     * The email address of the driver (unique identifier).
     */
    private String email;

    /**
     * The license plates associated with the driver.
     */
    private List<String> plates = new ArrayList<>();

    /**
     * The CAPs (postal codes) associated with the driver.
     */
    private List<String> caps = new ArrayList<>();
}
