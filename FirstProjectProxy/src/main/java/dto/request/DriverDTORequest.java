package dto.request;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Data Transfer Object (DTO) representing a request for driver-related operations.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class DriverDTORequest {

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
     * The license plates associated with the driver.
     */
    protected List<String> plates = new ArrayList<>();

    /**
     * The CAPs (postal codes) associated with the driver.
     */
    protected List<String> caps = new ArrayList<>();
}