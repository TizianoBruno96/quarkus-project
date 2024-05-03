package repository;

import entity.Role;
import entity.Role_;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class RoleRepository implements PanacheRepository<Role> {
    public Role findByName(String name) {
        return find(Role_.NAME, name).firstResult();
    }

    public Boolean existsByName(String name) {
        return find(Role_.NAME, name).firstResult() != null;
    }

    public Boolean deleteByName(String name) {
        return delete(Role_.NAME, name) > 0;
    }
}
