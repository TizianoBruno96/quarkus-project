package service.utils;

import entity.MyUser;
import entity.Role;
import entity.dto.request.MyUserDTORequest;
import entity.dto.response.MyUserDTOResponse;

public class MyUserMapper {

    public static MyUser requestMapper(MyUserDTORequest dtoRequest) {
        MyUser user = new MyUser();

        user.setName(dtoRequest.getName());
        user.setSurname(dtoRequest.getSurname());
        user.setEmail(dtoRequest.getEmail());
        user.setUsername(dtoRequest.getUsername());
        user.setPassword(dtoRequest.getPassword());

        return user;
    }

    public static MyUserDTOResponse responseMapper(MyUser user) {
        MyUserDTOResponse dtoResponse = new MyUserDTOResponse();

        dtoResponse.setName(user.getName());
        dtoResponse.setSurname(user.getSurname());
        dtoResponse.setEmail(user.getEmail());
        dtoResponse.setUsername(user.getUsername());

        if (!user.getRoles().isEmpty()) {
            for (Role role : user.getRoles()) {
                dtoResponse.getRoles().add(role.getName());
            }
        }

        if (user.getProfile() != null) {
            dtoResponse.setDescription(user.getProfile().getDescription());
            dtoResponse.setImage(user.getProfile().getImage());
        }

        return dtoResponse;
    }
}
