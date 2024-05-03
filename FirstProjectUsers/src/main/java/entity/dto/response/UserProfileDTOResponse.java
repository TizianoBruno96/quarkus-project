package entity.dto.response;

import lombok.*;

import java.util.Date;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class UserProfileDTOResponse {
    private String description;
    private byte[] image;
    private Date creationDate;
}
