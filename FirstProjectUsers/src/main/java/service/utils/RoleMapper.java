package service.utils;

import entity.Role;
import entity.dto.request.RoleDTORequest;
import entity.dto.response.RoleDTOResponse;

public class RoleMapper {
    public static Role requestMapper(RoleDTORequest dtoRequest) {
        Role role = new Role();

        role.setName(dtoRequest.getName());

        return role;
    }

    public static RoleDTOResponse responseMapper(Role role) {
        RoleDTOResponse dtoResponse = new RoleDTOResponse();

        dtoResponse.setName(role.getName());

        return dtoResponse;
    }
}
