package dto.response;

import lombok.*;

import java.util.Date;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class UserProfileDTOResponse {
    protected String description;
    protected byte[] image;
    protected Date creationDate;
}
