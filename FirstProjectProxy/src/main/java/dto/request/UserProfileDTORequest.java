package dto.request;

import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class UserProfileDTORequest {
    protected String description;
    protected byte[] image;
    protected long userID;
}
