package org.acme.entity.dto.response;

import lombok.*;

/**
 * Data Transfer Object (DTO) representing a response for city-related operations.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class CityDTOResponse {

    /**
     * The name of the city.
     */
    protected String name;

    /**
     * The population of the city.
     */
    protected Long population;

    /**
     * The name of the city's president.
     */
    protected String presidentName;

    /**
     * The CAP (Postal Code) of the city (unique identifier).
     */
    protected String cap;
}
