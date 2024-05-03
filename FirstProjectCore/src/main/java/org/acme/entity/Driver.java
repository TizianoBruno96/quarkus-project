package org.acme.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Entity representing a Driver.
 */
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
@Entity
@Table
public class Driver extends PanacheEntity {

    /**
     * The name of the driver.
     */
    @Column(name = "name", nullable = false)
    private String name;

    /**
     * The surname of the driver.
     */
    @Column(name = "surname", nullable = false)
    private String surname;

    /**
     * The unique email address of the driver.
     */
    @Column(unique = true, name = "email", nullable = false)
    private String email;

    /**
     * The list of cars associated with the driver.
     */
    @JsonIgnore
    @OneToMany(mappedBy = "driver", orphanRemoval = true, cascade = {CascadeType.ALL})
    private List<Car> cars = new ArrayList<>();

    /**
     * The list of cities associated with the driver.
     */
    @JsonIgnore
    @ManyToMany(mappedBy = "drivers")
    private List<City> cities = new ArrayList<>();
}
