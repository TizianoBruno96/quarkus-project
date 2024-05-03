package service.utils;

import entity.UserProfile;
import entity.dto.request.UserProfileDTORequest;
import entity.dto.response.UserProfileDTOResponse;

public class UserProfileMapper {
    public static UserProfile requestMapper(UserProfileDTORequest dtoRequest) {
        UserProfile profile = new UserProfile();

        profile.setDescription(dtoRequest.getDescription());
        profile.setImage(dtoRequest.getImage());

        return profile;
    }

    public static UserProfileDTOResponse responseMapper(UserProfile profile) {
        UserProfileDTOResponse dtoResponse = new UserProfileDTOResponse();

        dtoResponse.setDescription(profile.getDescription());
        dtoResponse.setImage(profile.getImage());
        dtoResponse.setCreationDate(profile.getCreationDate());

        return dtoResponse;
    }

}
