package service.interfaces;

import entity.dto.request.MyUserDTORequest;
import entity.dto.response.MyUserDTOResponse;

import java.util.List;

public interface IMyUserService {

    void save(MyUserDTORequest dtoRequest);

    void update(MyUserDTORequest dtoRequest);

    boolean delete(long id);

    boolean deleteEmail(String email);

    boolean deleteUsername(String username);

    MyUserDTOResponse find(long id);

    MyUserDTOResponse findByEmail(String email);

    MyUserDTOResponse findByUsername(String username);

    List<MyUserDTOResponse> findAll();

    boolean exists(long id);

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);

    long count();

    boolean checkPassword(String email, String password);

    List<MyUserDTOResponse> searchQuery(MyUserDTORequest dtoRequest);
}
