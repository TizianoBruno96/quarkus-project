package org.acme.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.criteria.*;
import org.acme.entity.City;
import org.acme.entity.City_;
import org.acme.entity.Driver;
import org.acme.entity.Driver_;
import org.acme.entity.dto.request.CityDTORequest;

import java.util.ArrayList;
import java.util.List;

/**
 * Repository class for performing CRUD operations on City entities.
 */
@ApplicationScoped
public class CityRepository implements PanacheRepository<City> {
    /**
     * Finds a city entity based on its cap (postal code).
     *
     * @param cap The cap (postal code) of the city.
     * @return The found city entity, or null if not found.
     */
    public City findByCap(String cap) {
        return find(City_.CAP, cap).firstResult();
    }

    /**
     * Checks if a city entity with the specified cap (postal code) exists.
     *
     * @param cap The cap (postal code) of the city.
     * @return True if the city with the specified cap exists, otherwise false.
     */
    public boolean existsbyCap(String cap) {
        return find(City_.CAP, cap).firstResult() != null;
    }

    /**
     * Deletes a city entity based on its cap (postal code).
     *
     * @param cap The cap (postal code) of the city to delete.
     * @return True if the city is successfully deleted, otherwise false.
     */
    public boolean deleteByCap(String cap) {
        return delete(City_.CAP, cap) > 0;
    }

    /**
     * Performs a search for cities based on the specified criteria in the request.
     *
     * @param request The request containing search criteria.
     * @return The list of cities that match the search criteria.
     */
    public List<City> searchQuery(CityDTORequest request) {
        CriteriaBuilder cb = getEntityManager().getCriteriaBuilder();
        CriteriaQuery<City> cq = cb.createQuery(City.class);
        Root<City> root = cq.from(City.class);

        List<Predicate> predicates = new ArrayList<>();

        addPredicateIfNotEmpty(request.getName(), City_.NAME, predicates, cb, root);
        addPredicateIfNotEmpty(request.getCap(), City_.CAP, predicates, cb, root);
        addPredicateIfNotNull(request.getPopulation(), City_.POPULATION, predicates, cb, root);
        addPredicateIfNotEmpty(request.getPresidentName(), City_.PRESIDENT_NAME, predicates, cb, root);

        // Gestione della lista di email dei driver
        if (request.getDriversEmails() != null && !request.getDriversEmails().isEmpty()) {
            Join<City, Driver> driversJoin = root.join(City_.DRIVERS, JoinType.INNER);
            predicates.add(driversJoin.get(Driver_.EMAIL).in(request.getDriversEmails()));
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
    private void addPredicateIfNotEmpty(String value, String attribute, List<Predicate> predicates, CriteriaBuilder cb, Root<City> root) {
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
    private void addPredicateIfNotNull(Object value, String attribute, List<Predicate> predicates, CriteriaBuilder cb, Root<City> root) {
        if (value != null) {
            predicates.add(cb.equal(root.get(attribute), value));
        }
    }
}