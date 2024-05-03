package org.acme.entity.forms;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Form representing the connection between cars and drivers.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class CarConnectForm {

    /**
     * The list of plates representing car plates to connect.
     */
    private List<String> plates = new ArrayList<>();

    /**
     * The email representing the driver to connect the cars to.
     */
    private String email;
}