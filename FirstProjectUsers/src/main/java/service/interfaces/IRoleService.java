package service.interfaces;

import entity.dto.request.RoleDTORequest;
import entity.dto.response.RoleDTOResponse;
import entity.forms.RoleConnectForm;

import java.util.List;

public interface IRoleService {
    void save(RoleDTORequest dtoRequest);

    void update(RoleDTORequest dtoRequest);

    boolean delete(long id);

    boolean delete(String name);

    RoleDTOResponse find(long id);

    RoleDTOResponse find(String name);

    List<RoleDTOResponse> findAll();

    void connect(RoleConnectForm connectForm);

    void remove(RoleConnectForm connectForm);

    boolean exists(long id);

    boolean exists(String name);

    long count();
}
