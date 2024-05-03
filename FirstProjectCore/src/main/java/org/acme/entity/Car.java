package org.acme.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import lombok.*;

/**
 * Entity representing a Car.
 */
@Entity
@Table(name = "Car")
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class Car extends PanacheEntity {
    
    @Column(name = "brand", nullable = false)
    protected String brand;
    

    /**
     * The name of the car.
     */
    @Column(name = "name", nullable = false)
    protected String name;

    /**
     * The fuel capacity of the car.
     */
    @Column(name = "fuelCap")
    protected Double fuelCap;

    /**
     * The number of wheels of the car.
     */
    @Column(name = "wheelsNum")
    protected Integer wheelsNum;

    /**
     * The unique license plate of the car.
     */
    @Column(unique = true, name = "plate", nullable = false)
    protected String plate;

    /**
     * The driver associated with the car.
     */
    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idDriver")
    protected Driver driver;
}
