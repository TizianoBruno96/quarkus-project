package org.acme.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.criteria.*;
import org.acme.entity.Car;
import org.acme.entity.Car_;
import org.acme.entity.Driver;
import org.acme.entity.Driver_;
import org.acme.entity.dto.request.CarDTORequest;

import java.util.ArrayList;
import java.util.List;

/**
 * Repository class for performing CRUD operations on Car entities.
 */
@ApplicationScoped
public class CarRepository implements PanacheRepository<Car> {

    /**
     * Finds a car entity based on its plate number.
     *
     * @param plate The plate number of the car.
     * @return The found car entity, or null if not found.
     */
    public Car findByPlate(String plate) {
        return find(Car_.PLATE, plate).firstResult();
    }

    /**
     * Checks if a car entity with the specified plate number exists.
     *
     * @param plate The plate number of the car.
     * @return True if the car with the specified plate number exists, otherwise false.
     */
    public boolean existsByPlate(String plate) {
        return find(Car_.PLATE, plate).firstResult() != null;
    }

    /**
     * Deletes a car entity based on its plate number.
     *
     * @param plate The plate number of the car to delete.
     * @return True if the car is successfully deleted, otherwise false.
     */
    public boolean deleteByPlate(String plate) {
        return delete(Car_.PLATE, plate) > 0;
    }

    /**
     * Performs a search for cars based on the specified criteria in the request.
     *
     * @param request The request containing search criteria.
     * @return The list of cars that match the search criteria.
     */
    public List<Car> searchQuery(CarDTORequest request) {
        //Basic per creare le criteria query
        CriteriaBuilder cb = getEntityManager().getCriteriaBuilder();
        CriteriaQuery<Car> cq = cb.createQuery(Car.class);
        Root<Car> root = cq.from(Car.class);

        List<Predicate> predicates = new ArrayList<>();

        addPredicateIfNotEmpty(request.getBrand(), Car_.BRAND, predicates, cb, root);
        addPredicateIfNotEmpty(request.getName(), Car_.NAME, predicates, cb, root);
        addPredicateIfNotNull(request.getWheelsNum(), Car_.WHEELS_NUM, predicates, cb, root);
        addPredicateIfNotEmpty(request.getPlate(), Car_.PLATE, predicates, cb, root);
        addPredicateIfNotNull(request.getFuelCap(), Car_.FUEL_CAP, predicates, cb, root);

        // Gestione del campo emailDriver
        if (request.getEmailDriver() != null && !request.getEmailDriver().isEmpty()) {
            Join<Car, Driver> driverJoin = root.join(Car_.driver, JoinType.INNER);
            predicates.add(cb.equal(driverJoin.get(Driver_.EMAIL), request.getEmailDriver()));
        }

        //Filtro tutti i risultati a seconda dei criteri richiesti
        Predicate predicate = cb.and(predicates.toArray(new Predicate[0]));
        cq.where(predicate);

        return getEntityManager().createQuery(cq).getResultList();
    }

    /**
     * Adds a predicate to the list if the specified value is not empty.
     *
     * @param value     The value to check.
     * @param attribute The attribute to use in the predicate.
     * @param predicates The list of predicates to add to.
     * @param cb        The CriteriaBuilder for creating criteria queries.
     * @param root      The root entity in the criteria query.
     */
    private void addPredicateIfNotEmpty(String value, String attribute, List<Predicate> predicates, CriteriaBuilder cb, Root<Car> root) {
        if (value != null && !value.isEmpty()) {
            predicates.add(cb.equal(root.get(attribute), value));
        }
    }

    /**
     * Adds a predicate to the list if the specified value is not null.
     *
     * @param value     The value to check.
     * @param attribute The attribute to use in the predicate.
     * @param predicates The list of predicates to add to.
     * @param cb        The CriteriaBuilder for creating criteria queries.
     * @param root      The root entity in the criteria query.
     */
    private void addPredicateIfNotNull(Object value, String attribute, List<Predicate> predicates, CriteriaBuilder cb, Root<Car> root) {
        if (value != null) {
            predicates.add(cb.equal(root.get(attribute), value));
        }
    }
}