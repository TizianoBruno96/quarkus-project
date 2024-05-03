package service.implementation;

import entity.UserProfile;
import entity.dto.request.UserProfileDTORequest;
import entity.dto.response.UserProfileDTOResponse;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import repository.MyUserRepository;
import repository.UserProfileRepository;
import service.interfaces.IUserProfileService;
import service.utils.UserProfileMapper;

import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class UserProfileServiceImpl implements IUserProfileService {

    UserProfileRepository userProfileRepository;
    MyUserRepository myUserRepository;

    @Inject
    public UserProfileServiceImpl(UserProfileRepository userProfileRepository, MyUserRepository myUserRepository) {
        this.userProfileRepository = userProfileRepository;
        this.myUserRepository = myUserRepository;
    }

    @Override
    @Transactional
    public void save(UserProfileDTORequest dtoRequest) {
        UserProfile profile = UserProfileMapper.requestMapper(dtoRequest);

        userProfileRepository.persist(profile);
    }

    @Override
    public void update(UserProfileDTORequest dtoRequest) {
        UserProfile profile = userProfileRepository.findById(dtoRequest.getUserID());

        profile.setDescription(dtoRequest.getDescription());
        profile.setImage(dtoRequest.getImage());
        profile.setUser(myUserRepository.findById(dtoRequest.getUserID()));
    }

    @Override
    @Transactional
    public boolean delete(long id) {
        return userProfileRepository.deleteById(id);
    }

    @Override
    public UserProfileDTOResponse find(long id) {
        UserProfile profile = userProfileRepository.findById(id);

        if (profile == null) {
            throw new NotFoundException("Profilo non trovato");
        }

        return UserProfileMapper.responseMapper(profile);
    }

    @Override
    public List<UserProfileDTOResponse> findAll() {
        List<UserProfile> profiles = userProfileRepository.listAll();
        List<UserProfileDTOResponse> dtoResponses = new ArrayList<>();

        if (profiles.isEmpty()) {
            throw new NotFoundException("Non esistono profili");
        }

        for (UserProfile profile : profiles) {
            UserProfileDTOResponse response = UserProfileMapper.responseMapper(profile);
            dtoResponses.add(response);
        }

        return dtoResponses;
    }

    @Override
    public boolean exists(long id) {
        return userProfileRepository.findById(id) != null;
    }

    @Override
    public long count() {
        return userProfileRepository.count();
    }
}
