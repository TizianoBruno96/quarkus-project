package dto.response;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class MyUserDTOResponse {
    protected String name;
    protected String surname;
    protected String email;
    protected String username;
    protected List<String> roles = new ArrayList<>();
    protected String description;
    protected byte[] image;
}
