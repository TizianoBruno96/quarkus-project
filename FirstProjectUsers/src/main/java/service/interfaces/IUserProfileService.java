package service.interfaces;

import entity.dto.request.UserProfileDTORequest;
import entity.dto.response.UserProfileDTOResponse;

import java.util.List;

public interface IUserProfileService {

    void save(UserProfileDTORequest dtoRequest);

    void update(UserProfileDTORequest dtoRequest);

    boolean delete(long id);

    UserProfileDTOResponse find(long id);

    boolean exists(long id);

    long count();

    List<UserProfileDTOResponse> findAll();
}
