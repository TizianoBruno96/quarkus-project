package org.acme.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Entity representing a City.
 */
@Entity
@Table(name = "City")
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class City extends PanacheEntity {

    /**
     * The list of drivers associated with the city.
     */
    @JsonIgnore
    @ManyToMany
    @JoinTable(
            name = "city_driver",
            joinColumns = @JoinColumn(name = "city_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "driver_id", referencedColumnName = "id"))
    List<Driver> drivers = new ArrayList<>();

    /**
     * The name of the city.
     */
    @Column(name = "name", nullable = false)
    private String name;

    /**
     * The population of the city.
     */
    @Column(name = "population")
    private Long population;

    /**
     * The unique postal code of the city.
     */
    @Column(unique = true, name = "cap", nullable = false)
    private String cap;

    /**
     * The name of the city's president.
     */
    @Column(name = "presidentName")
    private String presidentName;
}