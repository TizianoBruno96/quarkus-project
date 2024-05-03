package service.implementation;

import entity.MyUser;
import entity.Role;
import entity.UserProfile;
import entity.dto.request.MyUserDTORequest;
import entity.dto.response.MyUserDTOResponse;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import repository.MyUserRepository;
import repository.RoleRepository;
import repository.UserProfileRepository;
import service.interfaces.IMyUserService;
import service.utils.MyUserMapper;

import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class MyUserServiceImpl implements IMyUserService {

    MyUserRepository myUserRepository;
    RoleRepository roleRepository;
    UserProfileRepository userProfileRepository;

    @Inject
    public MyUserServiceImpl(MyUserRepository myUserRepository, RoleRepository roleRepository, UserProfileRepository userProfileRepository) {
        this.myUserRepository = myUserRepository;
        this.roleRepository = roleRepository;
        this.userProfileRepository = userProfileRepository;
    }

    @Override
    @Transactional
    public void save(MyUserDTORequest dtoRequest) {
        MyUser user = MyUserMapper.requestMapper(dtoRequest);

        if (existsByEmail(dtoRequest.getEmail()) || existsByUsername(dtoRequest.getUsername())) {
            throw new RuntimeException("L'utente è già stato inserito, usare il comando UPDATE: " + dtoRequest.getUsername() + " " + dtoRequest.getEmail());
        }

        for (String roleName : dtoRequest.getRoles()) {
            Role role = roleRepository.findByName(roleName);
            user.getRoles().add(role);
        }

        myUserRepository.persist(user);

        UserProfile profile = new UserProfile();
        profile.setUser(user);
        profile.setDescription(dtoRequest.getDescription());
        profile.setImage(dtoRequest.getImage());

        userProfileRepository.persist(profile);

        // Ora collega il profilo utente all'utente
        user.setProfile(profile);
        myUserRepository.persist(user);
    }

    @Override
    @Transactional
    public void update(MyUserDTORequest dtoRequest) {
        MyUser user = myUserRepository.findByEmail(dtoRequest.getEmail());

        if (!existsByEmail(dtoRequest.getEmail())) {
            throw new RuntimeException("L'utente non esiste, usare il comando SAVE: " + dtoRequest.getEmail());
        }

        if(!dtoRequest.getName().isBlank()) {
            user.setName(dtoRequest.getName());
        }

        if(!dtoRequest.getSurname().isBlank()) {
            user.setSurname(dtoRequest.getSurname());
        }

        if(!dtoRequest.getUsername().isBlank()) {
            user.setUsername(dtoRequest.getUsername());
        }

        if(!dtoRequest.getPassword().isBlank()) {
            user.setPassword(dtoRequest.getPassword());
        }

        if (!dtoRequest.getRoles().isEmpty()) {
            List<Role> roles = new ArrayList<>();
            for (String roleName : dtoRequest.getRoles()) {
             Role role = roleRepository.findByName(roleName);
              roles.add(role);
            }

            user.setRoles(roles);
        }


    }

    @Override
    @Transactional
    public boolean delete(long id) {
        return myUserRepository.deleteById(id);
    }

    @Override
    @Transactional
    public boolean deleteEmail(String email) {
        return myUserRepository.deleteByEmail(email);
    }

    @Override
    @Transactional
    public boolean deleteUsername(String username) {
        return myUserRepository.deleteByUsername(username);
    }

    @Override
    public MyUserDTOResponse find(long id) {
        MyUser user = myUserRepository.findById(id);

        if (user == null) {
            throw new NotFoundException("Utente non trovato");
        }

        return MyUserMapper.responseMapper(user);
    }

    @Override
    public MyUserDTOResponse findByEmail(String email) {
        MyUser user = myUserRepository.findByEmail(email);

        if (user == null) {
            throw new NotFoundException("Utente non trovato");
        }

        return MyUserMapper.responseMapper(user);
    }

    @Override
    public MyUserDTOResponse findByUsername(String username) {
        MyUser user = myUserRepository.findByUsername(username);

        if (user == null) {
            throw new NotFoundException("Utente non trovato");
        }

        return MyUserMapper.responseMapper(user);
    }

    @Override
    public List<MyUserDTOResponse> findAll() {
        List<MyUser> users = myUserRepository.listAll();
        List<MyUserDTOResponse> responses = new ArrayList<>();

        if (users.isEmpty()) {
            throw new NotFoundException("Non esistono utenti");
        }

        for (MyUser user : users) {
            MyUserDTOResponse response = MyUserMapper.responseMapper(user);
            responses.add(response);
        }

        return responses;
    }

    @Override
    public boolean exists(long id) {
        return myUserRepository.findById(id) != null;
    }

    @Override
    public boolean existsByEmail(String email) {
        return myUserRepository.existsByEmail(email);
    }

    @Override
    public boolean existsByUsername(String username) {
        return myUserRepository.existsByUsername(username);
    }

    @Override
    public long count() {
        return myUserRepository.count();
    }

    @Override
    public boolean checkPassword(String email, String password) {
        return myUserRepository.findByEmail(email).getPassword().equals(password);
    }

    @Override
    public List<MyUserDTOResponse> searchQuery(MyUserDTORequest dtoRequest) {
        List<MyUser> users = myUserRepository.searchQuery(dtoRequest);
        List<MyUserDTOResponse> responses = new ArrayList<>();

        if (users.isEmpty()) {
            throw new NotFoundException("Non esistono utenti con questi parametri");
        }

        for (MyUser user : users) {
            MyUserDTOResponse response = MyUserMapper.responseMapper(user);
            responses.add(response);
        }

        return responses;
    }
}
