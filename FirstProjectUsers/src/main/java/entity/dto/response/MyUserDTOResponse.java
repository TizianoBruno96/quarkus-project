package entity.dto.response;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class MyUserDTOResponse {
    private String name;
    private String surname;
    private String email;
    private String username;
    private List<String> roles = new ArrayList<>();
    private String description;
    private byte[] image;
}
