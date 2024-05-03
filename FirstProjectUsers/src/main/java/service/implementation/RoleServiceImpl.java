package service.implementation;

import entity.MyUser;
import entity.Role;
import entity.dto.request.RoleDTORequest;
import entity.dto.response.RoleDTOResponse;
import entity.forms.RoleConnectForm;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import repository.MyUserRepository;
import repository.RoleRepository;
import service.interfaces.IRoleService;
import service.utils.RoleMapper;

import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class RoleServiceImpl implements IRoleService {

    RoleRepository roleRepository;
    MyUserRepository myUserRepository;

    @Inject
    public RoleServiceImpl(RoleRepository roleRepository, MyUserRepository myUserRepository) {
        this.roleRepository = roleRepository;
        this.myUserRepository = myUserRepository;
    }

    @Override
    @Transactional
    public void save(RoleDTORequest dtoRequest) {
        Role role = RoleMapper.requestMapper(dtoRequest);

        if (roleRepository.existsByName(role.getName())) {
            throw new RuntimeException("Ruolo già creato, cancella questo o creane uno nuovo: " + dtoRequest.getName());
        }

        roleRepository.persist(role);
    }

    @Override
    @Transactional
    public void update(RoleDTORequest dtoRequest) {
        Role role = RoleMapper.requestMapper(dtoRequest);

        if (!roleRepository.existsByName(role.getName())) {
            throw new RuntimeException("Il ruolo non esiste, usare il comando SAVE: " + dtoRequest.getName());
        }

        role.setName(dtoRequest.getName());
    }

    @Override
    public boolean delete(long id) {
        return roleRepository.deleteById(id);
    }

    @Override
    public boolean delete(String name) {
        return roleRepository.deleteByName(name);
    }

    @Override
    public RoleDTOResponse find(long id) {
        Role role = roleRepository.findById(id);

        if (role == null) {
            throw new NotFoundException("Ruolo non trovato");
        }

        return RoleMapper.responseMapper(role);
    }

    @Override
    public RoleDTOResponse find(String name) {
        Role role = roleRepository.findByName(name);

        if (role == null) {
            throw new NotFoundException("Ruolo non trovato");
        }

        return RoleMapper.responseMapper(role);
    }

    @Override
    public List<RoleDTOResponse> findAll() {
        List<Role> roles = roleRepository.listAll();
        List<RoleDTOResponse> responses = new ArrayList<>();

        if (roles.isEmpty()) {
            throw new NotFoundException("Non esistono ruoli");
        }

        for (Role role : roles) {
            RoleDTOResponse response = RoleMapper.responseMapper(role);
            responses.add(response);
        }

        return responses;
    }

    @Override
    public void connect(RoleConnectForm connectForm) {
        List<MyUser> users = new ArrayList<>();
        List<Role> roles = new ArrayList<>();

        if (connectForm.getUsernames().isEmpty() || connectForm.getRoles().isEmpty()) {
            throw new RuntimeException("Errore durante il salvataggio");
        }

        for (String username : connectForm.getUsernames()) {
            MyUser user = myUserRepository.findByUsername(username);
            users.add(user);
        }

        for (String roleName : connectForm.getRoles()) {
            Role role = roleRepository.findByName(roleName);
            roles.add(role);
        }

        if (roles.isEmpty() || users.isEmpty()) {
            throw new RuntimeException("Errore durante il salvataggio");
        }

        for (Role role : roles) {
            for (MyUser user : users) {
                if (role.getUsers().contains(user)) continue;
                role.getUsers().add(user);
            }
        }
    }

    @Override
    public void remove(RoleConnectForm connectForm) {
        List<MyUser> users = new ArrayList<>();
        List<Role> roles = new ArrayList<>();

        if (connectForm.getUsernames().isEmpty() || connectForm.getRoles().isEmpty()) {
            throw new RuntimeException("Errore durante il salvataggio");
        }

        for (String username : connectForm.getUsernames()) {
            MyUser user = myUserRepository.findByUsername(username);
            if (user == null) continue;
            users.add(user);
        }

        for (String roleName : connectForm.getRoles()) {
            Role role = roleRepository.findByName(roleName);
            if (role == null) continue;
            roles.add(role);
        }

        if (roles.isEmpty() || users.isEmpty()) {
            throw new RuntimeException("Errore durante il salvataggio");
        }

        for (Role role : roles) {
            for (MyUser user : users) {
                if (!role.getUsers().contains(user)) continue;
                role.getUsers().remove(user);
            }
        }
    }

    @Override
    public boolean exists(long id) {
        return roleRepository.findById(id) != null;
    }

    @Override
    public boolean exists(String name) {
        return roleRepository.existsByName(name);
    }

    @Override
    public long count() {
        return roleRepository.count();
    }
}
