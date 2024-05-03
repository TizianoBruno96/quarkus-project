package org.acme.entity.forms;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Form representing the connection between drivers and cities.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class CityConnectForm {

    /**
     * The list of emails representing driver emails to connect.
     */
    private List<String> emails = new ArrayList<>();

    /**
     * The list of caps representing city postal codes to connect.
     */
    private List<String> caps = new ArrayList<>();
}
