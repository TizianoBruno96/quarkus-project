package entity.dto.request;

import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class UserProfileDTORequest {
    private String description;
    private byte[] image;
    private long userID;
}
