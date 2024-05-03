package org.acme.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.criteria.*;
import org.acme.entity.*;
import org.acme.entity.dto.request.DriverDTORequest;

import java.util.ArrayList;
import java.util.List;

/**
 * Repository class for performing CRUD operations on Driver entities.
 */
@ApplicationScoped
public class DriverRepository implements PanacheRepository<Driver> {

    /**
     * Finds a driver entity based on its email address.
     *
     * @param email The email address of the driver.
     * @return The found driver entity, or null if not found.
     */
    public Driver findByEmail(String email) {
        return find(Driver_.EMAIL, email).firstResult();
    }

    /**
     * Checks if a driver entity with the specified email address exists.
     *
     * @param email The email address of the driver.
     * @return True if the driver with the specified email exists, otherwise false.
     */
    public boolean existsByEmail(String email) {
        return find(Driver_.EMAIL, email).firstResult() != null;
    }

    /**
     * Deletes a driver entity based on its email address.
     *
     * @param email The email address of the driver to delete.
     * @return True if the driver is successfully deleted, otherwise false.
     */
    public boolean deleteByEmail(String email) {
        return delete(Driver_.EMAIL, email) > 0;
    }

    /**
     * Performs a search for drivers based on the specified criteria in the request.
     *
     * @param request The request containing search criteria.
     * @return The list of drivers that match the search criteria.
     */
    public List<Driver> searchQuery(DriverDTORequest request) {
        CriteriaBuilder cb = getEntityManager().getCriteriaBuilder();
        CriteriaQuery<Driver> cq = cb.createQuery(Driver.class);
        Root<Driver> root = cq.from(Driver.class);

        List<Predicate> predicates = new ArrayList<>();

        addPredicateIfNotEmpty(request.getName(), Driver_.NAME, predicates, cb, root);
        addPredicateIfNotEmpty(request.getSurname(), Driver_.SURNAME, predicates, cb, root);
        addPredicateIfNotEmpty(request.getEmail(), Driver_.EMAIL, predicates, cb, root);

        // Aggiungi condizioni per filtrare in base alla lista di CAP
        if (request.getCaps() != null && !request.getCaps().isEmpty()) {
            Join<Driver, City> cityJoin = root.join(Driver_.CITIES, JoinType.INNER);
            predicates.add(cityJoin.get(City_.CAP).in(request.getCaps()));
        }

        // Aggiungi condizioni per filtrare in base alla lista di piastre
        if (request.getPlates() != null && !request.getPlates().isEmpty()) {
            Join<Driver, Car> carJoin = root.join(Driver_.CARS, JoinType.INNER);
            predicates.add(carJoin.get(Car_.PLATE).in(request.getPlates()));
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
    private void addPredicateIfNotEmpty(String value, String attribute, List<Predicate> predicates, CriteriaBuilder cb, Root<Driver> root) {
        if (value != null && !value.isEmpty()) {
            predicates.add(cb.equal(root.get(attribute), value));
        }
    }
}