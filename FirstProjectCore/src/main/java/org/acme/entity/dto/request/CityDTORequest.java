package org.acme.entity.dto.request;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Data Transfer Object (DTO) representing a request for city-related operations.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class CityDTORequest {

    /**
     * The name of the city.
     */
    protected String name;

    /**
     * The population of the city.
     */
    protected Long population;

    /**
     * The name of the president of the city.
     */
    protected String presidentName;

    /**
     * The unique CAP (postal code) of the city.
     */
    protected String cap;

    /**
     * The email addresses of the drivers associated with the city.
     */
    protected List<String> driversEmails = new ArrayList<>();
}