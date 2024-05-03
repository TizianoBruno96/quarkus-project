package repository;

import entity.MyUser;
import entity.MyUser_;
import entity.dto.request.MyUserDTORequest;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class MyUserRepository implements PanacheRepository<MyUser> {
    public MyUser findByEmail(String email) {
        return find(MyUser_.EMAIL, email).firstResult();
    }

    public MyUser findByUsername(String username) {
        return find(MyUser_.USERNAME, username).firstResult();
    }

    public Boolean existsByEmail(String email) {
        return find(MyUser_.EMAIL, email).firstResult() != null;
    }

    public Boolean existsByUsername(String username) {
        return find(MyUser_.USERNAME, username).firstResult() != null;
    }

    public Boolean deleteByEmail(String email) {
        return delete(MyUser_.EMAIL, email) > 0;
    }

    public Boolean deleteByUsername(String username) {
        return delete(MyUser_.USERNAME, username) > 0;
    }

    public List<MyUser> searchQuery(MyUserDTORequest request) {
        CriteriaBuilder cb = getEntityManager().getCriteriaBuilder();
        CriteriaQuery<MyUser> cq = cb.createQuery(MyUser.class);
        Root<MyUser> root = cq.from(MyUser.class);

        List<Predicate> predicates = new ArrayList<>();

        addPredicateIfNotEmpty(request.getName(), MyUser_.NAME, predicates, cb, root);
        addPredicateIfNotEmpty(request.getSurname(), MyUser_.SURNAME, predicates, cb, root);
        addPredicateIfNotEmpty(request.getEmail(), MyUser_.EMAIL, predicates, cb, root);
        addPredicateIfNotEmpty(request.getUsername(), MyUser_.USERNAME, predicates, cb, root);
        addPredicateIfNotEmpty(request.getPassword(), MyUser_.PASSWORD, predicates, cb, root);

        //Filtro tutti i risultati a seconda dei criteri richiesti
        Predicate predicate = cb.and(predicates.toArray(new Predicate[0]));
        cq.where(predicate);

        return getEntityManager().createQuery(cq).getResultList();
    }

    /**
     * Adds a predicate to the list if the specified value is not empty.
     *
     * @param value      The value to check.
     * @param attribute  The attribute to use in the predicate.
     * @param predicates The list of predicates to add to.
     * @param cb         The CriteriaBuilder for creating criteria queries.
     * @param root       The root entity in the criteria query.
     */
    private void addPredicateIfNotEmpty(String value, String attribute, List<Predicate> predicates, CriteriaBuilder cb, Root<MyUser> root) {
        if (value != null && !value.isEmpty()) {
            predicates.add(cb.equal(root.get(attribute), value));
        }
    }

    /**
     * Adds a predicate to the list if the specified value is not null.
     *
     * @param value      The value to check.
     * @param attribute  The attribute to use in the predicate.
     * @param predicates The list of predicates to add to.
     * @param cb         The CriteriaBuilder for creating criteria queries.
     * @param root       The root entity in the criteria query.
     */
    private void addPredicateIfNotNull(Object value, String attribute, List<Predicate> predicates, CriteriaBuilder cb, Root<MyUser> root) {
        if (value != null) {
            predicates.add(cb.equal(root.get(attribute), value));
        }
    }
}
